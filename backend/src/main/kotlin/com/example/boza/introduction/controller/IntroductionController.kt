package com.example.boza.introduction.controller

import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.http.ResponseEntity
import org.springframework.http.MediaType
import org.springframework.http.HttpHeaders
import org.springframework.core.io.ByteArrayResource
import com.example.boza.introduction.type.TargetType
import com.example.boza.introduction.type.ToneType
import com.example.boza.introduction.service.IntroductionService
import com.example.boza.introduction.dto.IntroductionRequest
import com.example.boza.common.dto.ApiResponse
import com.example.boza.gemini.service.GeminiService
import com.example.boza.gemini.type.GeminiModelType

@RestController
@RequestMapping("/api/v1/introductions")
@CrossOrigin(origins = arrayOf("*"))
class IntroductionController(
    private val introductionService: IntroductionService
    , private val geminiService: GeminiService
) {

    @GetMapping("/targets")
    fun findTargets(): ResponseEntity<ApiResponse<List<Map<String, String>>>> {
        val data = introductionService.findTargets()
        val response = ApiResponse(true, "타겟 목록을 성공적으로 조회했습니다.", data)

        return ResponseEntity.ok(response);
    }

    @GetMapping("/tones")
    fun findTones(): ResponseEntity<ApiResponse<List<Map<String, String>>>> {
        val data = introductionService.findTones()
        val response = ApiResponse(true, "톤 목록을 성공적으로 조회했습니다.", data)

        return ResponseEntity.ok(response)
    }
    
    @PostMapping("/prompt")
    fun generatePrompt(@RequestBody introductionRequest: IntroductionRequest): ResponseEntity<ApiResponse<String>> {
        val data = introductionService.generatePrompt(introductionRequest)
        val response = ApiResponse(true, "프롬프트를 성공적으로 생성했습니다.", data)

        return ResponseEntity.ok(response)
    }

    @PostMapping("/download")
    fun downloadIntroduction(@RequestHeader("x-goog-api-key") apiKey: String, @RequestBody introductionRequest: IntroductionRequest): ResponseEntity<ByteArrayResource> {
        return downloadIntroduction(GeminiModelType.GEMINI_3_5_FLASH, apiKey, introductionRequest)
    }

    @PostMapping("/download/{geminiModel}")
    fun downloadIntroduction(@PathVariable geminiModel: GeminiModelType, @RequestHeader("x-goog-api-key") apiKey: String, @RequestBody introductionRequest: IntroductionRequest): ResponseEntity<ByteArrayResource> {
        val prompt = introductionService.generatePrompt(introductionRequest)
        val geminiResponse = geminiService.callGemini(geminiModel, apiKey, prompt)

        val fileContent = geminiResponse.toByteArray()
        val resource = ByteArrayResource(fileContent)

        return ResponseEntity.status(201)
            .contentType(MediaType.parseMediaType("text/markdown"))
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"introduction.md\"")
            .body(resource)
    }

}
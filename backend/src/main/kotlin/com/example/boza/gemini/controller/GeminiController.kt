package com.example.boza.gemini.controller

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestHeader
import com.example.boza.common.dto.ApiResponse
import com.example.boza.gemini.service.GeminiService
import com.example.boza.gemini.type.GeminiModelType

@RestController
@RequestMapping("/api/v1/gemini")
@CrossOrigin(origins = arrayOf("*"))
class GeminiController(private val geminiService: GeminiService) {

    @GetMapping("/models")
    fun findGeminiModels(): ResponseEntity<ApiResponse<List<Map<String, Any>>>> {
        val data = geminiService.findGeminiModels()
        val response = ApiResponse(true, "Gemini 모델 목록을 성공적으로 조회했습니다.", data)

        return ResponseEntity.ok(response)
    }

    @PostMapping("/call")
    fun callGemini(@RequestHeader("x-goog-api-key") apiKey: String, @RequestBody prompt: String): ResponseEntity<ApiResponse<String>> {
        return callGemini(GeminiModelType.GEMINI_3_5_FLASH, apiKey, prompt)
    }

    @PostMapping("/call/{geminiModel}")
    fun callGemini(@PathVariable geminiModel: GeminiModelType, @RequestHeader("x-goog-api-key") apiKey: String, @RequestBody prompt: String): ResponseEntity<ApiResponse<String>> {
        val data = geminiService.callGemini(geminiModel, apiKey, prompt)
        val response = ApiResponse(true, "Gemini API로부터 성공적으로 응답을 수신했습니다.", data)

        return ResponseEntity.ok(response)
    }

}
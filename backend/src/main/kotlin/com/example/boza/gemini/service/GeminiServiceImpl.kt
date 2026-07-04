package com.example.boza.gemini.service

import org.springframework.stereotype.Service
import org.springframework.web.client.RestClient
import org.springframework.http.MediaType
import com.example.boza.gemini.type.GeminiModelType
import com.example.boza.gemini.dto.GeminiResponse
import com.example.boza.gemini.dto.GeminiRequest
import com.example.boza.gemini.dto.Content
import com.example.boza.gemini.dto.Part

@Service
class GeminiServiceImpl(private val restClient: RestClient = RestClient.create()): GeminiService {

    override fun findGeminiModels(): List<Map<String, Any>> {
        return GeminiModelType.values().map {
            mapOf(
                "name" to it.name,
                "modelName" to it.modelName,
                "endpoint" to it.endpoint,
                "isFree" to it.isFree
            )
        }
    }

    override fun callGemini(geminiModel: GeminiModelType, apiKey: String, prompt: String): String {
        val geminiRequest = GeminiRequest(
            contents = listOf(
                Content(parts = listOf(Part(text = prompt)))
            )
        )
        
        val response = restClient.post()
            .uri(geminiModel.endpoint)
            .header("x-goog-api-key", apiKey)
            .contentType(MediaType.APPLICATION_JSON)
            .body(geminiRequest)
            .retrieve()
            .body(GeminiResponse::class.java) 
            ?: throw RuntimeException("Gemini API로부터 응답을 받지 못했습니다.")

        return response.candidates.firstOrNull()?.content?.parts?.firstOrNull()?.text
            ?: throw RuntimeException("응답 데이터가 비어있습니다.")
    }

}
package com.example.boza.gemini.service

import com.example.boza.gemini.dto.GeminiResponse
import com.example.boza.gemini.type.GeminiModelType

interface GeminiService {

    fun findGeminiModels(): List<Map<String, Any>>
    fun callGemini(geminiModel: GeminiModelType, apiKey: String, prompt: String): String

}
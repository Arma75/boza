package com.example.boza.gemini.type

enum class GeminiModelType(val modelName: String, val endpoint: String, val isFree: Boolean) {

    GEMINI_2_5_FLASH_LITE("gemini-2.5-flash-lite", "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash-lite:generateContent", true),
    GEMINI_3_1_FLASH_LITE("gemini-3.1-flash-lite", "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.1-flash-lite:generateContent", true),
    GEMINI_3_5_FLASH("gemini-3.5-flash", "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash:generateContent", true)
    
}
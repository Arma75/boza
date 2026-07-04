package com.example.boza.gemini.dto

data class GeminiResponse(
    val candidates: List<Candidate>
)

data class Candidate(
    val content: Content
)
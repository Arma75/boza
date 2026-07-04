package com.example.boza.introduction.service

import com.example.boza.introduction.dto.IntroductionRequest

interface IntroductionService {
    fun findTargets(): List<Map<String, String>>
    fun findTones(): List<Map<String, String>>
    fun generatePrompt(introductionRequest: IntroductionRequest): String
}
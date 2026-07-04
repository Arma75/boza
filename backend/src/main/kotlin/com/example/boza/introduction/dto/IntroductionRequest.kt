package com.example.boza.introduction.dto

import com.example.boza.introduction.type.ToneType
import com.example.boza.introduction.type.TargetType

data class IntroductionRequest(
    val idea: String,
    val serviceName: String?,
    val tone: ToneType? = ToneType.HUMAN_CENTERED,
    val target: TargetType? = TargetType.FRIEND,
    val techStack: String?,
    val brandColor: String?
)
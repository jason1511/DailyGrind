package com.jason0977.dailygrind.model

data class Lesson(
    val day: Int,
    val title: String,
    val passageReference: String,
    val passageText: String,
    val explanation: String,
    val reflectionQuestion: String
)
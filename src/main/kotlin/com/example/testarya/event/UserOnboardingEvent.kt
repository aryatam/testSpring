package com.example.testarya.event

data class UserOnboardingEvent(
    val action: String,
    val status: String,
    val timestamp: Long = System.currentTimeMillis(),
)
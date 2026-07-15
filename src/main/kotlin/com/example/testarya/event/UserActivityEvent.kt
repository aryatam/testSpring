package com.example.testarya.event

class UserActivityEvent (
    val username : String,
    val action : String,
    val timestamp: Long = System.currentTimeMillis(),
)

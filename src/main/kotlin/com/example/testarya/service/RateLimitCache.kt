package com.example.testarya.service


interface RateLimitCache {
    fun limitManager(username: String): Boolean
}
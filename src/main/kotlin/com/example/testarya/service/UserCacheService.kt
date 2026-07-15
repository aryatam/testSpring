package com.example.testarya.service

import com.example.testarya.dto.UserResponseDTO

interface UserCacheService {
    fun cacheUserResponse(response: UserResponseDTO)
    fun getCachedUser(username : String): UserResponseDTO?
    fun tryLockBulkOnboarding(lockKey : String ) : Boolean
}


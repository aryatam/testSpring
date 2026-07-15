package com.example.testarya.service

import com.example.testarya.dto.UserResponseDTO
import org.springframework.data.redis.core.RedisTemplate
import org.springframework.stereotype.Service
import java.util.concurrent.TimeUnit


@Service

class UserCacheServiceImp (private val redisTemplate: RedisTemplate<String, Any>
) : UserCacheService {
    override fun cacheUserResponse(response: UserResponseDTO) {
        val key = "user:response:${response.name}"
        redisTemplate.opsForValue().set(key, response, 5 , TimeUnit.MINUTES )
    }

    override fun getCachedUser(username: String): UserResponseDTO? {
        val key = "user:response:${username}"
        val user = redisTemplate.opsForValue().get(key) ?: return null
        return user as? UserResponseDTO
    }

    override fun tryLockBulkOnboarding(lockKey: String): Boolean {
        val key = "bulk:${lockKey}"
       return redisTemplate.opsForValue().setIfAbsent(key, "Locked", 10, TimeUnit.SECONDS) == true
    }

}
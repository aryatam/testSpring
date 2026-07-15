package com.example.testarya.service

import org.springframework.data.redis.core.RedisTemplate
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Service
import java.util.concurrent.TimeUnit


@Service
class RetLimitCacheManager (val redisTemplate: RedisTemplate<String, Any>) : RateLimitCache {
    override fun limitManager(username: String): Boolean {
        val key = "ratelimit:activity:$username"
        val value = redisTemplate.opsForValue().increment(key) ?: 10
        if (value == 1L)
            redisTemplate.expire(key, 10, TimeUnit.SECONDS)
        return value <= 5
    }
}
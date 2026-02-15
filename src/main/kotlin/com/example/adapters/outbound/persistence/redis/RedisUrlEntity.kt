package com.example.adapters.outbound.persistence.redis

import org.springframework.context.annotation.Profile
import org.springframework.data.annotation.Id
import org.springframework.data.redis.core.RedisHash

@RedisHash(value = "shortUrl", timeToLive = 86400)
@Profile("redis")
data class RedisUrlEntity(
    @Id
    val shortCode: String,

    val originalUrl: String
)
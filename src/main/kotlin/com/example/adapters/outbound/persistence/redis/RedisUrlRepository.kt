package com.example.adapters.outbound.persistence.redis

import com.example.domain.model.ShortUrl
import com.example.domain.ports.outbound.UrlRepository
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Repository

@Repository
@Profile("redis")
class RedisUrlRepository(
    private val repo: SpringRedisRepository
) : UrlRepository {

    override fun save(shortUrl: ShortUrl): ShortUrl {
        repo.save(
            RedisUrlEntity(
                shortCode = shortUrl.shortCode,
                originalUrl = shortUrl.originalUrl
            )
        )
        return shortUrl
    }

    override fun findByShortCode(code: String): ShortUrl? =
        repo.findById(code)
            .map { ShortUrl(originalUrl = it.originalUrl, shortCode = it.shortCode) }
            .orElse(null)

    override fun cleanUpExpiredUrls(timestamp: Long) {
        // Redis handles expiration automatically based on the timeToLive set in the RedisUrlEntity
    }
}
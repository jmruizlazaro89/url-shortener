package com.example.domain.ports.outbound

import com.example.domain.model.ShortUrl

interface UrlRepository {
    fun save(shortUrl: ShortUrl): ShortUrl
    fun findByShortCode(code: String): ShortUrl?
    fun cleanUpExpiredUrls(timestamp: Long)
}

package com.example.application.service

import com.example.domain.exception.ShortUrlNotFoundException
import com.example.domain.model.ShortUrl
import com.example.domain.ports.inbound.UrlShortenerUseCase
import com.example.domain.ports.outbound.ShortCodeGenerator
import com.example.domain.ports.outbound.UrlRepository
import org.springframework.stereotype.Service

@Service
class UrlShortenerService(
    private val repository: UrlRepository,
    private val generator: ShortCodeGenerator
) : UrlShortenerUseCase {

    override fun shorten(url: String): String {
        val code = generator.generate(url)
        repository.save(ShortUrl(originalUrl = url, shortCode = code))
        return code
    }

    override fun retrieve(code: String): String =
        repository.findByShortCode(code)?.originalUrl
            ?: throw ShortUrlNotFoundException(code)

    override fun delete(timestamp: Long) {
        
        repository.cleanUpExpiredUrls(timestamp)
    }
}

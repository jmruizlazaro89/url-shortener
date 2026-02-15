package com.example.adapters.outbound.persistence.h2

import com.example.domain.model.ShortUrl
import com.example.domain.ports.outbound.UrlRepository
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Repository

@Repository
@Profile("h2")
class H2UrlRepository(
    private val repo: SpringDataH2Repository
) : UrlRepository {

    override fun save(shortUrl: ShortUrl): ShortUrl {
        val entity = repo.save(
            UrlH2Entity(
                originalUrl = shortUrl.originalUrl,
                shortCode = shortUrl.shortCode
            )
        )
        return ShortUrl(entity.id, entity.originalUrl, entity.shortCode)
    }

    override fun findByShortCode(code: String): ShortUrl? =
        repo.findByShortCode(code)?.let {
            ShortUrl(it.id, it.originalUrl, it.shortCode)
        }
}
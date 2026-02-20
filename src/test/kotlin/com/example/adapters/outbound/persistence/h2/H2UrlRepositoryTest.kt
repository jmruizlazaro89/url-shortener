package com.example.adapters.outbound.persistence.h2

import com.example.domain.model.ShortUrl
import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.Tag
import kotlin.test.Test

private const val originalUrl = "url"

private const val shortCode = "abc"

@Tag("unitTest")
class H2UrlRepositoryTest {
    private val repo = mockk<SpringDataH2Repository>()
    private val cut = H2UrlRepository(repo)
    private val timestamp = System.currentTimeMillis()

    @Test
    fun save() {
        // Given
        every { repo.save(any()) } returns UrlH2Entity(1, originalUrl, shortCode, timestamp)

        // When
        val result = cut.save(ShortUrl(1, originalUrl, shortCode))

        // Then
        assert(result.id == 1L)
        assert(result.originalUrl == originalUrl)
        assert(result.shortCode == shortCode)
    }

    @Test
    fun findByShortCode() {
        // Given
        every { repo.findByShortCode(shortCode) } returns UrlH2Entity(1, originalUrl, shortCode, timestamp)

        // When
        val result = cut.findByShortCode(shortCode)

        // Then
        assert(result != null)
        assert(result?.id == 1L)
        assert(result?.originalUrl == originalUrl)
        assert(result?.shortCode == shortCode)
    }

    @Test
    fun findByShortCodeNotFound() {
        // Given
        every { repo.findByShortCode(shortCode) } returns null

        // When
        val result = cut.findByShortCode(shortCode)

        // Then
        assert(result == null)
    }

}
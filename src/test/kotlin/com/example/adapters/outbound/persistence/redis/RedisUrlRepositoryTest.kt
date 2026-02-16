package com.example.adapters.outbound.persistence.redis

import com.example.domain.model.ShortUrl
import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.Tag
import java.util.*
import kotlin.test.Test
import kotlin.test.assertEquals

private const val shortCode = "abc"

private const val originalUrl = "url"

@Tag("unitTest")
class RedisUrlRepositoryTest {
    private val repo = mockk<SpringRedisRepository>()
    private val cut = RedisUrlRepository(repo)

    @Test
    fun `save should return stored value`() {
        // Given
        every { repo.save(any()) } returns RedisUrlEntity(shortCode, originalUrl)

        // When
        val result = cut.save(ShortUrl(originalUrl = originalUrl, shortCode = shortCode))

        // Then
        assertEquals(shortCode, result.shortCode)
        assertEquals(originalUrl, result.originalUrl)

    }

    @Test
    fun `findByShortCode should return original url`() {
        // Given
        every { repo.findById(shortCode) } returns Optional.of(RedisUrlEntity(shortCode, originalUrl))

        // When
        val result = cut.findByShortCode(shortCode)

        // Then
        assertEquals(shortCode, result?.shortCode)
        assertEquals(originalUrl, result?.originalUrl)
    }

    @Test
    fun `findByShortCode NotFound should return null`() {
        // Given
        every { repo.findById(shortCode) } returns Optional.empty()

        // When
        val result = cut.findByShortCode(shortCode)

        // Then
        assertEquals(null, result)
    }

}
package com.example.application.service

import com.example.domain.exception.ShortUrlNotFoundException
import com.example.domain.model.ShortUrl
import com.example.domain.ports.outbound.ShortCodeGenerator
import com.example.domain.ports.outbound.UrlRepository
import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.Tag
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

private const val code = "abc"

private const val originalUrl = "url"

@Tag("unitTest")
class UrlShortenerServiceTest {

    private val repo = mockk<UrlRepository>()
    private val generator = mockk<ShortCodeGenerator>()
    private val service = UrlShortenerService(repo, generator)

    @Test
    fun `should shorten url`() {
        // Given
        every { generator.generate(any()) } returns code
        every { repo.save(any()) } returns ShortUrl(1, originalUrl, code)

        // When
        val result = service.shorten(originalUrl)

        // Then
        assertEquals(code, result)
    }

    @Test
    fun `should retrieve url`() {
        // Given
        every { repo.findByShortCode(code) } returns ShortUrl(1, originalUrl, code)

        // When
        val result = service.retrieve(code)

        // Then
        assertEquals(originalUrl, result)
    }

    @Test
    fun `retrieve should return not found url`() {
        // Given
        every { repo.findByShortCode(code) } returns null

        // When & Then
        try {
            service.retrieve(code)
        } catch (e: RuntimeException) {
            assertTrue(e is ShortUrlNotFoundException)
            assertEquals("Short URL not found for code: $code", e.message)
        }
    }

}
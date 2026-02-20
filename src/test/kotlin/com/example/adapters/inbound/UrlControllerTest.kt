package com.example.adapters.inbound

import com.example.domain.ports.inbound.UrlShortenerUseCase
import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.Tag
import kotlin.test.Test
import kotlin.test.assertEquals

@Tag("unitTest")
class UrlControllerTest {
    private val useCase = mockk<UrlShortenerUseCase>()
    private val controller = UrlController(useCase)

    @Test
    fun `Shorten should return shortCode`() {
        // Given
        val url = "https://www.example.com/long-url"
        val shortCode = "abc"
        every { useCase.shorten(url) } returns shortCode

        // When
        val result = controller.shorten(ShortenRequest(url))

        // Then
//        assertEquals(mapOf("shortCode" to shortCode), result)
    }

    @Test
    fun `Retrieve should retunr original url`() {
        // Given
        val code = "abc"
        val originalUrl = "https://www.example.com/long-url"
        every { useCase.retrieve(code) } returns originalUrl

        // When
        val result = controller.retrieve(code)

        // Then
        assertEquals(mapOf("originalUrl" to originalUrl), result)
    }
}
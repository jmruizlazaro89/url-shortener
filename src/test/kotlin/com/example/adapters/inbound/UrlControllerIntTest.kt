package com.example.adapters.inbound

import com.example.domain.model.ShortUrl
import com.example.domain.ports.outbound.UrlRepository
import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.Tag
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.test.context.TestConfiguration
import org.springframework.boot.test.web.client.TestRestTemplate
import org.springframework.context.annotation.Bean
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@Tag("IntTest")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class UrlControllerIntTest {

    @Autowired
    private lateinit var repo: UrlRepository

    @Autowired
    lateinit var restTemplate: TestRestTemplate

    @Test
    fun `should shorten url`() {
        // Given
        every { repo.save(any<ShortUrl>()) } returns ShortUrl(1, "https://example.com", "abc")

        // When
        val shortenResponse = restTemplate.postForEntity(
            "/urls",
            mapOf("url" to "https://example.com"),
            Map::class.java
        )

        // Then
        val code = shortenResponse.body!!["shortCode"] as String
        assertTrue(shortenResponse.statusCode.is2xxSuccessful)
        assertEquals("1niM5DUDjE1", code)
    }

    @Test
    fun `should retrieve url`() {
        // Given
        val code = "abc"
        every { repo.findByShortCode(any<String>()) } returns ShortUrl(1, "https://example.com", "abc")

        // When
        val retrieveResponse = restTemplate.getForEntity(
            "/urls/$code",
            Map::class.java
        )

        // Then
        assertTrue(retrieveResponse.statusCode.is2xxSuccessful)
        assertEquals("https://example.com", retrieveResponse.body!!["originalUrl"])
    }

    @Test
    fun `should not retrieve url`() {
        // Given
        val code = "abc"
        every { repo.findByShortCode(any<String>()) } returns null

        // When
        val retrieveResponse = restTemplate.getForEntity(
            "/urls/$code",
            Map::class.java
        )

        // Then
        assertTrue(retrieveResponse.statusCode.is4xxClientError)
        with(retrieveResponse.body!!) {
            assertTrue(this.containsKey("error"))
            assertEquals("Not Found", this["error"])
            assertTrue(this.containsKey("status"))
            assertEquals(404, this["status"])
            assertTrue(this.containsKey("message"))
            assertEquals("Short URL not found for code: $code", this["message"])
        }
    }

    @TestConfiguration
    class MockConfig {
        @Bean
        fun urlRepository(): UrlRepository = mockk(relaxed = true)
    }
}
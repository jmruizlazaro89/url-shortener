package com.example.adapters.inbound

import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT
import org.springframework.boot.test.web.client.TestRestTemplate
import org.springframework.test.context.ActiveProfiles
import org.springframework.test.context.DynamicPropertyRegistry
import org.springframework.test.context.DynamicPropertySource
import org.testcontainers.containers.GenericContainer
import org.testcontainers.junit.jupiter.Container
import org.testcontainers.junit.jupiter.Testcontainers
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@ActiveProfiles("redis", "test")
@Tag("SystemTest")
@Testcontainers
@SpringBootTest(webEnvironment = RANDOM_PORT)
class UrlControllerSystemTest {

    companion object {

        @Container
        val redis = GenericContainer("redis:7")
            .withExposedPorts(6379)

        @JvmStatic
        @DynamicPropertySource
        fun redisProperties(registry: DynamicPropertyRegistry) {
            registry.add("spring.data.redis.host") { redis.host }
            registry.add("spring.data.redis.port") { redis.firstMappedPort }
        }
    }

    @Autowired
    lateinit var restTemplate: TestRestTemplate

    @Test
    fun `should shorten and retrieve url`() {

        val shortenResponse = restTemplate.postForEntity(
            "/urls",
            mapOf("url" to "https://example.com"),
            Map::class.java
        )

        val code = shortenResponse.body!!["shortCode"] as String

        val retrieveResponse = restTemplate.getForEntity(
            "/urls/$code",
            Map::class.java
        )

        assertEquals("https://example.com", retrieveResponse.body!!["originalUrl"])
    }

    @Test
    fun `should return null when code not found`() {
        val retrieveResponse = restTemplate.getForEntity(
            "/urls/unknown",
            Map::class.java
        )

        assertTrue(retrieveResponse.statusCode.is4xxClientError)
        assertEquals(null, retrieveResponse.body!!["originalUrl"])
    }
}
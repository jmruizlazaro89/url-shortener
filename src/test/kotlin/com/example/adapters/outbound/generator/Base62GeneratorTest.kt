package com.example.adapters.outbound.generator

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Tag
import kotlin.test.Test

@Tag("unitTest")
class Base62GeneratorTest {

    private val generator = Base62Generator()

    @Test
    fun `should generate a base 62 code`() {
        // Given
        val url = "https://www.example.com/long-url"

        // When
        val code = generator.generate(url)

        // Then
        assertEquals("6Ow6dBNRmiz", code)
    }

    @Test
    fun `should generate same base 62 code`() {
        // Given
        val url = "https://www.example.com/long-url"

        // When
        val code = generator.generate(url)
        val code2 = generator.generate(url)

        // Then
        assertEquals("6Ow6dBNRmiz", code)
        assertEquals("6Ow6dBNRmiz", code2)
    }

}
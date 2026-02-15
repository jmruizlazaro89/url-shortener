package com.example.adapters.outbound.generator

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Tag
import kotlin.test.Test

@Tag("unitTest")
class Base62GeneratorTest {

    private val generator = Base62Generator()

    @Test
    fun `should generate a base 62 code`() {
        val code = generator.generate("https://www.example.com/long-url")
        assertEquals("6Ow6dBNRmiz", code)

        val code2 = generator.generate("https://www.example.com/long-url")
        assertEquals("6Ow6dBNRmiz", code2)
    }

    @Test
    fun `should generate same base 62 code`() {
        val code = generator.generate("https://www.example.com/long-url")
        assertEquals("6Ow6dBNRmiz", code)

        val code2 = generator.generate("https://www.example.com/long-url")
        assertEquals("6Ow6dBNRmiz", code2)
    }

}
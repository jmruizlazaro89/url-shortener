
package com.example.domain.ports.outbound

interface ShortCodeGenerator {
    fun generate(input: String): String
}

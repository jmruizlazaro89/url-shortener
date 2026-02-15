package com.example.adapters.outbound.generator

import com.example.domain.ports.outbound.ShortCodeGenerator
import org.springframework.stereotype.Service
import java.nio.ByteBuffer
import java.security.MessageDigest
import kotlin.math.abs

@Service
class Base62Generator : ShortCodeGenerator {

    private val alphabet = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ"

    override fun generate(input: String): String {
        val hash = sha256ToLong(input)
        return encodeBase62(hash)
    }

    private fun sha256ToLong(input: String): Long {
        val digest = MessageDigest.getInstance("SHA-256")
        val hashBytes = digest.digest(input.toByteArray())
        return abs(ByteBuffer.wrap(hashBytes).long)
    }

    private fun encodeBase62(number: Long): String {
        if (number == 0L) return alphabet[0].toString()

        var n = number
        val base = alphabet.length
        val sb = StringBuilder()

        while (n > 0) {
            val index = (n % base).toInt()
            sb.append(alphabet[index])
            n /= base
        }

        return sb.reverse().toString()
    }
}


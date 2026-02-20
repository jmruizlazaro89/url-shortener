package com.example.domain.ports.inbound

interface UrlShortenerUseCase {
    fun shorten(url: String): String
    fun retrieve(code: String): String
    fun delete(timestamp: Long)
}

package com.example.domain.model

data class ShortUrl(
    val id: Long? = null,
    val originalUrl: String,
    val shortCode: String,
    val timestamp: Long = System.currentTimeMillis()
)

package com.example.adapters.outbound.persistence.h2

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id
import org.springframework.context.annotation.Profile

@Entity
@Profile("h2")
data class UrlH2Entity(
    @Id @GeneratedValue
    val id: Long? = null,
    val originalUrl: String,
    val shortCode: String,
    val timestamp: Long
)
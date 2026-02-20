package com.example.adapters.outbound.persistence.h2

import org.springframework.context.annotation.Profile
import org.springframework.data.jpa.repository.JpaRepository

@Profile("h2")
interface SpringDataH2Repository : JpaRepository<UrlH2Entity, Long> {
    fun findByShortCode(code: String): UrlH2Entity?
    fun deleteByTimestampBefore(timestamp: Long)
}
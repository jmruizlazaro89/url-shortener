package com.example.adapters.outbound.persistence.redis

import org.springframework.context.annotation.Profile
import org.springframework.data.repository.CrudRepository

@Profile("redis")
interface SpringRedisRepository : CrudRepository<RedisUrlEntity, String>
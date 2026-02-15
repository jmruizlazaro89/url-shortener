
package com.example.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import java.util.concurrent.Executor
import java.util.concurrent.Executors

@Configuration
class VirtualThreadConfig {

    @Bean
    fun virtualThreadExecutor(): Executor =
        Executors.newVirtualThreadPerTaskExecutor()
}

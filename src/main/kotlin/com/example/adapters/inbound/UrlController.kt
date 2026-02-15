
package com.example.adapters.inbound

import com.example.domain.ports.inbound.UrlShortenerUseCase
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/urls")
class UrlController(private val useCase: UrlShortenerUseCase) {

    @PostMapping
    fun shorten(@RequestBody req: ShortenRequest) =
        mapOf("shortCode" to useCase.shorten(req.url))

    @GetMapping("/{code}")
    fun retrieve(@PathVariable code: String) =
        mapOf("originalUrl" to useCase.retrieve(code))
}

data class ShortenRequest(val url: String)

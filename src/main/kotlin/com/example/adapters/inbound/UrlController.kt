package com.example.adapters.inbound

import com.example.domain.ports.inbound.UrlShortenerUseCase
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/urls")
class UrlController(private val useCase: UrlShortenerUseCase) {

    @PostMapping
    fun shorten(@RequestBody req: ShortenRequest) =
        ShortenResponse(useCase.shorten(req.url))

//        mapOf("shortCode" to useCase.shorten(req.url))

    @GetMapping("/{code}")
    fun retrieve(@PathVariable code: String) =
        mapOf("originalUrl" to useCase.retrieve(code))

    @PostMapping("/v2")
    fun shortenV2(@RequestBody req: ShortenRequest) =
        ShortenResponseV2(useCase.shorten(req.url))
}

data class ShortenRequest(val url: String)

data class ShortenResponse(val shortCode: String)
data class ShortenResponseV2(val fantasticCode: String)

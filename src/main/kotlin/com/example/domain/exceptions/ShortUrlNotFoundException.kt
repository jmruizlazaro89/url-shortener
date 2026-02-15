package com.example.domain.exception

class ShortUrlNotFoundException(code: String) : RuntimeException("Short URL not found for code: $code")
package com.example.adapters.inbound.error

import com.example.domain.exception.ShortUrlNotFoundException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(ShortUrlNotFoundException::class)
    fun handleNotFound(ex: ShortUrlNotFoundException): ResponseEntity<ApiError> =
        ResponseEntity(
            ApiError(
                status = HttpStatus.NOT_FOUND.value(),
                error = "Not Found",
                message = ex.message
            ),
            HttpStatus.NOT_FOUND
        )

    @ExceptionHandler(IllegalArgumentException::class)
    fun handleBadRequest(ex: IllegalArgumentException): ResponseEntity<ApiError> =
        ResponseEntity(
            ApiError(
                status = HttpStatus.BAD_REQUEST.value(),
                error = "Bad Request",
                message = ex.message
            ),
            HttpStatus.BAD_REQUEST
        )

    @ExceptionHandler(Exception::class)
    fun handleUnexpected(ex: Exception): ResponseEntity<ApiError> =
        ResponseEntity(
            ApiError(
                status = HttpStatus.INTERNAL_SERVER_ERROR.value(),
                error = "Internal Server Error",
                message = "Unexpected error occurred"
            ),
            HttpStatus.INTERNAL_SERVER_ERROR
        )
}
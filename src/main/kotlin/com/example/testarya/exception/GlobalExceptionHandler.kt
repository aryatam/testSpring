package com.example.testarya.exception

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler

@ControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(UserAlreadyExistsException::class)
    fun handleUserExists(ex: UserAlreadyExistsException): ResponseEntity<String> {
        return ResponseEntity(ex.message ?: "Invalid message", HttpStatus.CONFLICT)
    }

    @ExceptionHandler(UserNotFoundException::class)
    fun handleUserNotFound(ex: UserNotFoundException): ResponseEntity<Map<String, String>> {
        return ResponseEntity(mapOf("error" to (ex.message ?: "Not Found")), HttpStatus.NOT_FOUND)
    }

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleMethodArgumentNotValid(ex: MethodArgumentNotValidException): ResponseEntity<Map<String, String>> {
        val error = mutableMapOf<String,String>()
        for (fieldError in ex.bindingResult.fieldErrors) {
            error[fieldError.field] = fieldError.defaultMessage ?: "Invalid message"
        }
        return ResponseEntity(error, HttpStatus.BAD_REQUEST)
    }

    @ExceptionHandler(BulkLock::class)
    fun handleBulkLock(ex: BulkLock): ResponseEntity<String> {
        return ResponseEntity((ex.message) ?: "Invalid message" , HttpStatus.CONFLICT)
    }

    @ExceptionHandler(RateLimitExceededException::class)
    fun handleRateLimitExceeded(ex: RateLimitExceededException): ResponseEntity<String> {
        return ResponseEntity(ex.message, HttpStatus.TOO_MANY_REQUESTS)
    }
}
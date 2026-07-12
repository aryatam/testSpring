package com.example.testarya.controller

import com.example.testarya.dto.UserRequestDTO
import com.example.testarya.dto.UserResponseDTO
import com.example.testarya.model.AuditLog
import com.example.testarya.repository.AuditLogRepository
import com.example.testarya.service.AuditService
import com.example.testarya.service.UserService
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
class HelloController(private val userService: UserService ,
    private val auditService: AuditService
) {

    @PostMapping("/users")
    fun createUser(@Valid @RequestBody request: UserRequestDTO): ResponseEntity<String> {
        userService.adduser(request)
        return ResponseEntity.ok("${request.name} is added") }

    @GetMapping("users/{name}")
    fun getUser(@PathVariable name: String): ResponseEntity<UserResponseDTO> {
        val response = userService.getUserByName(name)
        return ResponseEntity.ok(response)
    }

    @GetMapping("/users")
    fun getAllUsers(): ResponseEntity<List<UserResponseDTO>> {
        return ResponseEntity.ok(userService.getUsers())
    }

    @PostMapping("/users/bulke")
    fun createUsers(@RequestBody request: List<UserRequestDTO>): ResponseEntity<String> {
        userService.onBoardUsers(request)
        return ResponseEntity.ok("Successfully created ${request.size} users")
    }


    @GetMapping ("logs")
    fun getAllLogs(): ResponseEntity<List<AuditLog>> {
        val logs = auditService.getAuditLogs()
        return ResponseEntity.ok(logs)
    }
}
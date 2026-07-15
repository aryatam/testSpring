package com.example.testarya.controller

import com.example.testarya.dto.ActivityRequestDTO
import com.example.testarya.dto.UserRequestDTO
import com.example.testarya.dto.UserResponseDTO
import com.example.testarya.exception.RateLimitExceededException
import com.example.testarya.model.AuditLog
import com.example.testarya.repository.ActivityLogClickHouse
import com.example.testarya.repository.AuditLogRepository
import com.example.testarya.repository.ErrorLogClickHouse
import com.example.testarya.service.AuditService
import com.example.testarya.service.RateLimitCache
import com.example.testarya.service.UserService
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
class HelloController(private val userService: UserService ,
    private val auditService: AuditService,
    private val rateLimitCache: RateLimitCache,
    private val errorLogClickHouse: ErrorLogClickHouse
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


    @PostMapping("users/{name}/activity")
    fun userActivity(@PathVariable name: String, @RequestBody @Valid request: ActivityRequestDTO): ResponseEntity<String> {
        val user = userService.getUserByName(name)
        if (!rateLimitCache.limitManager(name))
            throw(RateLimitExceededException("User $name has exceeded the activity rate limit, try again later"))
        userService.addActivity(request,name)
        return ResponseEntity.ok("Activity $name has been added")
    }


    @GetMapping("/users/{name}/activity-summary")
    fun getActivitySummary(@PathVariable name: String): ResponseEntity<Map<String, Int>> {
        val summary = userService.getActivitySummary(name)
        return ResponseEntity.ok(summary)
    }

    @GetMapping("/errors/count")
    fun getErrorCount(): ResponseEntity<Int> {
        return errorLogClickHouse.countTotalErrors().run { ResponseEntity.ok(this) }
    }
}
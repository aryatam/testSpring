package com.example.testarya.controller

import com.example.aryatamtest.dto.UserRequestDTO
import com.example.testarya.dto.UserResponseDTO
import com.example.testarya.model.User
import com.example.testarya.service.UserService
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
class HelloController(private val userService: UserService) {

    @PostMapping("/User")
    fun createUser(@Valid @RequestBody request: UserRequestDTO): ResponseEntity<String> {
        userService.adduser(request)
        return ResponseEntity.ok("${request.name} با موفقیت اضافه شد!")
    }

    @GetMapping("/User/{name}")
    fun getUser(@PathVariable name: String): ResponseEntity<UserResponseDTO> {
        val response = userService.getUserByName(name)
        return ResponseEntity.ok(response)
    }

    @GetMapping
    fun getAllUsers(): ResponseEntity<List<UserResponseDTO>> {
        return ResponseEntity.ok(userService.getUsers())
    }

}
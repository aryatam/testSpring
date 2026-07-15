package com.example.testarya.service

import com.example.testarya.dto.ActivityRequestDTO
import com.example.testarya.dto.UserRequestDTO
import com.example.testarya.dto.UserResponseDTO
import com.example.testarya.model.AuditLog

interface UserService {
    fun adduser(request: UserRequestDTO)
    fun getUserByName(username: String) : UserResponseDTO
    fun getUsers(): List<UserResponseDTO>
    fun onBoardUsers(request:List<UserRequestDTO>)
    fun addActivity(request: ActivityRequestDTO,username: String)
    fun getActivitySummary(username: String): Map<String, Int>
}
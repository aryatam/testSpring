package com.example.testarya.service

import com.example.aryatamtest.dto.UserRequestDTO
import com.example.testarya.dto.UserResponseDTO
import com.example.testarya.model.User

interface UserService {
    fun adduser(request: UserRequestDTO)
    fun getUserByName(username: String) : UserResponseDTO
    fun getUsers(): List<UserResponseDTO>
}
package com.example.testarya.service

import com.example.aryatamtest.dto.UserRequestDTO
import com.example.testarya.dto.UserResponseDTO
import com.example.testarya.model.User
import com.example.testarya.exception.UserAlreadyExistsException
import com.example.testarya.exception.UserNotFoundException
import com.example.testarya.repository.UserRepository
import org.springframework.stereotype.Service

@Service
class UserServiceImplvalue(private val userRepository: UserRepository) : UserService {

    override fun adduser(request: UserRequestDTO) {
        if (userRepository.findAll().any { it.name == request.name }) {
            throw UserAlreadyExistsException("User ${request.name} already exists")
        }
        val user = User(request.name, request.age)
        userRepository.adduser(user)
    }

    override fun getUsers(): List<UserResponseDTO> {
        return userRepository.findAll().map { UserResponseDTO(name =  it.name) }
    }

    override fun getUserByName(username: String): UserResponseDTO {
        val user = userRepository.findAll().find{it.name == username} ?:
        throw UserNotFoundException("user with name $username not found")

        return UserResponseDTO(name = user.name)
    }

}
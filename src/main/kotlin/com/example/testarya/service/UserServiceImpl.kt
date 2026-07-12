package com.example.testarya.service

import com.example.testarya.dto.UserRequestDTO
import com.example.testarya.dto.UserResponseDTO
import com.example.testarya.model.User
import com.example.testarya.exception.UserAlreadyExistsException
import com.example.testarya.exception.UserNotFoundException
import com.example.testarya.repository.AuditLogRepository
import com.example.testarya.repository.UserRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Propagation
import org.springframework.transaction.annotation.Transactional

@Service
class UserServiceImpl(private val userRepository: UserRepository ,
    private val auditService: AuditService
) : UserService {

    override fun adduser(request: UserRequestDTO) {
        if (userRepository.existsByName(request.name)) {
            throw UserAlreadyExistsException("User ${request.name} already exists")
        }
        val user = User(request.name, request.age)
        userRepository.save(user)
    }

    override fun getUsers(): List<UserResponseDTO> {
        return userRepository.findAll().map { UserResponseDTO(name =  it.name) }
    }

    override fun getUserByName(username: String): UserResponseDTO {
        val user = userRepository.findByName(username)?:
            throw UserNotFoundException("user with name $username not found")
        return UserResponseDTO(name = user.name)
    }


    @Transactional(propagation = Propagation.REQUIRED)
    override fun onBoardUsers(request: List<UserRequestDTO>) {
        auditService.logAction(action = "Bulk add" , status = "Started")
        for (request in request) {
            if (userRepository.existsByName(request.name)) throw UserAlreadyExistsException("User ${request.name} already exists")
        }

        val userToSave = request.map { User(it.name , it.age) }
        userRepository.saveAll(userToSave)
    }
}
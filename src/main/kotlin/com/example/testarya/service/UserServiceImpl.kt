package com.example.testarya.service

import com.example.testarya.dto.ActivityRequestDTO
import com.example.testarya.dto.UserRequestDTO
import com.example.testarya.dto.UserResponseDTO
import com.example.testarya.event.UserActivityEvent
import com.example.testarya.event.UserOnboardingEvent
import com.example.testarya.exception.BulkLock
import com.example.testarya.model.User
import com.example.testarya.exception.UserAlreadyExistsException
import com.example.testarya.exception.UserNotFoundException
import com.example.testarya.repository.ActivityLogClickHouse
import com.example.testarya.repository.AuditLogRepository
import com.example.testarya.repository.UserRepository
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Propagation
import org.springframework.transaction.annotation.Transactional

@Service
class UserServiceImpl(
    private val userRepository: UserRepository,
    private val kafkaTemplate: KafkaTemplate<String, Any>,
    private val userCacheService: UserCacheService,
    private val activityLogClickHouse: ActivityLogClickHouse
) : UserService {

    override fun adduser(request: UserRequestDTO) {
        if (userRepository.existsByName(request.name)) {
            throw UserAlreadyExistsException("User ${request.name} already exists")
        }
        val user = User(request.name, request.age)
        userRepository.save(user)
        userCacheService.cacheUserResponse(UserResponseDTO(request.name))
    }

    override fun getUsers(): List<UserResponseDTO> {
        return userRepository.findAll().map { UserResponseDTO(name =  it.name) }
    }

    override fun getUserByName(username: String): UserResponseDTO {
        userCacheService.getCachedUser(username)?.let {
            return it
        }
        userRepository.findByName(username)?.let {
            userCacheService.cacheUserResponse(UserResponseDTO(name = it.name))
            return UserResponseDTO(name = it.name)
        }
        throw UserNotFoundException("User $username not found")
    }


    @Transactional(propagation = Propagation.REQUIRED)
    override fun onBoardUsers(request: List<UserRequestDTO>) {
        val event = UserOnboardingEvent("Bulk add" , "Started")
        kafkaTemplate.send("user-onboarding-test", "bulk-key", event)
        val uniqueLockKey = "bulk-onboard"
        val isLockedAcquired = userCacheService.tryLockBulkOnboarding(uniqueLockKey)
        if (!isLockedAcquired) {
            throw BulkLock("A bulk onboarding process is already running. Please wait 10 seconds.")
        }
        for (request in request) {
            if (userRepository.existsByName(request.name)) throw UserAlreadyExistsException("User ${request.name} already exists")
        }

        val userToSave = request.map { User(it.name , it.age) }
        userRepository.saveAll(userToSave)
    }

    override fun addActivity(request: ActivityRequestDTO , username: String) {
        val event = UserActivityEvent(username,request.action)
        kafkaTemplate.send("user-add-activity" , "activity-key-$username" , event)
    }

    override fun getActivitySummary(username: String): Map<String, Int> {
        return activityLogClickHouse.summary(username)
    }


}
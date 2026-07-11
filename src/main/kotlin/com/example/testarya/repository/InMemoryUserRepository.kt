package com.example.testarya.repository

import com.example.testarya.model.User
import org.springframework.stereotype.Repository


@Repository
class InMemoryUserRepository : UserRepository {
    private val users = mutableListOf<User>()
    override fun adduser(user: User) : User {
        users.add(user)
        return user
    }


    override fun findAll(): List<User> {
        return users
    }
}
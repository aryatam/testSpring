package com.example.testarya.repository

import com.example.testarya.model.User

interface UserRepository {
    fun adduser(user: User) : User
    fun findAll(): List<User>
}
package com.example.testarya.repository

import com.example.testarya.model.User
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository

@Repository
interface UserRepository : JpaRepository<User,String> {
    fun findByName(name: String) : User?
    fun existsByName(name: String) : Boolean
    @Query("select u from User u where u.name = :name")
    fun customQuery(name: String)
}
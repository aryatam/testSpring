package com.example.testarya.model

import jakarta.persistence.Id
import jakarta.persistence.Entity
import jakarta.persistence.Table

@Entity
@Table(name = "app_user")
class User(
    @Id val name: String,
    val age: Int
)
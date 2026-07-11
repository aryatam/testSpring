package com.example.testarya.model

import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank

data class User(
    val name: String,
    val age: Int
)
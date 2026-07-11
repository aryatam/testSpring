package com.example.aryatamtest.dto

import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank

data class UserRequestDTO(
    @field:NotBlank(message = "Name is required")
    val name: String,

    @field:Min(value = 0, message = "age can't be less than 0")
    val age: Int
)
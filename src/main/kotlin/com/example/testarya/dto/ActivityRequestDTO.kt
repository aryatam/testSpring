package com.example.testarya.dto

import jakarta.validation.constraints.NotBlank

data class ActivityRequestDTO(
    @field:NotBlank(message = "Action is required")
    val action: String
)

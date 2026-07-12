package com.example.testarya.model

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id


@Entity
class AuditLog  (
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id : Long? = null ,
    val action : String ,
    val status : String
)

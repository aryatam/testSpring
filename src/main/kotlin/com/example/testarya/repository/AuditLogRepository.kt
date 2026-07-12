package com.example.testarya.repository

import com.example.testarya.model.AuditLog
import org.springframework.data.jpa.repository.JpaRepository

interface AuditLogRepository  : JpaRepository<AuditLog, Long>
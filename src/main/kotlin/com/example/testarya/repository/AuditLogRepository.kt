package com.example.testarya.repository

import com.example.testarya.model.AuditLog
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository

interface AuditLogRepository  : JpaRepository<AuditLog, Long>
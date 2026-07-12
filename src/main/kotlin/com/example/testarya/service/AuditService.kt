package com.example.testarya.service

import com.example.testarya.model.AuditLog
import org.springframework.http.ResponseEntity

interface AuditService {
    fun logAction(action: String , status : String )
    fun getAuditLogs() : List<AuditLog>
}
package com.example.testarya.service

import com.example.testarya.model.AuditLog
import com.example.testarya.repository.AuditLogRepository
import org.springframework.transaction.annotation.Transactional
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Propagation

@Service
class AuditServiceImp (private val auditLogRepository: AuditLogRepository) : AuditService {
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    override fun logAction(action: String , status: String ) {
        val log = AuditLog( action = action, status = status)
        auditLogRepository.save(log)
    }


    override fun getAuditLogs(): List<AuditLog> {
        return auditLogRepository.findAll()
    }

}
package com.example.testarya.service

import com.example.testarya.repository.AuditLogRepository
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service


class SystemMaintenanceServiceImpl(private val auditLogRepository: AuditLogRepository)
    : SystemMaintenanceService {

    @Scheduled(fixedDelay = 10000)
    @Transactional
    override fun logCleaner() {
        if (auditLogRepository.count() < 10) {
            print("Heathy")
        }
        else {
            auditLogRepository.deleteAll()
            print("Audit logs deleted")
        }
    }
}
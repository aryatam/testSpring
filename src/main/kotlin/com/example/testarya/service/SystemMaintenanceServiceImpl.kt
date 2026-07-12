package com.example.testarya.service

import com.example.testarya.repository.AuditLogRepository
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Service

@Service


class SystemMaintenanceServiceImpl(private val auditLogRepository: AuditLogRepository)
    : SystemMaintenanceService {

    @Scheduled(fixedDelay = 10000)
    override fun logCleaner() {
        if (auditLogRepository.findAll().count() > 10) {
            auditLogRepository.deleteAll()
        }
    }
}
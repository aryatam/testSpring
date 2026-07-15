package com.example.testarya.service

import com.example.testarya.repository.AuditLogRepository
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import io.github.oshai.kotlinlogging.KotlinLogging

private val logger = KotlinLogging.logger {}
@Service

class SystemMaintenanceServiceImpl(private val auditLogRepository: AuditLogRepository)
    : SystemMaintenanceService {

    @Scheduled(fixedDelay = 10000)
    override fun logCleaner() {
        if (auditLogRepository.count() < 10) {
            logger.info("Heathy")
        }
        else {
            auditLogRepository.deleteAll()
            logger.info("Not Healthy, Deleted")
        }
    }
}
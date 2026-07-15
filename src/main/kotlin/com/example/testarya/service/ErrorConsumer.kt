package com.example.testarya.service

import com.example.testarya.event.UserActivityEvent
import com.example.testarya.event.UserOnboardingEvent
import com.example.testarya.repository.ErrorLogClickHouse
import io.github.oshai.kotlinlogging.KotlinLogging
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.kafka.support.Acknowledgment
import org.springframework.stereotype.Service

private val logger = KotlinLogging.logger {}

@Service

class ErrorConsumer (private val errorLogClickHouse: ErrorLogClickHouse) {

    @KafkaListener(topics = ["user-error-test"], groupId = "error-group")
    fun listener(userActivity: UserOnboardingEvent, ack: Acknowledgment) {
        try {
            errorLogClickHouse.insertErrorLogClickHouse(userActivity)
        } catch (e: Exception) {
            logger.error(e) { "Error during error log click" }
        } finally {
            ack.acknowledge()
        }
        ack.acknowledge()
    }


    @KafkaListener(topics = ["activity-error-test"], groupId = "error-group")
    fun listenerActivity(userActivity: UserActivityEvent , ack: Acknowledgment) {
        try {
            logger.info { "User ${userActivity.username} error received" }
        } catch (e : Exception) {
            logger.error(e) { "Error during error log click for user ${userActivity.username}" }
        }
        finally {
            ack.acknowledge()
        }
    }
}


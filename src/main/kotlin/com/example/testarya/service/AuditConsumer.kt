package com.example.testarya.service

import com.example.testarya.event.UserOnboardingEvent
import org.apache.kafka.clients.consumer.ConsumerRecord
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.kafka.support.Acknowledgment
import org.springframework.stereotype.Service


@Service

class AuditConsumer (val auditService: AuditService ,
    val kafkaTemplate: KafkaTemplate<String, UserOnboardingEvent>
) {
    @KafkaListener(topics = ["user-onboarding-test"], groupId = "audit-group")
    fun consume(
        records: List<ConsumerRecord<String, UserOnboardingEvent>>,
        Ack : Acknowledgment
    ) {
        records.forEach { record ->
            val key = record.key()
            val event = record.value()
            try {
                if (event.action == "force-error")
                    throw RuntimeException("error")
                auditService.logAction(event.action,event.status)
                Ack.acknowledge()
            }
            catch (e: Exception) {
                val topic = "user-error-test"
                kafkaTemplate.send(topic, key, event)
                Ack.acknowledge()
            }
        }

    }
}
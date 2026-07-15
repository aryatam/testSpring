package com.example.testarya.service

import com.example.testarya.event.UserActivityEvent
import com.example.testarya.event.UserOnboardingEvent
import com.example.testarya.repository.ActivityLogClickHouse
import io.github.oshai.kotlinlogging.KotlinLogging
import org.apache.kafka.clients.consumer.ConsumerRecord
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.kafka.support.Acknowledgment
import org.springframework.stereotype.Service


private val logger = KotlinLogging.logger {}
@Service
class ActivityConsumer (
                       private val activityLogClickHouse : ActivityLogClickHouse,
                       private val kafkaTemplate: KafkaTemplate<String, UserActivityEvent>
) {
    @KafkaListener(topics = ["user-add-activity"], groupId = "activity-group")
    fun consumer(records: List<ConsumerRecord<String, UserActivityEvent>>
                                        , ack: Acknowledgment) {
        records.forEach { record ->
            val event = record.value()
            val name = event.username
            val action = event.action
            val key = record.key()
            var done = false
            var retries = 0
            while (!done && retries < 5) {
                retries++
                try {
                    activityLogClickHouse.insert(name, action)
                    done = true
                }
                catch (e: Exception) {
                    if (retries < 5) {
                        Thread.sleep(500)
                    }
                }
            }
            if (!done) {
                kafkaTemplate.send("user-activity-error", record.key(), event)
            }
        }
        ack.acknowledge()
    }
}
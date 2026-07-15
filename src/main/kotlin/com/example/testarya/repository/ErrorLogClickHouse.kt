package com.example.testarya.repository

import com.example.testarya.event.UserOnboardingEvent
import org.springframework.stereotype.Repository
import java.sql.Connection

@Repository

class ErrorLogClickHouse (private val connection : Connection) {
    init {
        connection.createStatement().execute(
            """
                CREATE TABLE IF NOT EXISTS error_log_click_house (
                action String,
                status String,
                event_time DateTime DEFAULT NOW()
) ENGINE = MergeTree()
                ORDER BY event_time        
                
            """.trimIndent()
        )
    }

    fun countTotalErrors(): Int {
        val query = "SELECT COUNT(*) FROM error_log_click_house"
        var totalCount = 0

        connection.createStatement().use { stmt ->
            stmt.executeQuery(query).use { resultSet ->
                if (resultSet.next()) {
                    totalCount = resultSet.getInt(1)
                }
            }
        }

        return totalCount
    }


    fun insertErrorLogClickHouse(userOnboardingEvent: UserOnboardingEvent) {
        val action = userOnboardingEvent.action
        val status = userOnboardingEvent.status
        val sql = "INSERT INTO error_log_click_house (action , status) VALUES (?, ?)"
        connection.prepareStatement(sql).use { stmt ->
            stmt.setString(1, action)
            stmt.setString(2, status)
            stmt.execute()
        }
    }
}


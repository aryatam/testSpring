package com.example.testarya.repository

import org.springframework.stereotype.Repository
import java.sql.Connection

@Repository

class ActivityLogClickHouse(private val connection: Connection) {

    init {
        connection.createStatement().execute(
            """
                CREATE TABLE IF NOT EXISTS binoban.user_activity_logs (
                    username String,
                    action String,
                    event_time DateTime DEFAULT now()
                ) ENGINE = MergeTree()
                ORDER BY (event_time, username)
            """.trimIndent()
        )
    }

    fun insert(username: String, action: String) {
        val sql = "INSERT INTO binoban.user_activity_logs (username, action) VALUES (?, ?)"
        connection.prepareStatement(sql).use { stmt ->
            stmt.setString(1, username)
            stmt.setString(2, action)
            stmt.execute()
        }
    }

    fun insertBatch(event: List<ActivityLogClickHouse>) {}

    fun summary(username: String): Map<String, Int> {
        val sql = """
            SELECT action, COUNT(*) as cnt
            FROM binoban.user_activity_logs
            WHERE username = ?
            GROUP BY action
        """.trimIndent()

        val result = mutableMapOf<String, Int>()

        connection.prepareStatement(sql).use { stmt ->
            stmt.setString(1, username)
            stmt.executeQuery().use { rs ->
                while (rs.next()) {
                    result[rs.getString("action")] = rs.getInt("cnt")
                }
            }
        }

        return result
    }
}
package com.example.testarya.service

import org.springframework.boot.CommandLineRunner
import org.springframework.stereotype.Service
import java.sql.Connection

@Service
class ClickHousePlaygroundService(private val chConnection: Connection) : CommandLineRunner {

    override fun run(vararg args: String?) {
        println("🚀 --- ClickHouse Playground Startup ---")

        val statement = chConnection.createStatement()
        statement.execute("""
            CREATE TABLE IF NOT EXISTS binoban.user_activity_logs (
                username String,
                action String,
                age UInt8,
                event_time DateTime DEFAULT now()
            ) ENGINE = MergeTree()
            ORDER BY (event_time, username)
        """.trimIndent())

        statement.execute("""
            INSERT INTO binoban.user_activity_logs (username, action, age) 
            VALUES ('Arya', 'LEARNING_CLICKHOUSE', 22)
        """.trimIndent())

        statement.execute("""
            INSERT INTO binoban.user_activity_logs (username, action, age) 
            VALUES ('Ali', 'VIEW_DASHBOARD', 25)
        """.trimIndent())

        var resultSet = statement.executeQuery("""
            SELECT username, action, age, event_time 
            FROM binoban.user_activity_logs
            ORDER BY event_time DESC
        """.trimIndent())

        resultSet = statement.executeQuery(
            """
                INSERT INTO binoban.user_activity_logs (username, action, age)
                   VALUES ('Mmd' , 'Useless' , 25)        
           """.trimIndent()
        )

        resultSet = statement.executeQuery(
            """
                SELECT 
                    username, action, age, event_time
                FROM binoban.user_activity_logs
                WHERE username = 'Arya'
                
            """.trimIndent()
        )

        while (resultSet.next()) {
            val user = resultSet.getString("username")
            val action = resultSet.getString("action")
            val age = resultSet.getInt("age")
            val time = resultSet.getTimestamp("event_time")

            println("▶️ Log: [$time] | User: $user (Age: $age) -> Action: $action")
        }
        println("---------------------------------------\n")
    }
}
package com.example.testarya.config

import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import java.sql.Connection
import java.sql.DriverManager

@Configuration
class ClickHouseConfig {

    @Value("\${clickhouse.url}")
    private lateinit var url: String

    @Value("\${clickhouse.username}")
    private lateinit var username: String

    @Value("\${clickhouse.password}")
    private lateinit var password: String

    @Bean
    fun clickHouseConnection(): Connection {
        return DriverManager.getConnection(url, username, password)
    }
}
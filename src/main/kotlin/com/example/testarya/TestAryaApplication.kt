package com.example.testarya

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.scheduling.annotation.EnableScheduling
import org.springframework.scheduling.annotation.Scheduled

@SpringBootApplication
@EnableScheduling

class TestAryaApplication
fun main(args: Array<String>) {
    runApplication<TestAryaApplication>(*args)
}

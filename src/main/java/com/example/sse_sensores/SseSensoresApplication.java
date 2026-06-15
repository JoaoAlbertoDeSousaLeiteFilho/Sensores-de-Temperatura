package com.example.sse_sensores;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SseSensoresApplication {
    public static void main(String[] args) {
        SpringApplication.run(SseSensoresApplication.class, args);
    }
}
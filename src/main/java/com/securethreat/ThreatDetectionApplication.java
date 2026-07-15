package com.securethreat;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Spring Boot entry point for the Threat Detection Platform. */
@SpringBootApplication
public class ThreatDetectionApplication {

    public static void main(String[] args) {
        SpringApplication.run(ThreatDetectionApplication.class, args);
        System.out.println("✅ Secure API Threat Detection Platform is running!");
        System.out.println("🔗 Base URL: http://localhost:8080");
    }
}

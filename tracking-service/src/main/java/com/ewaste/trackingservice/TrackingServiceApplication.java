package com.ewaste.trackingservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Tracking & Chain-of-Custody Service (port 8085) - owned by Member 5.
 * Read TODO.md in this folder for what to build.
 * Follow the structure of user-service: controller -> service -> repository -> model, plus dto.
 *
 * Swagger UI: http://localhost:8085/swagger-ui.html
 */
@SpringBootApplication
@EnableFeignClients
public class TrackingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(TrackingServiceApplication.class, args);
    }
}

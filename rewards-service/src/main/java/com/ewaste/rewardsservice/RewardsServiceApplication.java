package com.ewaste.rewardsservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Rewards & Impact Service (port 8086) - owned by Member 6.
 * Read TODO.md in this folder for what to build.
 * Follow the structure of user-service: controller -> service -> repository -> model, plus dto.
 *
 * Swagger UI: http://localhost:8086/swagger-ui.html
 */
@SpringBootApplication
@EnableFeignClients
public class RewardsServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(RewardsServiceApplication.class, args);
    }
}

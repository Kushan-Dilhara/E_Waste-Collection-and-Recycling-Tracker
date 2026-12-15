package com.ewaste.collectionservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Collection Scheduling Service (port 8083) - owned by Member 3.
 * Read TODO.md in this folder for what to build.
 * Follow the structure of user-service: controller -> service -> repository -> model, plus dto.
 *
 * Swagger UI: http://localhost:8083/swagger-ui.html
 */
@SpringBootApplication
@EnableFeignClients
public class CollectionServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CollectionServiceApplication.class, args);
    }
}

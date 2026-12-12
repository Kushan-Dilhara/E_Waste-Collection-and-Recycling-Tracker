package com.ewaste.recyclerservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Recycler & Facility Service (port 8084) - owned by Member 4.
 * Read TODO.md in this folder for what to build.
 * Follow the structure of user-service: controller -> service -> repository -> model, plus dto.
 *
 * Swagger UI: http://localhost:8084/swagger-ui.html
 */
@SpringBootApplication
@EnableFeignClients
public class RecyclerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(RecyclerServiceApplication.class, args);
    }
}

package com.ewaste.userservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * User Service (port 8081) - REFERENCE IMPLEMENTATION.
 * Every other service follows exactly the same structure:
 *   controller -> service (interface + impl) -> repository -> model (entity)
 *   dto (request/response records), exception (error handling), common (BaseEntity)
 *
 * Swagger UI: http://localhost:8081/swagger-ui.html
 */
@SpringBootApplication
public class UserServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserServiceApplication.class, args);
    }
}

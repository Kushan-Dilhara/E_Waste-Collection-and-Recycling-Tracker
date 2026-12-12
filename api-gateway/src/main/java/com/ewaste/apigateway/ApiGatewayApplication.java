package com.ewaste.apigateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * API Gateway: the single entry point for all clients (Postman, a web front end, ...).
 * Requests to http://localhost:8080/api/... are routed to the right microservice.
 * The routes are defined in src/main/resources/application.yml.
 */
@SpringBootApplication
public class ApiGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }
}

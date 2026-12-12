package com.ewaste.deviceservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Device Registry Service (port 8082) - owned by Member 2.
 * Read TODO.md in this folder for what to build.
 * Follow the structure of user-service: controller -> service -> repository -> model, plus dto.
 *
 * Swagger UI: http://localhost:8082/swagger-ui.html
 */
@SpringBootApplication
@EnableFeignClients
public class DeviceServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(DeviceServiceApplication.class, args);
    }
}

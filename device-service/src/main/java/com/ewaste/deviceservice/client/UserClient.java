package com.ewaste.deviceservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Feign client = a Java interface that calls another service's REST API.
 * name = "user-service" is looked up in Eureka, so no host or port is needed.
 *
 * If the user does not exist, user-service answers 404 and Feign throws
 * FeignException.NotFound. Catch it in your service layer and throw
 * ResourceNotFoundException("User", id) for a clear error message.
 */
@FeignClient(name = "user-service")
public interface UserClient {

    @GetMapping("/api/users/{id}")
    UserDTO getUserById(@PathVariable("id") Long id);
}

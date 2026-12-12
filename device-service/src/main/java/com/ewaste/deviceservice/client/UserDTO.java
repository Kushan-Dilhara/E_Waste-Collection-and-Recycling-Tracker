package com.ewaste.deviceservice.client;

/**
 * The part of user-service's JSON response that device-service needs.
 * Field names must match user-service's UserResponse. Extra fields are ignored.
 */
public record UserDTO(
        Long id,
        String fullName,
        String email,
        String city,
        String userType
) {
}

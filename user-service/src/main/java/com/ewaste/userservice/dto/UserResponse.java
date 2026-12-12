package com.ewaste.userservice.dto;

import com.ewaste.userservice.model.User;
import com.ewaste.userservice.model.UserType;

import java.time.LocalDateTime;

/**
 * The JSON returned to clients. We never return the @Entity directly:
 * the response DTO decides exactly which fields leave the service.
 */
public record UserResponse(
        Long id,
        String fullName,
        String email,
        String phone,
        String address,
        String city,
        UserType userType,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {

    /** Converts an entity into a response DTO. */
    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getPhone(),
                user.getAddress(),
                user.getCity(),
                user.getUserType(),
                user.getCreatedAt(),
                user.getUpdatedAt());
    }
}

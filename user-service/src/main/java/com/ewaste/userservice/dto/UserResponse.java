package com.ewaste.userservice.dto;

import com.ewaste.userservice.model.User;
import com.ewaste.userservice.model.UserStatus;
import com.ewaste.userservice.model.UserType;

import java.time.LocalDateTime;

public record UserResponse(
        Long id,
        String fullName,
        String email,
        String phone,
        String address,
        String city,
        // Section 2: District Validation
        String district,
        UserType userType,
        // Section 1: User Status
        UserStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {

    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getPhone(),
                user.getAddress(),
                user.getCity(),
                user.getDistrict(),
                user.getUserType(),
                user.getStatus(),
                user.getCreatedAt(),
                user.getUpdatedAt());
    }
}

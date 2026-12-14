package com.ewaste.deviceservice.client;

public record UserDTO(
        Long id,
        String fullName,
        String email,
        String city,
        String userType
) {
}

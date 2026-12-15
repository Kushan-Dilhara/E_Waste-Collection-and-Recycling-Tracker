package com.ewaste.rewardsservice.client;

// Section 4: Device Ownership Check
public record DeviceDTO(
        Long id,
        Long ownerId,
        String deviceType,
        String status
) {
}

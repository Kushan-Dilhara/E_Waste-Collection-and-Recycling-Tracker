package com.ewaste.trackingservice.client;

// Section 4: Device Check
public record DeviceDTO(
        Long id,
        Long ownerId,
        String deviceType,
        String status
) {
}

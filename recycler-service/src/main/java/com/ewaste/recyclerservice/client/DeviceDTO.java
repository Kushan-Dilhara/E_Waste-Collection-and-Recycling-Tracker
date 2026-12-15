package com.ewaste.recyclerservice.client;

import com.ewaste.recyclerservice.model.DeviceType;

// Section 4: Device Acceptance
public record DeviceDTO(
        Long id,
        DeviceType deviceType,
        double weightKg,
        String status
) {
}

package com.ewaste.deviceservice.dto;

import com.ewaste.deviceservice.model.DeviceCondition;
import com.ewaste.deviceservice.model.DeviceType;

// Section 1: Device Registry
public record DeviceRequest(
        Long ownerId,
        DeviceType deviceType,
        String brand,
        String model,
        Double weightKg,
        DeviceCondition condition,
        Boolean containsPersonalData
) {
}

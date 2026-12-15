package com.ewaste.deviceservice.dto;

import com.ewaste.deviceservice.model.Device;
import com.ewaste.deviceservice.model.DeviceCondition;
import com.ewaste.deviceservice.model.DeviceStatus;
import com.ewaste.deviceservice.model.DeviceType;

import java.time.LocalDateTime;

// Section 1: Device Registry
public record DeviceResponse(
        Long id,
        Long ownerId,
        DeviceType deviceType,
        String brand,
        String model,
        double weightKg,
        DeviceCondition condition,
        boolean containsPersonalData,
        DeviceStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {

    public static DeviceResponse from(Device device) {
        return new DeviceResponse(
                device.getId(),
                device.getOwnerId(),
                device.getDeviceType(),
                device.getBrand(),
                device.getModel(),
                device.getWeightKg(),
                device.getCondition(),
                device.isContainsPersonalData(),
                device.getStatus(),
                device.getCreatedAt(),
                device.getUpdatedAt());
    }
}

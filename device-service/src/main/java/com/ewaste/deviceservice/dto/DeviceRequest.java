package com.ewaste.deviceservice.dto;

import com.ewaste.deviceservice.model.DeviceCondition;
import com.ewaste.deviceservice.model.DeviceType;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

// Section 1: Device Registry
public record DeviceRequest(

        // Section 2: Device Validation
        @NotNull(message = "Owner id is required")
        @Positive(message = "Owner id must be a positive number")
        Long ownerId,

        @NotNull(message = "Device type is required: LAPTOP, MOBILE_PHONE, TABLET, DESKTOP, TELEVISION or BATTERY")
        DeviceType deviceType,

        @NotBlank(message = "Brand is required")
        @Size(max = 50, message = "Brand must be at most 50 characters")
        String brand,

        @NotBlank(message = "Model is required")
        @Size(max = 50, message = "Model must be at most 50 characters")
        String model,

        @NotNull(message = "Weight is required")
        @DecimalMin(value = "0.01", message = "Weight must be greater than 0 kg")
        @DecimalMax(value = "500", message = "Weight must be at most 500 kg")
        Double weightKg,

        @NotNull(message = "Condition is required: WORKING, DAMAGED or DEAD")
        DeviceCondition condition,

        @NotNull(message = "containsPersonalData is required: true or false")
        Boolean containsPersonalData
) {
}

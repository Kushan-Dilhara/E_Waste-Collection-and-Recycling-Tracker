package com.ewaste.rewardsservice.dto;

import com.ewaste.rewardsservice.model.DeviceType;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

// Section 1: Reward Claims
public record RewardRequest(

        // Section 2: Claim Validation
        @NotNull(message = "User id is required")
        @Positive(message = "User id must be a positive number")
        Long userId,

        @NotNull(message = "Device id is required")
        @Positive(message = "Device id must be a positive number")
        Long deviceId,

        @NotNull(message = "Device type is required: LAPTOP, MOBILE_PHONE, TABLET, DESKTOP, TELEVISION or BATTERY")
        DeviceType deviceType,

        @NotNull(message = "Weight is required")
        @DecimalMin(value = "0.01", message = "Weight must be greater than 0 kg")
        @DecimalMax(value = "500", message = "Weight must be at most 500 kg")
        Double weightKg
) {
}

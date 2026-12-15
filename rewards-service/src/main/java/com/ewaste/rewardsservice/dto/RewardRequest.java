package com.ewaste.rewardsservice.dto;

import com.ewaste.rewardsservice.model.DeviceType;

// Section 1: Reward Claims
public record RewardRequest(
        Long userId,
        Long deviceId,
        DeviceType deviceType,
        Double weightKg
) {
}

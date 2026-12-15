package com.ewaste.rewardsservice.dto;

import com.ewaste.rewardsservice.model.DeviceType;
import com.ewaste.rewardsservice.model.RewardClaim;

import java.time.LocalDateTime;

// Section 1: Reward Claims
public record RewardResponse(
        Long id,
        Long userId,
        Long deviceId,
        DeviceType deviceType,
        double weightKg,
        int points,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {

    public static RewardResponse from(RewardClaim claim) {
        return new RewardResponse(
                claim.getId(),
                claim.getUserId(),
                claim.getDeviceId(),
                claim.getDeviceType(),
                claim.getWeightKg(),
                claim.getPoints(),
                claim.getCreatedAt(),
                claim.getUpdatedAt());
    }
}

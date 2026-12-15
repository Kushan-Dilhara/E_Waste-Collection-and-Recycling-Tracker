package com.ewaste.userservice.dto;

import com.ewaste.userservice.model.UserType;

import java.util.Map;

// Section 3: User Statistics
public record UserStatsResponse(
        long totalUsers,
        long activeUsers,
        long inactiveUsers,
        Map<UserType, Long> usersByType,
        Map<String, Long> usersByDistrict
) {
}

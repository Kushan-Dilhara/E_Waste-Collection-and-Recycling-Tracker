package com.ewaste.rewardsservice.model;

import com.ewaste.rewardsservice.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

// Section 1: Reward Claims
@Entity
@Table(name = "reward_claims")
public class RewardClaim extends BaseEntity {

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false, unique = true)
    private Long deviceId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private DeviceType deviceType;

    @Column(nullable = false)
    private double weightKg;

    @Column(nullable = false)
    private int points;

    protected RewardClaim() {
    }

    public RewardClaim(Long userId, Long deviceId, DeviceType deviceType, double weightKg) {
        updateDetails(userId, deviceId, deviceType, weightKg);
    }

    public void updateDetails(Long userId, Long deviceId, DeviceType deviceType, double weightKg) {
        this.userId = userId;
        this.deviceId = deviceId;
        this.deviceType = deviceType;
        this.weightKg = weightKg;
        this.points = deviceType.calculatePoints(weightKg);
    }

    public Long getUserId() {
        return userId;
    }

    public Long getDeviceId() {
        return deviceId;
    }

    public DeviceType getDeviceType() {
        return deviceType;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public int getPoints() {
        return points;
    }
}

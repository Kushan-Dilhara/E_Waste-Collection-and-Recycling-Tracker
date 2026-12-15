package com.ewaste.rewardsservice.model;

// Section 1: Reward Claims
public enum DeviceType {
    LAPTOP(50),
    MOBILE_PHONE(80),
    TABLET(60),
    DESKTOP(30),
    TELEVISION(20),
    BATTERY(100);

    private final int pointsPerKg;

    DeviceType(int pointsPerKg) {
        this.pointsPerKg = pointsPerKg;
    }

    public int getPointsPerKg() {
        return pointsPerKg;
    }

    public int calculatePoints(double weightKg) {
        return (int) Math.round(weightKg * pointsPerKg);
    }
}

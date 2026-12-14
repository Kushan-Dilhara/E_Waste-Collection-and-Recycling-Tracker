package com.ewaste.deviceservice.model;

import com.ewaste.deviceservice.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

// Section 1: Device Registry
@Entity
@Table(name = "devices")
public class Device extends BaseEntity {

    @Column(nullable = false)
    private Long ownerId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private DeviceType deviceType;

    @Column(nullable = false, length = 50)
    private String brand;

    @Column(nullable = false, length = 50)
    private String model;

    @Column(nullable = false)
    private double weightKg;

    @Enumerated(EnumType.STRING)
    @Column(name = "device_condition", nullable = false, length = 10)
    private DeviceCondition condition;

    @Column(nullable = false)
    private boolean containsPersonalData;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    private DeviceStatus status;

    protected Device() {
    }

    public Device(Long ownerId, DeviceType deviceType, String brand, String model,
                  double weightKg, DeviceCondition condition, boolean containsPersonalData) {
        updateDetails(ownerId, deviceType, brand, model, weightKg, condition, containsPersonalData);
        this.status = DeviceStatus.REGISTERED;
    }

    public void updateDetails(Long ownerId, DeviceType deviceType, String brand, String model,
                              double weightKg, DeviceCondition condition, boolean containsPersonalData) {
        this.ownerId = ownerId;
        this.deviceType = deviceType;
        this.brand = brand.trim();
        this.model = model.trim();
        this.weightKg = weightKg;
        this.condition = condition;
        this.containsPersonalData = containsPersonalData;
    }

    // Section 3: Device Status Rules
    public void changeStatus(DeviceStatus newStatus) {
        this.status = newStatus;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public DeviceType getDeviceType() {
        return deviceType;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public DeviceCondition getCondition() {
        return condition;
    }

    public boolean isContainsPersonalData() {
        return containsPersonalData;
    }

    public DeviceStatus getStatus() {
        return status;
    }
}

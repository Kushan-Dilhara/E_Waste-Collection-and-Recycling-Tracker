package com.ewaste.deviceservice.model;

// Section 1: Device Registry
public enum DeviceStatus {
    REGISTERED,
    COLLECTED,
    RECYCLED;

    // Section 3: Device Status Rules
    public boolean canMoveTo(DeviceStatus next) {
        return next.ordinal() == this.ordinal() + 1;
    }
}

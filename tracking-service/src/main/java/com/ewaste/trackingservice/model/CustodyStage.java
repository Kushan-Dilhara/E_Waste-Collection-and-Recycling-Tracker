package com.ewaste.trackingservice.model;

// Section 1: Custody Events
public enum CustodyStage {
    COLLECTED_FROM_USER,
    IN_TRANSIT,
    AT_FACILITY,
    RECYCLED;

    // Section 3: Custody Chain Order
    public boolean canFollow(CustodyStage previous) {
        if (previous == null) {
            return this == COLLECTED_FROM_USER;
        }
        return this.ordinal() == previous.ordinal() + 1;
    }
}

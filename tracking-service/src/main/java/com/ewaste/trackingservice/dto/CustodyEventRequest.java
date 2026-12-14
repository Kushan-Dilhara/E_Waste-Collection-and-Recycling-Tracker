package com.ewaste.trackingservice.dto;

import com.ewaste.trackingservice.model.CustodyStage;

// Section 1: Custody Events
public record CustodyEventRequest(
        Long deviceId,
        CustodyStage stage,
        String handledBy,
        String location,
        String note
) {
}

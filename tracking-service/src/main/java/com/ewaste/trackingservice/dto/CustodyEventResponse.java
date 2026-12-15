package com.ewaste.trackingservice.dto;

import com.ewaste.trackingservice.model.CustodyEvent;
import com.ewaste.trackingservice.model.CustodyStage;

import java.time.LocalDateTime;

// Section 1: Custody Events
public record CustodyEventResponse(
        Long id,
        Long deviceId,
        CustodyStage stage,
        String handledBy,
        String location,
        String note,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {

    public static CustodyEventResponse from(CustodyEvent event) {
        return new CustodyEventResponse(
                event.getId(),
                event.getDeviceId(),
                event.getStage(),
                event.getHandledBy(),
                event.getLocation(),
                event.getNote(),
                event.getCreatedAt(),
                event.getUpdatedAt());
    }
}

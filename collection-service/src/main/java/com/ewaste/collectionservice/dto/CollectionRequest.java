package com.ewaste.collectionservice.dto;

import com.ewaste.collectionservice.model.TimeSlot;

import java.time.LocalDate;
import java.util.List;

// Section 1: Pickup Booking
public record CollectionRequest(
        Long userId,
        List<Long> deviceIds,
        LocalDate pickupDate,
        TimeSlot timeSlot,
        String city,
        String address
) {
}

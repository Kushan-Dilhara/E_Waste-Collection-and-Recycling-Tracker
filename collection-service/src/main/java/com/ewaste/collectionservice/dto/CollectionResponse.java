package com.ewaste.collectionservice.dto;

import com.ewaste.collectionservice.model.CollectionBooking;
import com.ewaste.collectionservice.model.CollectionStatus;
import com.ewaste.collectionservice.model.TimeSlot;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

// Section 1: Pickup Booking
public record CollectionResponse(
        Long id,
        Long userId,
        List<Long> deviceIds,
        LocalDate pickupDate,
        TimeSlot timeSlot,
        String city,
        String address,
        CollectionStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {

    public static CollectionResponse from(CollectionBooking booking) {
        return new CollectionResponse(
                booking.getId(),
                booking.getUserId(),
                booking.getDeviceIds(),
                booking.getPickupDate(),
                booking.getTimeSlot(),
                booking.getCity(),
                booking.getAddress(),
                booking.getStatus(),
                booking.getCreatedAt(),
                booking.getUpdatedAt());
    }
}

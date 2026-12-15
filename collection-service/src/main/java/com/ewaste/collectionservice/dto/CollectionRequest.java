package com.ewaste.collectionservice.dto;

import com.ewaste.collectionservice.model.TimeSlot;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.List;

// Section 1: Pickup Booking
public record CollectionRequest(

        // Section 2: Booking Validation
        @NotNull(message = "User id is required")
        @Positive(message = "User id must be a positive number")
        Long userId,

        @NotEmpty(message = "At least one device id is required")
        @Size(max = 10, message = "A booking can have at most 10 devices")
        List<@NotNull(message = "Device id cannot be empty")
             @Positive(message = "Device ids must be positive numbers") Long> deviceIds,

        @NotNull(message = "Pickup date is required, e.g. 2027-06-15")
        @Future(message = "Pickup date must be in the future")
        LocalDate pickupDate,

        @NotNull(message = "Time slot is required: MORNING, AFTERNOON or EVENING")
        TimeSlot timeSlot,

        @NotBlank(message = "City is required")
        @Size(max = 60, message = "City must be at most 60 characters")
        String city,

        @NotBlank(message = "Address is required")
        @Size(max = 255, message = "Address must be at most 255 characters")
        String address
) {
}

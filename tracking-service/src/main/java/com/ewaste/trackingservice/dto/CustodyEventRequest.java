package com.ewaste.trackingservice.dto;

import com.ewaste.trackingservice.model.CustodyStage;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

// Section 1: Custody Events
public record CustodyEventRequest(

        // Section 2: Event Validation
        @NotNull(message = "Device id is required")
        @Positive(message = "Device id must be a positive number")
        Long deviceId,

        @NotNull(message = "Stage is required: COLLECTED_FROM_USER, IN_TRANSIT, AT_FACILITY or RECYCLED")
        CustodyStage stage,

        @NotBlank(message = "Handled by is required, e.g. the driver or recycler name")
        @Size(max = 100, message = "Handled by must be at most 100 characters")
        String handledBy,

        @NotBlank(message = "Location is required")
        @Size(max = 100, message = "Location must be at most 100 characters")
        String location,

        @Size(max = 255, message = "Note must be at most 255 characters")
        String note
) {
}

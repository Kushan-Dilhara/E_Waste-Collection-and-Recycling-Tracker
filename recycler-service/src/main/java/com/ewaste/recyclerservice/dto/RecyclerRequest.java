package com.ewaste.recyclerservice.dto;

import com.ewaste.recyclerservice.model.DeviceType;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.Set;

// Section 1: Recycler Registry
public record RecyclerRequest(

        // Section 2: Recycler Validation
        @NotBlank(message = "Name is required")
        @Size(max = 100, message = "Name must be at most 100 characters")
        String name,

        @NotBlank(message = "Licence number is required")
        @Pattern(regexp = "^CEA-\\d{4}-\\d{3}$",
                message = "Licence number must be in the format CEA-YYYY-NNN, e.g. CEA-2026-001")
        String licenceNumber,

        @NotNull(message = "Licence expiry date is required, e.g. 2027-12-31")
        @Future(message = "Licence expiry date must be in the future")
        LocalDate licenceExpiryDate,

        @NotBlank(message = "City is required")
        @Size(max = 60, message = "City must be at most 60 characters")
        String city,

        @NotBlank(message = "Address is required")
        @Size(max = 255, message = "Address must be at most 255 characters")
        String address,

        @NotEmpty(message = "At least one accepted device type is required")
        Set<@NotNull(message = "Device type cannot be empty") DeviceType> acceptedTypes,

        @NotNull(message = "Daily capacity is required")
        @DecimalMin(value = "1", message = "Daily capacity must be at least 1 kg")
        @DecimalMax(value = "100000", message = "Daily capacity must be at most 100000 kg")
        Double dailyCapacityKg
) {
}

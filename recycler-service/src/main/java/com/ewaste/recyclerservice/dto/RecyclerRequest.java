package com.ewaste.recyclerservice.dto;

import com.ewaste.recyclerservice.model.DeviceType;

import java.time.LocalDate;
import java.util.Set;

// Section 1: Recycler Registry
public record RecyclerRequest(
        String name,
        String licenceNumber,
        LocalDate licenceExpiryDate,
        String city,
        String address,
        Set<DeviceType> acceptedTypes,
        Double dailyCapacityKg
) {
}

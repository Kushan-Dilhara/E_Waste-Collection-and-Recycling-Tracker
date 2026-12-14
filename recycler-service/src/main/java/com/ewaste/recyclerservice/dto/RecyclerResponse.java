package com.ewaste.recyclerservice.dto;

import com.ewaste.recyclerservice.model.DeviceType;
import com.ewaste.recyclerservice.model.Recycler;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

// Section 1: Recycler Registry
public record RecyclerResponse(
        Long id,
        String name,
        String licenceNumber,
        LocalDate licenceExpiryDate,
        String city,
        String address,
        List<DeviceType> acceptedTypes,
        double dailyCapacityKg,
        double currentLoadKg,
        double remainingCapacityKg,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {

    public static RecyclerResponse from(Recycler recycler) {
        return new RecyclerResponse(
                recycler.getId(),
                recycler.getName(),
                recycler.getLicenceNumber(),
                recycler.getLicenceExpiryDate(),
                recycler.getCity(),
                recycler.getAddress(),
                recycler.getAcceptedTypes().stream().sorted().toList(),
                recycler.getDailyCapacityKg(),
                recycler.getCurrentLoadKg(),
                recycler.getRemainingCapacityKg(),
                recycler.getCreatedAt(),
                recycler.getUpdatedAt());
    }
}

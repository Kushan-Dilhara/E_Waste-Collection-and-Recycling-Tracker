package com.ewaste.recyclerservice.service;

import com.ewaste.recyclerservice.dto.RecyclerRequest;
import com.ewaste.recyclerservice.dto.RecyclerResponse;
import com.ewaste.recyclerservice.model.DeviceType;

import java.util.List;

// Section 1: Recycler Registry
public interface RecyclerService {

    RecyclerResponse createRecycler(RecyclerRequest request);

    RecyclerResponse getRecyclerById(Long id);

    List<RecyclerResponse> getRecyclers(DeviceType accepts, String city);

    RecyclerResponse updateRecycler(Long id, RecyclerRequest request);

    void deleteRecycler(Long id);

    // Section 3: Capacity Control
    RecyclerResponse addLoad(Long id, double weightKg);

    // Section 4: Device Acceptance
    RecyclerResponse acceptDevice(Long id, Long deviceId);
}

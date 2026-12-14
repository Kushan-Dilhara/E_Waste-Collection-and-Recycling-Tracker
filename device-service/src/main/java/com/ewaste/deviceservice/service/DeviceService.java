package com.ewaste.deviceservice.service;

import com.ewaste.deviceservice.dto.DeviceRequest;
import com.ewaste.deviceservice.dto.DeviceResponse;
import com.ewaste.deviceservice.model.DeviceStatus;
import com.ewaste.deviceservice.model.DeviceType;

import java.util.List;

// Section 1: Device Registry
public interface DeviceService {

    DeviceResponse createDevice(DeviceRequest request);

    DeviceResponse getDeviceById(Long id);

    List<DeviceResponse> getDevices(DeviceType type, Long ownerId);

    DeviceResponse updateDevice(Long id, DeviceRequest request);

    void deleteDevice(Long id);

    // Section 3: Device Status Rules
    DeviceResponse changeStatus(Long id, DeviceStatus newStatus);
}

package com.ewaste.recyclerservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// Section 4: Device Acceptance
@FeignClient(name = "device-service")
public interface DeviceClient {

    @GetMapping("/api/devices/{id}")
    DeviceDTO getDeviceById(@PathVariable("id") Long id);
}

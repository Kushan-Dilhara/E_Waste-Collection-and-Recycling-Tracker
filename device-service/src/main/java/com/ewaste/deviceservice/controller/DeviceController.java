package com.ewaste.deviceservice.controller;

import com.ewaste.deviceservice.dto.DeviceRequest;
import com.ewaste.deviceservice.dto.DeviceResponse;
import com.ewaste.deviceservice.model.DeviceStatus;
import com.ewaste.deviceservice.model.DeviceType;
import com.ewaste.deviceservice.service.DeviceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// Section 1: Device Registry
@RestController
@RequestMapping("/api/devices")
@Tag(name = "Devices", description = "Register and manage old electronic devices")
public class DeviceController {

    private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @PostMapping
    @Operation(summary = "Register a new device")
    public ResponseEntity<DeviceResponse> createDevice(@Valid @RequestBody DeviceRequest request) {
        DeviceResponse created = deviceService.createDevice(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get one device by id")
    public DeviceResponse getDevice(@PathVariable("id") Long id) {
        return deviceService.getDeviceById(id);
    }

    @GetMapping
    @Operation(summary = "List devices, optionally filtered by type and/or owner")
    public List<DeviceResponse> getDevices(
            @RequestParam(name = "type", required = false) DeviceType type,
            @RequestParam(name = "ownerId", required = false) Long ownerId) {
        return deviceService.getDevices(type, ownerId);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a device")
    public DeviceResponse updateDevice(@PathVariable("id") Long id, @Valid @RequestBody DeviceRequest request) {
        return deviceService.updateDevice(id, request);
    }

    // Section 3: Device Status Rules
    @PatchMapping("/{id}/status")
    @Operation(summary = "Move a device to its next status")
    public DeviceResponse changeStatus(@PathVariable("id") Long id,
                                       @RequestParam(name = "status") DeviceStatus status) {
        return deviceService.changeStatus(id, status);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a device")
    public ResponseEntity<Void> deleteDevice(@PathVariable("id") Long id) {
        deviceService.deleteDevice(id);
        return ResponseEntity.noContent().build();
    }
}

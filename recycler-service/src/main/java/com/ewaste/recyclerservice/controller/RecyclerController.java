package com.ewaste.recyclerservice.controller;

import com.ewaste.recyclerservice.dto.RecyclerRequest;
import com.ewaste.recyclerservice.dto.RecyclerResponse;
import com.ewaste.recyclerservice.model.DeviceType;
import com.ewaste.recyclerservice.service.RecyclerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// Section 1: Recycler Registry
@RestController
@RequestMapping("/api/recyclers")
@Tag(name = "Recyclers", description = "Register and manage licensed recycling facilities")
public class RecyclerController {

    private final RecyclerService recyclerService;

    public RecyclerController(RecyclerService recyclerService) {
        this.recyclerService = recyclerService;
    }

    @PostMapping
    @Operation(summary = "Register a new recycler")
    public ResponseEntity<RecyclerResponse> createRecycler(@Valid @RequestBody RecyclerRequest request) {
        RecyclerResponse created = recyclerService.createRecycler(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get one recycler by id")
    public RecyclerResponse getRecycler(@PathVariable("id") Long id) {
        return recyclerService.getRecyclerById(id);
    }

    @GetMapping
    @Operation(summary = "List recyclers, optionally filtered by accepted device type and/or city")
    public List<RecyclerResponse> getRecyclers(
            @RequestParam(name = "accepts", required = false) DeviceType accepts,
            @RequestParam(name = "city", required = false) String city) {
        return recyclerService.getRecyclers(accepts, city);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a recycler")
    public RecyclerResponse updateRecycler(@PathVariable("id") Long id,
                                           @Valid @RequestBody RecyclerRequest request) {
        return recyclerService.updateRecycler(id, request);
    }

    // Section 3: Capacity Control
    @PutMapping("/{id}/load")
    @Operation(summary = "Add load (kg) to a recycler, within its daily capacity")
    public RecyclerResponse addLoad(@PathVariable("id") Long id,
                                    @RequestParam(name = "weightKg") double weightKg) {
        return recyclerService.addLoad(id, weightKg);
    }

    // Section 4: Device Acceptance
    @PutMapping("/{id}/devices/{deviceId}")
    @Operation(summary = "Accept a device from device-service, checking its type and the daily capacity")
    public RecyclerResponse acceptDevice(@PathVariable("id") Long id,
                                         @PathVariable("deviceId") Long deviceId) {
        return recyclerService.acceptDevice(id, deviceId);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a recycler")
    public ResponseEntity<Void> deleteRecycler(@PathVariable("id") Long id) {
        recyclerService.deleteRecycler(id);
        return ResponseEntity.noContent().build();
    }
}

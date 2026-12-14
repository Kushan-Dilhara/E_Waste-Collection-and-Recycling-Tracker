package com.ewaste.trackingservice.controller;

import com.ewaste.trackingservice.dto.CustodyEventRequest;
import com.ewaste.trackingservice.dto.CustodyEventResponse;
import com.ewaste.trackingservice.service.TrackingService;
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

// Section 1: Custody Events
@RestController
@RequestMapping("/api/tracking")
@Tag(name = "Tracking", description = "Chain of custody for every device")
public class TrackingController {

    private final TrackingService trackingService;

    public TrackingController(TrackingService trackingService) {
        this.trackingService = trackingService;
    }

    @PostMapping
    @Operation(summary = "Record a custody event for a device")
    public ResponseEntity<CustodyEventResponse> recordEvent(@Valid @RequestBody CustodyEventRequest request) {
        CustodyEventResponse created = trackingService.recordEvent(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get one custody event by id")
    public CustodyEventResponse getEvent(@PathVariable("id") Long id) {
        return trackingService.getEventById(id);
    }

    @GetMapping
    @Operation(summary = "List events, or the history of one device (oldest first)")
    public List<CustodyEventResponse> getEvents(
            @RequestParam(name = "deviceId", required = false) Long deviceId) {
        return trackingService.getEvents(deviceId);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update who handled an event, where, and the note")
    public CustodyEventResponse updateEvent(@PathVariable("id") Long id,
                                            @Valid @RequestBody CustodyEventRequest request) {
        return trackingService.updateEvent(id, request);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a custody event")
    public ResponseEntity<Void> deleteEvent(@PathVariable("id") Long id) {
        trackingService.deleteEvent(id);
        return ResponseEntity.noContent().build();
    }
}

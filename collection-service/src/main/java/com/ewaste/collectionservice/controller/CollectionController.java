package com.ewaste.collectionservice.controller;

import com.ewaste.collectionservice.dto.CollectionRequest;
import com.ewaste.collectionservice.dto.CollectionResponse;
import com.ewaste.collectionservice.service.CollectionService;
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

// Section 1: Pickup Booking
@RestController
@RequestMapping("/api/collections")
@Tag(name = "Collections", description = "Book and manage e-waste pickups")
public class CollectionController {

    private final CollectionService collectionService;

    public CollectionController(CollectionService collectionService) {
        this.collectionService = collectionService;
    }

    @PostMapping
    @Operation(summary = "Book a pickup")
    public ResponseEntity<CollectionResponse> createBooking(@Valid @RequestBody CollectionRequest request) {
        CollectionResponse created = collectionService.createBooking(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get one booking by id")
    public CollectionResponse getBooking(@PathVariable("id") Long id) {
        return collectionService.getBookingById(id);
    }

    @GetMapping
    @Operation(summary = "List bookings, optionally filtered by user")
    public List<CollectionResponse> getBookings(
            @RequestParam(name = "userId", required = false) Long userId) {
        return collectionService.getBookings(userId);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a booking")
    public CollectionResponse updateBooking(@PathVariable("id") Long id,
                                            @Valid @RequestBody CollectionRequest request) {
        return collectionService.updateBooking(id, request);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a booking")
    public ResponseEntity<Void> deleteBooking(@PathVariable("id") Long id) {
        collectionService.deleteBooking(id);
        return ResponseEntity.noContent().build();
    }
}

package com.ewaste.collectionservice.service;

import com.ewaste.collectionservice.dto.CollectionRequest;
import com.ewaste.collectionservice.dto.CollectionResponse;

import java.util.List;

// Section 1: Pickup Booking
public interface CollectionService {

    CollectionResponse createBooking(CollectionRequest request);

    CollectionResponse getBookingById(Long id);

    List<CollectionResponse> getBookings(Long userId);

    CollectionResponse updateBooking(Long id, CollectionRequest request);

    void deleteBooking(Long id);
}

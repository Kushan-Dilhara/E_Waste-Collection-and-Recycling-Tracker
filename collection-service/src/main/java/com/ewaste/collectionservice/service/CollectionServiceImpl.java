package com.ewaste.collectionservice.service;

import com.ewaste.collectionservice.dto.CollectionRequest;
import com.ewaste.collectionservice.dto.CollectionResponse;
import com.ewaste.collectionservice.exception.ResourceNotFoundException;
import com.ewaste.collectionservice.model.CollectionBooking;
import com.ewaste.collectionservice.repository.CollectionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// Section 1: Pickup Booking
@Service
@Transactional
public class CollectionServiceImpl implements CollectionService {

    private final CollectionRepository collectionRepository;

    public CollectionServiceImpl(CollectionRepository collectionRepository) {
        this.collectionRepository = collectionRepository;
    }

    @Override
    public CollectionResponse createBooking(CollectionRequest request) {
        CollectionBooking booking = new CollectionBooking(
                request.userId(),
                request.deviceIds(),
                request.pickupDate(),
                request.timeSlot(),
                request.city(),
                request.address());

        return CollectionResponse.from(collectionRepository.save(booking));
    }

    @Override
    @Transactional(readOnly = true)
    public CollectionResponse getBookingById(Long id) {
        return CollectionResponse.from(findBookingOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CollectionResponse> getBookings(Long userId) {
        List<CollectionBooking> bookings = userId != null
                ? collectionRepository.findByUserId(userId)
                : collectionRepository.findAll();

        return bookings.stream().map(CollectionResponse::from).toList();
    }

    @Override
    public CollectionResponse updateBooking(Long id, CollectionRequest request) {
        CollectionBooking booking = findBookingOrThrow(id);

        booking.updateDetails(
                request.userId(),
                request.deviceIds(),
                request.pickupDate(),
                request.timeSlot(),
                request.city(),
                request.address());

        return CollectionResponse.from(collectionRepository.saveAndFlush(booking));
    }

    @Override
    public void deleteBooking(Long id) {
        CollectionBooking booking = findBookingOrThrow(id);
        collectionRepository.delete(booking);
    }

    private CollectionBooking findBookingOrThrow(Long id) {
        return collectionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Collection booking", id));
    }
}

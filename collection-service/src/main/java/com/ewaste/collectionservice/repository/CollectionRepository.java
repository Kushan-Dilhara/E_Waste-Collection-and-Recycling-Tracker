package com.ewaste.collectionservice.repository;

import com.ewaste.collectionservice.model.CollectionBooking;
import com.ewaste.collectionservice.model.CollectionStatus;
import com.ewaste.collectionservice.model.TimeSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

// Section 1: Pickup Booking
@Repository
public interface CollectionRepository extends JpaRepository<CollectionBooking, Long> {

    List<CollectionBooking> findByUserId(Long userId);

    // Section 3: Slot Capacity
    long countByCityIgnoreCaseAndPickupDateAndTimeSlotAndStatus(
            String city, LocalDate pickupDate, TimeSlot timeSlot, CollectionStatus status);

    long countByCityIgnoreCaseAndPickupDateAndTimeSlotAndStatusAndIdNot(
            String city, LocalDate pickupDate, TimeSlot timeSlot, CollectionStatus status, Long id);
}

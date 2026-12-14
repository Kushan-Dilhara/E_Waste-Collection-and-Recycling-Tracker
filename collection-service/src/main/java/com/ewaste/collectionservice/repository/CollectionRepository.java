package com.ewaste.collectionservice.repository;

import com.ewaste.collectionservice.model.CollectionBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// Section 1: Pickup Booking
@Repository
public interface CollectionRepository extends JpaRepository<CollectionBooking, Long> {

    List<CollectionBooking> findByUserId(Long userId);
}

package com.ewaste.trackingservice.repository;

import com.ewaste.trackingservice.model.CustodyEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

// Section 1: Custody Events
@Repository
public interface CustodyEventRepository extends JpaRepository<CustodyEvent, Long> {

    List<CustodyEvent> findByDeviceIdOrderByIdAsc(Long deviceId);

    // Section 3: Custody Chain Order
    Optional<CustodyEvent> findTopByDeviceIdOrderByIdDesc(Long deviceId);
}

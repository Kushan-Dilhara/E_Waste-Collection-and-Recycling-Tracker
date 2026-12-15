package com.ewaste.collectionservice.model;

import com.ewaste.collectionservice.common.BaseEntity;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Section 1: Pickup Booking
@Entity
@Table(name = "collection_bookings")
public class CollectionBooking extends BaseEntity {

    @Column(nullable = false)
    private Long userId;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "booking_devices", joinColumns = @JoinColumn(name = "booking_id"))
    @Column(name = "device_id", nullable = false)
    private List<Long> deviceIds = new ArrayList<>();

    @Column(nullable = false)
    private LocalDate pickupDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private TimeSlot timeSlot;

    @Column(nullable = false, length = 60)
    private String city;

    @Column(nullable = false)
    private String address;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private CollectionStatus status;

    protected CollectionBooking() {
    }

    public CollectionBooking(Long userId, List<Long> deviceIds, LocalDate pickupDate,
                             TimeSlot timeSlot, String city, String address) {
        updateDetails(userId, deviceIds, pickupDate, timeSlot, city, address);
        this.status = CollectionStatus.BOOKED;
    }

    public void updateDetails(Long userId, List<Long> deviceIds, LocalDate pickupDate,
                              TimeSlot timeSlot, String city, String address) {
        this.userId = userId;
        this.deviceIds.clear();
        this.deviceIds.addAll(deviceIds);
        this.pickupDate = pickupDate;
        this.timeSlot = timeSlot;
        this.city = city.trim();
        this.address = address.trim();
    }

    public Long getUserId() {
        return userId;
    }

    public List<Long> getDeviceIds() {
        return List.copyOf(deviceIds);
    }

    public LocalDate getPickupDate() {
        return pickupDate;
    }

    public TimeSlot getTimeSlot() {
        return timeSlot;
    }

    public String getCity() {
        return city;
    }

    public String getAddress() {
        return address;
    }

    public CollectionStatus getStatus() {
        return status;
    }
}

package com.ewaste.recyclerservice.model;

import com.ewaste.recyclerservice.common.BaseEntity;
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
import java.util.HashSet;
import java.util.Set;

// Section 1: Recycler Registry
@Entity
@Table(name = "recyclers")
public class Recycler extends BaseEntity {

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, unique = true, length = 20)
    private String licenceNumber;

    @Column(nullable = false)
    private LocalDate licenceExpiryDate;

    @Column(nullable = false, length = 60)
    private String city;

    @Column(nullable = false)
    private String address;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "recycler_accepted_types", joinColumns = @JoinColumn(name = "recycler_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "device_type", nullable = false, length = 20)
    private Set<DeviceType> acceptedTypes = new HashSet<>();

    @Column(nullable = false)
    private double dailyCapacityKg;

    @Column(nullable = false)
    private double currentLoadKg;

    protected Recycler() {
    }

    public Recycler(String name, String licenceNumber, LocalDate licenceExpiryDate, String city,
                    String address, Set<DeviceType> acceptedTypes, double dailyCapacityKg) {
        updateDetails(name, licenceNumber, licenceExpiryDate, city, address, acceptedTypes, dailyCapacityKg);
        this.currentLoadKg = 0;
    }

    public void updateDetails(String name, String licenceNumber, LocalDate licenceExpiryDate, String city,
                              String address, Set<DeviceType> acceptedTypes, double dailyCapacityKg) {
        this.name = name.trim();
        this.licenceNumber = licenceNumber.trim().toUpperCase();
        this.licenceExpiryDate = licenceExpiryDate;
        this.city = city.trim();
        this.address = address.trim();
        this.acceptedTypes.clear();
        this.acceptedTypes.addAll(acceptedTypes);
        this.dailyCapacityKg = dailyCapacityKg;
    }

    // Section 3: Capacity Control
    public double getRemainingCapacityKg() {
        return dailyCapacityKg - currentLoadKg;
    }

    public void addLoad(double weightKg) {
        this.currentLoadKg += weightKg;
    }

    public String getName() {
        return name;
    }

    public String getLicenceNumber() {
        return licenceNumber;
    }

    public LocalDate getLicenceExpiryDate() {
        return licenceExpiryDate;
    }

    public String getCity() {
        return city;
    }

    public String getAddress() {
        return address;
    }

    public Set<DeviceType> getAcceptedTypes() {
        return Set.copyOf(acceptedTypes);
    }

    public double getDailyCapacityKg() {
        return dailyCapacityKg;
    }

    public double getCurrentLoadKg() {
        return currentLoadKg;
    }
}

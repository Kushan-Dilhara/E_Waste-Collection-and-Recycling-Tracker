package com.ewaste.userservice.model;

import com.ewaste.userservice.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class User extends BaseEntity {

    @Column(nullable = false, length = 100)
    private String fullName;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(nullable = false, length = 15)
    private String phone;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false, length = 60)
    private String city;

    // Section 2: District Validation
    @Column(nullable = false, length = 30)
    private String district;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private UserType userType;

    // Section 1: User Status
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private UserStatus status;

    protected User() {
    }

    public User(String fullName, String email, String phone, String address,
                String city, String district, UserType userType) {
        updateDetails(fullName, email, phone, address, city, district, userType);
        this.status = UserStatus.ACTIVE;
    }

    public void updateDetails(String fullName, String email, String phone, String address,
                              String city, String district, UserType userType) {
        this.fullName = fullName.trim();
        this.email = email.trim().toLowerCase();
        this.phone = phone.trim();
        this.address = address.trim();
        this.city = city.trim();
        this.district = district;
        this.userType = userType;
    }

    // Section 1: User Status
    public void deactivate() {
        this.status = UserStatus.INACTIVE;
    }

    public void activate() {
        this.status = UserStatus.ACTIVE;
    }

    public boolean isActive() {
        return status == UserStatus.ACTIVE;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public String getCity() {
        return city;
    }

    // Section 2: District Validation
    public String getDistrict() {
        return district;
    }

    public UserType getUserType() {
        return userType;
    }

    // Section 1: User Status
    public UserStatus getStatus() {
        return status;
    }
}

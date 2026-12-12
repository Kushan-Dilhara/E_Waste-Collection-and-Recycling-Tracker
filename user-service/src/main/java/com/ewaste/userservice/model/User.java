package com.ewaste.userservice.model;

import com.ewaste.userservice.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

/**
 * A person or organisation that recycles devices.
 *
 * OOP:
 *  - INHERITANCE: extends BaseEntity, so it automatically has id, createdAt, updatedAt.
 *  - ENCAPSULATION: all fields are private; there are no public setters.
 *    The only way to change a user is updateDetails(), which keeps the data consistent
 *    (e.g. the email is always stored in lower case).
 */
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

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private UserType userType;

    /** Required by JPA. Not for use in our own code. */
    protected User() {
    }

    public User(String fullName, String email, String phone, String address, String city, UserType userType) {
        updateDetails(fullName, email, phone, address, city, userType);
    }

    /** The single place where a user's details are changed. */
    public void updateDetails(String fullName, String email, String phone, String address, String city, UserType userType) {
        this.fullName = fullName.trim();
        this.email = email.trim().toLowerCase();
        this.phone = phone.trim();
        this.address = address.trim();
        this.city = city.trim();
        this.userType = userType;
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

    public UserType getUserType() {
        return userType;
    }
}

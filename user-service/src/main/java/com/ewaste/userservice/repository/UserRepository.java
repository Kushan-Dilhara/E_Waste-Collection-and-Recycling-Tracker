package com.ewaste.userservice.repository;

import com.ewaste.userservice.model.User;
import com.ewaste.userservice.model.UserStatus;
import com.ewaste.userservice.model.UserType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);

    List<User> findByUserType(UserType userType);

    List<User> findByCityIgnoreCase(String city);

    List<User> findByUserTypeAndCityIgnoreCase(UserType userType, String city);

    // Section 3: User Statistics
    long countByStatus(UserStatus status);

    long countByUserType(UserType userType);

    @Query("SELECT u.district, COUNT(u) FROM User u GROUP BY u.district ORDER BY COUNT(u) DESC")
    List<Object[]> countUsersByDistrict();
}

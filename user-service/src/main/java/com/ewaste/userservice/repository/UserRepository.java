package com.ewaste.userservice.repository;

import com.ewaste.userservice.model.User;
import com.ewaste.userservice.model.UserType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository layer: talks to the database.
 * JpaRepository already gives us save, findById, findAll, delete ...
 * Spring writes the SQL for the extra methods below from their NAMES.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);

    List<User> findByUserType(UserType userType);

    List<User> findByCityIgnoreCase(String city);

    List<User> findByUserTypeAndCityIgnoreCase(UserType userType, String city);
}

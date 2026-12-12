package com.ewaste.userservice.service;

import com.ewaste.userservice.dto.UserRequest;
import com.ewaste.userservice.dto.UserResponse;
import com.ewaste.userservice.exception.DuplicateResourceException;
import com.ewaste.userservice.exception.ResourceNotFoundException;
import com.ewaste.userservice.model.User;
import com.ewaste.userservice.model.UserType;
import com.ewaste.userservice.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service layer: all business rules live here (not in the controller).
 * OOP: POLYMORPHISM - this class is used through the UserService interface.
 */
@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    // Constructor injection: Spring passes in the repository automatically
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserResponse createUser(UserRequest request) {
        String email = normaliseEmail(request.email());
        if (userRepository.existsByEmail(email)) {
            throw new DuplicateResourceException("A user with email " + email + " already exists");
        }

        User user = new User(
                request.fullName(),
                email,
                request.phone(),
                request.address(),
                request.city(),
                request.userType());

        return UserResponse.from(userRepository.save(user));
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id) {
        return UserResponse.from(findUserOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> getUsers(UserType type, String city) {
        boolean hasCity = city != null && !city.isBlank();

        List<User> users;
        if (type != null && hasCity) {
            users = userRepository.findByUserTypeAndCityIgnoreCase(type, city.trim());
        } else if (type != null) {
            users = userRepository.findByUserType(type);
        } else if (hasCity) {
            users = userRepository.findByCityIgnoreCase(city.trim());
        } else {
            users = userRepository.findAll();
        }

        return users.stream().map(UserResponse::from).toList();
    }

    @Override
    public UserResponse updateUser(Long id, UserRequest request) {
        User user = findUserOrThrow(id);

        String email = normaliseEmail(request.email());
        if (userRepository.existsByEmailAndIdNot(email, id)) {
            throw new DuplicateResourceException("Another user already uses email " + email);
        }

        user.updateDetails(
                request.fullName(),
                email,
                request.phone(),
                request.address(),
                request.city(),
                request.userType());

        // saveAndFlush writes to the database now, so updatedAt in the response is the new value
        return UserResponse.from(userRepository.saveAndFlush(user));
    }

    @Override
    public void deleteUser(Long id) {
        User user = findUserOrThrow(id);
        userRepository.delete(user);
    }

    // ---------- private helpers ----------

    private User findUserOrThrow(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", id));
    }

    private String normaliseEmail(String email) {
        return email.trim().toLowerCase();
    }
}

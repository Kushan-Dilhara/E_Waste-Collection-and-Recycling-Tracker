package com.ewaste.userservice.service;

import com.ewaste.userservice.dto.UserRequest;
import com.ewaste.userservice.dto.UserResponse;
import com.ewaste.userservice.exception.BusinessRuleException;
import com.ewaste.userservice.exception.DuplicateResourceException;
import com.ewaste.userservice.exception.ResourceNotFoundException;
import com.ewaste.userservice.model.User;
import com.ewaste.userservice.model.UserType;
import com.ewaste.userservice.repository.UserRepository;
import com.ewaste.userservice.validation.SriLankaDistricts;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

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
                officialDistrict(request.district()),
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
                officialDistrict(request.district()),
                request.userType());

        return UserResponse.from(userRepository.saveAndFlush(user));
    }

    @Override
    public void deleteUser(Long id) {
        User user = findUserOrThrow(id);
        userRepository.delete(user);
    }

    // Section 1: User Status
    @Override
    public UserResponse deactivateUser(Long id) {
        User user = findUserOrThrow(id);
        if (!user.isActive()) {
            throw new BusinessRuleException("User " + id + " is already inactive");
        }
        user.deactivate();
        return UserResponse.from(userRepository.saveAndFlush(user));
    }

    @Override
    public UserResponse activateUser(Long id) {
        User user = findUserOrThrow(id);
        if (user.isActive()) {
            throw new BusinessRuleException("User " + id + " is already active");
        }
        user.activate();
        return UserResponse.from(userRepository.saveAndFlush(user));
    }

    private User findUserOrThrow(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", id));
    }

    private String normaliseEmail(String email) {
        return email.trim().toLowerCase();
    }

    // Section 2: District Validation
    private String officialDistrict(String district) {
        return SriLankaDistricts.findOfficialName(district)
                .orElseThrow(() -> new BusinessRuleException("Unknown district: " + district));
    }
}

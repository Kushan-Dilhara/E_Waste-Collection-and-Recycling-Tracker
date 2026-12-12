package com.ewaste.userservice.service;

import com.ewaste.userservice.dto.UserRequest;
import com.ewaste.userservice.dto.UserResponse;
import com.ewaste.userservice.model.UserType;

import java.util.List;

/**
 * Service layer contract.
 * OOP: ABSTRACTION - the controller depends on this interface, not on the
 * implementation, so the implementation can change without touching the controller.
 */
public interface UserService {

    UserResponse createUser(UserRequest request);

    UserResponse getUserById(Long id);

    /** Both filters are optional; null means "do not filter by this". */
    List<UserResponse> getUsers(UserType type, String city);

    UserResponse updateUser(Long id, UserRequest request);

    void deleteUser(Long id);
}

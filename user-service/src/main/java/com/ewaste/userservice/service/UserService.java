package com.ewaste.userservice.service;

import com.ewaste.userservice.dto.UserRequest;
import com.ewaste.userservice.dto.UserResponse;
import com.ewaste.userservice.dto.UserStatsResponse;
import com.ewaste.userservice.model.UserType;

import java.util.List;

public interface UserService {

    UserResponse createUser(UserRequest request);

    UserResponse getUserById(Long id);

    List<UserResponse> getUsers(UserType type, String city);

    UserResponse updateUser(Long id, UserRequest request);

    void deleteUser(Long id);

    // Section 1: User Status
    UserResponse deactivateUser(Long id);

    UserResponse activateUser(Long id);

    // Section 3: User Statistics
    UserStatsResponse getStats();
}

package com.ewaste.userservice.controller;

import com.ewaste.userservice.dto.UserRequest;
import com.ewaste.userservice.dto.UserResponse;
import com.ewaste.userservice.dto.UserStatsResponse;
import com.ewaste.userservice.model.UserType;
import com.ewaste.userservice.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@Tag(name = "Users", description = "Register and manage households, businesses and schools")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @Operation(summary = "Register a new user")
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserRequest request) {
        UserResponse created = userService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get one user by id")
    public UserResponse getUser(@PathVariable("id") Long id) {
        return userService.getUserById(id);
    }

    @GetMapping
    @Operation(summary = "List users, optionally filtered by type and/or city")
    public List<UserResponse> getUsers(
            @RequestParam(name = "type", required = false) UserType type,
            @RequestParam(name = "city", required = false) String city) {
        return userService.getUsers(type, city);
    }

    // Section 3: User Statistics
    @GetMapping("/stats")
    @Operation(summary = "Count users by status, type and district")
    public UserStatsResponse getStats() {
        return userService.getStats();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a user")
    public UserResponse updateUser(@PathVariable("id") Long id, @Valid @RequestBody UserRequest request) {
        return userService.updateUser(id, request);
    }

    // Section 1: User Status
    @PatchMapping("/{id}/deactivate")
    @Operation(summary = "Deactivate a user")
    public UserResponse deactivateUser(@PathVariable("id") Long id) {
        return userService.deactivateUser(id);
    }

    @PatchMapping("/{id}/activate")
    @Operation(summary = "Activate a deactivated user")
    public UserResponse activateUser(@PathVariable("id") Long id) {
        return userService.activateUser(id);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a user")
    public ResponseEntity<Void> deleteUser(@PathVariable("id") Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}

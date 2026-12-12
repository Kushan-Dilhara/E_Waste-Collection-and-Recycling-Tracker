package com.ewaste.userservice.dto;

import com.ewaste.userservice.model.UserType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * The JSON body a client sends to create or update a user.
 * The annotations are checked automatically when the controller uses @Valid.
 * If any rule fails, GlobalExceptionHandler returns HTTP 400 with the messages below.
 */
public record UserRequest(

        @NotBlank(message = "Full name is required")
        @Size(max = 100, message = "Full name must be at most 100 characters")
        String fullName,

        @NotBlank(message = "Email is required")
        @Email(message = "Email must be a valid email address")
        @Size(max = 150, message = "Email must be at most 150 characters")
        String email,

        @NotBlank(message = "Phone is required")
        @Pattern(regexp = "^0\\d{9}$", message = "Phone must be 10 digits starting with 0, e.g. 0771234567")
        String phone,

        @NotBlank(message = "Address is required")
        @Size(max = 255, message = "Address must be at most 255 characters")
        String address,

        @NotBlank(message = "City is required")
        @Size(max = 60, message = "City must be at most 60 characters")
        String city,

        @NotNull(message = "User type is required: HOUSEHOLD, BUSINESS or SCHOOL")
        UserType userType
) {
}

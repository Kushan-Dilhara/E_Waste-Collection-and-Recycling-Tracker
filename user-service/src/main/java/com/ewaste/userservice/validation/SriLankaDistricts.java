package com.ewaste.userservice.validation;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

// Section 2: District Validation
public final class SriLankaDistricts {

    public static final List<String> ALL = List.of(
            "Ampara", "Anuradhapura", "Badulla", "Batticaloa", "Colombo",
            "Galle", "Gampaha", "Hambantota", "Jaffna", "Kalutara",
            "Kandy", "Kegalle", "Kilinochchi", "Kurunegala", "Mannar",
            "Matale", "Matara", "Monaragala", "Mullaitivu", "Nuwara Eliya",
            "Polonnaruwa", "Puttalam", "Ratnapura", "Trincomalee", "Vavuniya");

    private static final Map<String, String> BY_LOWER_CASE = ALL.stream()
            .collect(Collectors.toMap(String::toLowerCase, Function.identity()));

    private SriLankaDistricts() {
    }

    public static Optional<String> findOfficialName(String input) {
        if (input == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(BY_LOWER_CASE.get(input.trim().toLowerCase()));
    }
}

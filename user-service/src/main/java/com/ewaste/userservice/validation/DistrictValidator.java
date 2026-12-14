package com.ewaste.userservice.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

// Section 2: District Validation
public class DistrictValidator implements ConstraintValidator<ValidDistrict, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) {
            return true;
        }
        return SriLankaDistricts.findOfficialName(value).isPresent();
    }
}

package com.ewaste.userservice.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// Section 2: District Validation
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = DistrictValidator.class)
public @interface ValidDistrict {

    String message() default "District must be one of the 25 districts of Sri Lanka, "
            + "e.g. Colombo, Gampaha, Kandy";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}

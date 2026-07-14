package org.demo.springbootvalidations.customvalidations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PhoneNumberValidator
        implements ConstraintValidator<ValidPhoneNumber, String> {

    @Override
    public boolean isValid(
            String phoneNumber,
            ConstraintValidatorContext context) {

        if (phoneNumber == null) {
            return false;
        }

        return phoneNumber.matches("^[6-9][0-9]{9}$");
    }
}

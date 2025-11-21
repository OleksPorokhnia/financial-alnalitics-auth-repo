package com.alex.project.financialanaliticsauthservice.custom_annotation.validator_class;

import com.alex.project.financialanaliticsauthservice.custom_annotation.ValidPassword;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordValidator implements ConstraintValidator<ValidPassword, String> {
    @Override
    public boolean isValid(String s, ConstraintValidatorContext constraintValidatorContext) {
        if(!s.matches(".*\\\\d.*"))
            return false;

        if(!s.matches(".*[a-zA-Z].*"))
            return false;

        if(!s.matches(".*[!_*@#$%^&].*"))
            return false;

        return true;
    }
}

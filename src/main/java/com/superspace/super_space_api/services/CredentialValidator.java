package com.superspace.super_space_api.services;

import org.passay.*;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class CredentialValidator {
    public boolean isValidPassword(String password) {
        PasswordValidator validator = new PasswordValidator(Arrays.asList(
                new LengthRule(8, 25),
                new CharacterRule(EnglishCharacterData.Digit, 1),
                new CharacterRule(EnglishCharacterData.LowerCase, 1),
                new CharacterRule(EnglishCharacterData.UpperCase, 1),
                new CharacterRule(EnglishCharacterData.Special, 1),
                new WhitespaceRule()));

        RuleResult result = validator.validate(new PasswordData(password));
        return result.isValid();
    }

    public boolean isValidUsername(String username) {
        if (username == null) return false;
        int length = username.length();

        return length >= 3 && length <= 20 && username.matches("^[a-zA-Z0-9]+$");
    }

}

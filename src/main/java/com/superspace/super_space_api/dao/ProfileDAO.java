package com.superspace.super_space_api.dao;

import com.superspace.super_space_api.models.Profile;
import com.superspace.super_space_api.services.CredentialValidator;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Component
public class ProfileDAO {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final CredentialValidator credentialValidator;

    public ProfileDAO(UserRepository userRepository, PasswordEncoder passwordEncoder, CredentialValidator credentialValidator) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.credentialValidator = credentialValidator;
    }

    public Profile findByUsername(String currentUser) {
        Profile profile = userRepository.findByUsername(currentUser);
        if (profile == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }
        return profile;
    }

    public Profile createProfile(String username, String password, Profile.Role role, String faction) {
        if (!credentialValidator.isValidUsername(username)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid username");
        }

        if (!credentialValidator.isValidPassword(password)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid password");
        }

        Profile existingProfile = userRepository.findByUsername(username);
        if (existingProfile != null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "User already exists");
        }

        Profile newProfile = new Profile(List.of(), role, passwordEncoder.encode(password), username, faction);
        return userRepository.save(newProfile);
    }

}

package com.superspace.super_space_api.dao;

import com.superspace.super_space_api.models.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Component
public class ProfileDAO {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public ProfileDAO(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Profile findByUsername(String currentUser) {
        Profile profile = userRepository.findByUsername(currentUser);
        if (profile == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }
        return profile;
    }

    public Profile createProfile(String username, String password, Profile.Role role) {
        Profile profile = userRepository.findByUsername(username);
        if (profile != null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "User already exists");
        }

        Profile newProfile = new Profile(List.of(), role, passwordEncoder.encode(password), username);
        return userRepository.save(newProfile);
    }
}

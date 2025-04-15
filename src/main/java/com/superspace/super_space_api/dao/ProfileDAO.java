package com.superspace.super_space_api.dao;

import com.superspace.super_space_api.models.Profile;
import org.springframework.stereotype.Component;

@Component
public class ProfileDAO {

    private UserRepository userRepository;

    public ProfileDAO(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Profile findByUsername(String currentUser) {
        return userRepository.findByUsername(currentUser);
    }
}

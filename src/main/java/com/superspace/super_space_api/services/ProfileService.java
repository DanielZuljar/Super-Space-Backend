package com.superspace.super_space_api.services;

import com.superspace.super_space_api.dao.UserRepository;
import com.superspace.super_space_api.models.Profile;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import java.util.Collections;

@Service
public class ProfileService implements UserDetailsService {

    private final UserRepository userRepository;

    public ProfileService(UserRepository userDAO) {
        this.userRepository = userDAO;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Profile profile = userRepository.findByUsername(username);
        if (profile == null) {
            throw new UsernameNotFoundException("User '" + username + "' not found");
        }

        return new User(
                username,
                profile.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority(profile.getRole().name())));
    }
}

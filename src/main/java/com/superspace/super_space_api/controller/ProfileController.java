package com.superspace.super_space_api.controller;

import com.superspace.super_space_api.dao.ProfileDAO;
import com.superspace.super_space_api.models.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/profile")
public class ProfileController {

    private ProfileDAO profileDAO;

    public ProfileController(ProfileDAO profileDAO) {
        this.profileDAO = profileDAO;
    }

    @GetMapping
    public ResponseEntity<Profile> authenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String currentUser = (String) authentication.getPrincipal();

        Profile profile = this.profileDAO.findByUsername(currentUser);
        profile.setPassword("-");

        return ResponseEntity.ok(profile);
    }

}

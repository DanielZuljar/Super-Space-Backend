package com.superspace.super_space_api.controller;

import com.superspace.super_space_api.config.JWTUtil;
import com.superspace.super_space_api.dao.ProfileDAO;
import com.superspace.super_space_api.dto.LoginResponse;
import com.superspace.super_space_api.dto.ProfileDTO;
import com.superspace.super_space_api.dto.RegisterDTO;
import com.superspace.super_space_api.models.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final ProfileDAO profileDAO;
    private final AuthenticationManager authManager;
    private final JWTUtil jwtUtil;

    public AuthController(ProfileDAO profileDAO, AuthenticationManager authManager, JWTUtil jwtUtil) {
        this.profileDAO = profileDAO;
        this.authManager = authManager;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody ProfileDTO profileDTO) {
        try {
            UsernamePasswordAuthenticationToken authenticationToken =
                    new UsernamePasswordAuthenticationToken(profileDTO.username, profileDTO.password);

            authManager.authenticate(authenticationToken);

            String token = jwtUtil.generateToken(profileDTO.username);

            Profile account = profileDAO.findByUsername(profileDTO.username);
            LoginResponse loginResponse = new LoginResponse(account.getUsername(), token);

            return ResponseEntity.ok(loginResponse);
        } catch (AuthenticationException authExc) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "No valid credentials");
        }
    }

    @PostMapping("/register")
    public ResponseEntity<LoginResponse> register(@RequestBody RegisterDTO registerDTO) {
        ProfileDTO profileDTO = registerDTO.loginDetails;
        Profile profile = profileDAO.createProfile(profileDTO.username, profileDTO.password, Profile.Role.USER, registerDTO.faction);

        try {
            String token = jwtUtil.generateToken(profileDTO.username);
            LoginResponse loginResponse = new LoginResponse(profile.getUsername(), token);

            return ResponseEntity.ok(loginResponse);
        } catch (AuthenticationException authExc) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "No valid credentials");
        }
    }
}

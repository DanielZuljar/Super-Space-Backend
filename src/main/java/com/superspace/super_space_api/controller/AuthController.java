package com.superspace.super_space_api.controller;

import com.superspace.super_space_api.config.JWTUtil;
import com.superspace.super_space_api.dao.ProfileDAO;
import com.superspace.super_space_api.dao.SpaceShipDAO;
import com.superspace.super_space_api.dto.LoginResponse;
import com.superspace.super_space_api.dto.ProfileDTO;
import com.superspace.super_space_api.dto.RegisterDTO;
import com.superspace.super_space_api.dto.SpaceShipDTO;
import com.superspace.super_space_api.models.Profile;
import com.superspace.super_space_api.models.SpaceShip;
import jakarta.transaction.Transactional;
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
    private final SpaceShipDAO spaceShipDAO;

    public AuthController(ProfileDAO profileDAO, AuthenticationManager authManager, JWTUtil jwtUtil, SpaceShipDAO spaceShipDAO) {
        this.profileDAO = profileDAO;
        this.authManager = authManager;
        this.jwtUtil = jwtUtil;
        this.spaceShipDAO = spaceShipDAO;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody ProfileDTO profileDTO) {
        try {
            UsernamePasswordAuthenticationToken authenticationToken =
                    new UsernamePasswordAuthenticationToken(profileDTO.username, profileDTO.password);

            authManager.authenticate(authenticationToken);

            Profile account = profileDAO.findByUsername(profileDTO.username);
            String token = jwtUtil.generateToken(account.getUsername());

            boolean isAdmin = account.getRole() == Profile.Role.ADMIN;

            LoginResponse loginResponse = new LoginResponse(account.getUsername(), token, isAdmin);
            return ResponseEntity.ok(loginResponse);

        } catch (AuthenticationException authExc) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "No valid credentials");
        }
    }

    @PostMapping("/register")
    @Transactional
    public ResponseEntity<LoginResponse> register(@RequestBody RegisterDTO registerDTO) {
        ProfileDTO profileDTO = registerDTO.loginDetails;
        SpaceShipDTO spaceShipDTO = registerDTO.spaceShipDetails;
        Profile profile = profileDAO.createProfile(
                profileDTO.username,
                profileDTO.password,
                Profile.Role.USER,
                registerDTO.faction
        );
        SpaceShip spaceShip = spaceShipDAO.createSpaceShip(spaceShipDTO, profile);

        try {
            String token = jwtUtil.generateToken(profileDTO.username);


            LoginResponse loginResponse = new LoginResponse(profile.getUsername(), token, false);
            return ResponseEntity.ok(loginResponse);

        } catch (AuthenticationException authExc) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "No valid credentials");
        }
    }
}

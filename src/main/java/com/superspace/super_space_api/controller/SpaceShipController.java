package com.superspace.super_space_api.controller;

import com.superspace.super_space_api.config.JWTUtil;
import com.superspace.super_space_api.dao.ProfileDAO;
import com.superspace.super_space_api.dao.SpaceShipDAO;
import com.superspace.super_space_api.dto.SpaceShipDTO;
import com.superspace.super_space_api.models.Profile;
import com.superspace.super_space_api.models.SpaceShip;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/spaceship")
public class SpaceShipController {

    private final SpaceShipDAO spaceShipDAO;
    private final ProfileDAO profileDAO;
    private final JWTUtil jwtUtil;

    public SpaceShipController(SpaceShipDAO spaceShipDAO, ProfileDAO profileDAO, JWTUtil jwtUtil) {
        this.spaceShipDAO = spaceShipDAO;
        this.profileDAO = profileDAO;
        this.jwtUtil = jwtUtil;
    }

    @GetMapping
    public ResponseEntity<List<SpaceShip>> getAllSpaceShips() {
        return ResponseEntity.ok(spaceShipDAO.getAllSpaceShips());
    }

    @GetMapping("/profile")
    public ResponseEntity<List<SpaceShip>> getProfileSpaceShips(@RequestHeader HttpHeaders headers) {
        String token = jwtUtil.getTokenFromHeaders(headers);
        String username = jwtUtil.validateTokenAndRetrieveSubject(token);
        Profile profile = profileDAO.findByUsername(username);

        return ResponseEntity.ok(profile.getSpaceShips());
    }

    @PostMapping
    public ResponseEntity<SpaceShip> createSpaceShip(@RequestHeader HttpHeaders headers, @RequestBody SpaceShipDTO spaceShipDTO) {
        String token = jwtUtil.getTokenFromHeaders(headers);
        String username = jwtUtil.validateTokenAndRetrieveSubject(token);
        Profile profile = profileDAO.findByUsername(username);

        return ResponseEntity.ok(spaceShipDAO.createSpaceShip(spaceShipDTO, profile));
    }
}

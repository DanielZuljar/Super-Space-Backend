package com.superspace.super_space_api.controller;

import com.superspace.super_space_api.dao.SpaceShipDAO;
import com.superspace.super_space_api.models.SpaceShip;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/spaceship")
public class SpaceShipController {

    private final SpaceShipDAO spaceShipDAO;

    public SpaceShipController(SpaceShipDAO spaceShipDAO) {
        this.spaceShipDAO = spaceShipDAO;
    }

    @GetMapping
    public ResponseEntity<List<SpaceShip>> getAllSpaceShips() {
        return ResponseEntity.ok(spaceShipDAO.getAllSpaceShips());
    }

    @GetMapping ("/profile")
    public ResponseEntity<List<SpaceShip>> getProfileSpaceShips(@RequestHeader HttpHeaders headers) {

        // Get token from headers
        // get email from token
        // get profile by email
        // get profile's spaceships

        return null;
    }
}

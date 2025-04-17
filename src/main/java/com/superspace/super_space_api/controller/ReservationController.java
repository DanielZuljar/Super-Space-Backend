package com.superspace.super_space_api.controller;

import com.superspace.super_space_api.config.JWTUtil;
import com.superspace.super_space_api.dao.ProfileDAO;
import com.superspace.super_space_api.dao.ReservationDAO;
import com.superspace.super_space_api.dao.SpaceShipDAO;
import com.superspace.super_space_api.dto.ReservationDTO;
import com.superspace.super_space_api.models.Profile;
import com.superspace.super_space_api.models.Reservation;
import com.superspace.super_space_api.services.AccessChecker;
import com.superspace.super_space_api.services.ReservationService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/reservation")
public class ReservationController {

    private final ReservationDAO reservationDAO;
    private final ReservationService reservationService;
    private final ProfileDAO profileDAO;

    private final JWTUtil jwtUtil;
    private final SpaceShipDAO spaceShipDAO;
    private final AccessChecker accessChecker;

    public ReservationController(ReservationDAO reservationDAO, ReservationService reservationService, ProfileDAO profileDAO, JWTUtil jwtUtil, SpaceShipDAO spaceShipDAO, AccessChecker accessChecker) {
        this.reservationDAO = reservationDAO;
        this.reservationService = reservationService;
        this.profileDAO = profileDAO;
        this.jwtUtil = jwtUtil;
        this.spaceShipDAO = spaceShipDAO;
        this.accessChecker = accessChecker;
    }


    @GetMapping
    public ResponseEntity<List<Reservation>> getAllReservations() {
        return ResponseEntity.ok(reservationDAO.getAllReservations());
    }



    @DeleteMapping("/{id}")
    public ResponseEntity<String> getAllReservations(@PathVariable int id) {

        reservationDAO.removeReservation(id);

        return ResponseEntity.ok("Reservation ID: " + id + " is deleted.");
    }

    @PostMapping("/post")
    public ResponseEntity<String> setNewReservation(@RequestBody ReservationDTO reservationDTO, @RequestHeader HttpHeaders headers) {
        String token = jwtUtil.getTokenFromHeaders(headers);
        String username = jwtUtil.validateTokenAndRetrieveSubject(token);
        Profile profile = profileDAO.findByUsername(username);

        if (!accessChecker.checkOwnsSpaceship(profile, reservationDTO.spaceShipId) || spaceShipDAO.getSpaceShip(reservationDTO.spaceShipId) == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Invalid spaceship ID");
        }

        this.reservationService.createReservation(reservationDTO);

        return ResponseEntity.ok("reservation placed.");
    }

    @GetMapping("/getUpcomingReservations")
    public List<Reservation> getUpcomingReservations(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        String username = jwtUtil.validateTokenAndRetrieveSubject(token);
        Profile profile = profileDAO.findByUsername(username);

        if (profile.getRole() == Profile.Role.ADMIN) {
            return reservationDAO.getUpcomingAndActiveReservations(new Date());
        } else {
            return reservationDAO.getUpcomingAndActiveUserReservations(profile, new Date());
        }
    }

}

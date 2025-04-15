package com.superspace.super_space_api.controller;

import com.superspace.super_space_api.dao.ProfileDAO;
import com.superspace.super_space_api.dao.ReservationDAO;
import com.superspace.super_space_api.models.Profile;
import com.superspace.super_space_api.models.Reservation;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/profile")
public class ProfileController {

    private ProfileDAO profileDAO;

    private ReservationDAO reservationDAO;

    public ProfileController(ProfileDAO profileDAO, ReservationDAO reservationDAO) {
        this.profileDAO = profileDAO;
        this.reservationDAO = reservationDAO;
    }

    @GetMapping
    public ResponseEntity<Profile> authenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String currentUser = (String) authentication.getPrincipal();

        Profile profile = this.profileDAO.findByUsername(currentUser);
        profile.setPassword("-");

        return ResponseEntity.ok(profile);
    }


    @GetMapping("/reservations")
    public ResponseEntity<List<Reservation>> getUserReservations(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String currentUser = (String) authentication.getPrincipal();

        Profile profile = this.profileDAO.findByUsername(currentUser);

        return ResponseEntity.ok(reservationDAO.getUserReservations(profile));
    }

}

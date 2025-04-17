package com.superspace.super_space_api.controller;

import com.superspace.super_space_api.dao.ProfileDAO;
import com.superspace.super_space_api.dao.ReservationDAO;
import com.superspace.super_space_api.models.Profile;
import com.superspace.super_space_api.models.Reservation;
import com.superspace.super_space_api.models.SpaceShip;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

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

    // Als alle reservations worden gedelete of er is een bug met het verwijderen van reservations, zie deze functie.
    @DeleteMapping("/cancelReservation/{id}")
    public ResponseEntity<String> deleteUserReservation(@PathVariable int id) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String currentUser = (String) authentication.getPrincipal();

        Profile profile = this.profileDAO.findByUsername(currentUser);

        List<SpaceShip> spaceShipsList = profile.getSpaceShips();

        for (SpaceShip spaceShips : spaceShipsList) {
            if (spaceShips.getId() == id){
                reservationDAO.removeReservation(id);
            }
        }

        return ResponseEntity.ok("Reservation ID: " + id + " is deleted.");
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

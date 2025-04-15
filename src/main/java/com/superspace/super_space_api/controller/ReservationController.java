package com.superspace.super_space_api.controller;

import com.superspace.super_space_api.dao.ReservationDAO;
import com.superspace.super_space_api.dto.ReservationDTO;
import com.superspace.super_space_api.models.Reservation;
import com.superspace.super_space_api.services.ReservationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservation")
public class ReservationController {

    private final ReservationDAO reservationDAO;

    private final ReservationService reservationService;

    public ReservationController(ReservationDAO reservationDAO, ReservationService reservationService) {
        this.reservationDAO = reservationDAO;
        this.reservationService = reservationService;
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
    public ResponseEntity<String> setNewReservation(@RequestBody ReservationDTO reservationDTO){

        this.reservationService.createReservation(reservationDTO);

        return ResponseEntity.ok("reservation placed.");
    }
}

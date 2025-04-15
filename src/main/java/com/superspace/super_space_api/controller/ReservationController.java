package com.superspace.super_space_api.controller;

import com.superspace.super_space_api.dao.ReservationDAO;
import com.superspace.super_space_api.models.Reservation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservation")
public class ReservationController {

    private final ReservationDAO reservationDAO;

    public ReservationController(ReservationDAO reservationDAO) {
        this.reservationDAO = reservationDAO;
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
}

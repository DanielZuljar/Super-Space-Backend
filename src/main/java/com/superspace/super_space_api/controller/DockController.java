package com.superspace.super_space_api.controller;

import com.superspace.super_space_api.dao.DockDAO;
import com.superspace.super_space_api.dao.DockRepository;
import com.superspace.super_space_api.models.Dock;
import com.superspace.super_space_api.models.Reservation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/dock")
public class DockController {
    private final DockDAO dockDAO;
    private final DateTimeFormatter timeFormatter;
    private final DateTimeFormatter dateTimeFormatter;
    private final DockRepository dockRepository;

    public DockController(DockDAO dockDAO, DateTimeFormatter timeFormatter, DateTimeFormatter dateTimeFormatter, DockRepository dockRepository) {
        this.dockDAO = dockDAO;
        this.timeFormatter = timeFormatter;
        this.dateTimeFormatter = dateTimeFormatter;
        this.dockRepository = dockRepository;
    }

    @GetMapping("gettime/{id}")
    public String getEndTimeDock(@PathVariable int id) {
        Optional<Dock> dockOptional = dockRepository.findById(id);

        if (dockOptional.isPresent()) {
            Dock dock = dockOptional.get();
            List<Reservation> reservations = dock.getReservations();

            Date now = new Date(); // current timestamp

            for (Reservation res : reservations) {
                if (now.after(res.getStartTime()) && now.before(res.getEndTime())) {
                    return res.getEndTime().toString();
                }
            }

            return "Dock is currently free.";
        } else {
            return "Dock not found.";
        }
    }


    @GetMapping
    public ResponseEntity<List<Dock>> getAllDocks(){
        return ResponseEntity.ok(dockDAO.getAllDocks());
    }


    @GetMapping("/{time}")
    public ResponseEntity<List<Dock>> getAvailableDocks(@PathVariable String time) {
        Instant instant = Instant.from(timeFormatter.parse(time));
        return ResponseEntity.ok(dockDAO.getAvailableDocks(instant));
    }
}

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
    public ResponseEntity<String> getEndTimeDock(@PathVariable int id) {
        Dock dock = dockDAO.getDock(id);

        List<Reservation> reservations = dock.getReservations();

        Date now = new Date(); // current timestamp


        if (dockDAO.getAvailableDocks(Instant.now()).contains(dock)){
            return ResponseEntity.ok("Available");
        };

        for (Reservation res : reservations) {
            if (now.after(res.getStartTime()) && now.before(res.getEndTime())) {
                return ResponseEntity.ok(res.getEndTime().toString());
            }
        }


        return ResponseEntity.ok("Dangerous cargo");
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

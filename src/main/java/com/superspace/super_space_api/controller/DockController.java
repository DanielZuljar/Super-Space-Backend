package com.superspace.super_space_api.controller;

import com.superspace.super_space_api.dao.DockDAO;
import com.superspace.super_space_api.models.Dock;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/dock")
public class DockController {
    private final DockDAO dockDAO;
    private final DateTimeFormatter timeFormatter;
    private final DateTimeFormatter dateTimeFormatter;

    public DockController(DockDAO dockDAO, DateTimeFormatter timeFormatter, DateTimeFormatter dateTimeFormatter){
        this.dockDAO = dockDAO;
        this.timeFormatter = timeFormatter;
        this.dateTimeFormatter = dateTimeFormatter;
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

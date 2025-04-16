package com.superspace.super_space_api.controller;

import com.superspace.super_space_api.dao.MaintenanceDAO;
import com.superspace.super_space_api.dto.MaintenanceDTO;
import com.superspace.super_space_api.models.Maintenance;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/maintenance")
public class MaintenanceController {

    private final MaintenanceDAO maintenanceDAO;

    private final DateTimeFormatter timeFormatter;

    public MaintenanceController(MaintenanceDAO maintenanceDAO, DateTimeFormatter timeFormatter) {
        this.maintenanceDAO = maintenanceDAO;
        this.timeFormatter = timeFormatter;
    }

    @PostMapping
    public ResponseEntity<Maintenance> scheduleMaintenance (@RequestBody MaintenanceDTO maintenanceDTO) {
        return ResponseEntity.ok(maintenanceDAO.scheduleMaintenance(maintenanceDTO));
    }

    @GetMapping
    public ResponseEntity<List<Maintenance>> getAllMaintenance () {
        return ResponseEntity.ok(maintenanceDAO.getAllMaintenance());
    }

    @GetMapping("dock/{dockId}")
    public ResponseEntity<List<Maintenance>> getAllMaintenanceByDockId(@PathVariable int dockId) {
        return ResponseEntity.ok(maintenanceDAO.getAllMaintenanceByDockId(dockId));
    }

    @GetMapping("current/{time}")
    public ResponseEntity<List<Maintenance>> getAllOnGoingMaintenance(@PathVariable String time) {
        Instant instant = Instant.from(timeFormatter.parse(time));

        return ResponseEntity.ok(maintenanceDAO.getAllOnGoingMaintenance(instant));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMaintenance(@PathVariable int id) {

        maintenanceDAO.deleteMaintenance(id);

        return ResponseEntity.ok("Deleted maintenance with id " + id);
    }
}

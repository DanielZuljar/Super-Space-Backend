package com.superspace.super_space_api.controller;

import com.superspace.super_space_api.dao.MaintenanceDAO;
import com.superspace.super_space_api.dto.MaintenanceDTO;
import com.superspace.super_space_api.models.Maintenance;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/maintenance")
public class MaintenanceController {

    private final MaintenanceDAO maintenanceDAO;

    public MaintenanceController(MaintenanceDAO maintenanceDAO) {
        this.maintenanceDAO = maintenanceDAO;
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
}

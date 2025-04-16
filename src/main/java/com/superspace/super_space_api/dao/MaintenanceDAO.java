package com.superspace.super_space_api.dao;

import com.superspace.super_space_api.dto.MaintenanceDTO;
import com.superspace.super_space_api.models.Dock;
import com.superspace.super_space_api.models.Maintenance;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class MaintenanceDAO {

    private final MaintenanceRepository maintenanceRepository;
    private final DockDAO dockDAO;
    private final DateTimeFormatter timeFormatter;

    public MaintenanceDAO(MaintenanceRepository maintenanceRepository, DockDAO dockDAO, DateTimeFormatter timeFormatter) {
        this.maintenanceRepository = maintenanceRepository;
        this.dockDAO = dockDAO;
        this.timeFormatter = timeFormatter;
    }

    public Maintenance scheduleMaintenance(MaintenanceDTO maintenanceDTO) {
        Dock dock = dockDAO.getDock(maintenanceDTO.dockId);

        Date startTimeParsed = Date.from(Instant.from(timeFormatter.parse(maintenanceDTO.startTime)));
        Date endTimeParsed = Date.from(Instant.from(timeFormatter.parse(maintenanceDTO.endTime)));

        Maintenance maintenance = new Maintenance(startTimeParsed, endTimeParsed, dock);

        return maintenanceRepository.save(maintenance);
    }

    public List<Maintenance> getAllMaintenance() {
        return maintenanceRepository.findAll();
    }

    public List<Maintenance> getAllMaintenanceByDockId(int dockId) {
        Dock dock = dockDAO.getDock(dockId);
        return maintenanceRepository.findAllByDock(dock);
    }

    public List<Maintenance> getAllOnGoingMaintenance(Instant instant) {
        return maintenanceRepository.findAll()
                .stream()
                .filter(maintenance ->
                        maintenance.getEndTime().toInstant().isAfter(instant) &&
                        maintenance.getStartTime().toInstant().isBefore(instant))
                .collect(Collectors.toList());
    }

    public Maintenance findMaintenanceById(int id){
        Optional<Maintenance> maintenance = maintenanceRepository.findById(id);
        if(maintenance.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("Maintenance with ID %d not found", id));
        }
        return maintenance.get();
    }

    public void deleteMaintenance(int id) {
        Maintenance maintenance = findMaintenanceById(id);
        maintenanceRepository.delete(maintenance);
    }
}


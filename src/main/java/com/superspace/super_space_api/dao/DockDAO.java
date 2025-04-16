package com.superspace.super_space_api.dao;

import com.superspace.super_space_api.models.Dock;
import com.superspace.super_space_api.models.Reservation;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class DockDAO {
    private DockRepository dockRepository;
    private ReservationDAO reservationDAO;

    public DockDAO(DockRepository dockRepository) {
        this.dockRepository = dockRepository;
    }

    public List<Dock> getAllDocks() {
        return this.dockRepository.findAll();
    }

    public List<Dock> getAvailableDocks(Instant dateTime) {
        List<Dock> availableDocks = new ArrayList<>();
        List<Dock> allDocks = this.getAllDocks();

        for (Dock dock : allDocks) {
            boolean isAvailable = true;

            boolean isDockReserved = false;
            for (Reservation reservation : dock.getReservations()) {
                if (dateTime.isBefore(reservation.getStartTime().toInstant()) ||
                        dateTime.isAfter(reservation.getEndTime().toInstant())) {
                }
                else {
                    isDockReserved = true;
                    break;
                }
            }
            if (isDockReserved) {
                continue;
            }

            for (Dock adjacentDock : getAdjacentDocks(dock, allDocks)) {
                for (Reservation reservation : adjacentDock.getReservations()) {
                    if (!reservation.getStartTime().toInstant().isAfter(dateTime) &&
                            !reservation.getEndTime().toInstant().isBefore(dateTime)) {
                        if (reservation.getSpaceShip() != null &&
                                reservation.getSpaceShip().isDangerous_cargo()) {
                            isAvailable = false;
                            break;
                        }
                    }
                }
                if (!isAvailable) break;
            }

            if (isAvailable) {
                availableDocks.add(dock);
            }
        }
        return availableDocks;
    }

    private List<Dock> getAdjacentDocks(Dock dock, List<Dock> allDocks) {
        List<Dock> adjacentDocks = new ArrayList<>();
        int dockPosition = dock.getDockNummer();
        int dockLevel = dock.getLevel();
        int docksPerLevel = 12;

        for (Dock d : allDocks) {
            int currentPosition = d.getDockNummer();
            int currentLevel = d.getLevel();

            if (currentLevel == dockLevel) {
                int diff = Math.abs(currentPosition - dockPosition);
                if (diff == 1 || diff == docksPerLevel - 1) {
                    adjacentDocks.add(d);
                }
            }
        }
        return adjacentDocks;
    }

    public Dock getDock(int dockId) {
        Optional<Dock> dock = this.dockRepository.findById(dockId);
        if (dock.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Dock does not exist");
        }
        return dock.get();
    }
}
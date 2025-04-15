package com.superspace.super_space_api.dao;

import com.superspace.super_space_api.models.Dock;
import com.superspace.super_space_api.models.Reservation;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Component
public class DockDAO {
    private DockRepository dockRepository;

    public DockDAO(DockRepository dockRepository) {
        this.dockRepository = dockRepository;
    }

    public List<Dock> getAllDocks() {
        return this.dockRepository.findAll();
    }

    public List<Dock> getAvailableDocks(Date date) {
        List<Dock> availableDocks = new ArrayList<>();
        for (Dock dock : this.getAllDocks()) {
            for (Reservation reservation : dock.getReservations()) {
                if (!reservation.getStartTime().after(date) && !reservation.getEndTime().before(date)) {
                    availableDocks.add(dock);
                }
            }
        }
        return availableDocks;
    }
}

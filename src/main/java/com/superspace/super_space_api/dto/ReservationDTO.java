package com.superspace.super_space_api.dto;


import com.superspace.super_space_api.models.Dock;
import com.superspace.super_space_api.models.Profile;
import com.superspace.super_space_api.models.SpaceShip;

import java.util.Date;

public class ReservationDTO {
    private String startTime;
    private String endTime;
    private DockDTO dock;  // Use DTOs for nested objects
    private SpaceShipDTO spaceship;

    // Add default constructor
    public ReservationDTO() {
    }

    // Keep existing constructor if needed elsewhere
    public ReservationDTO(DockDTO dock, String startTime, String endTime, SpaceShipDTO spaceship) {
        this.dock = dock;
        this.startTime = startTime;
        this.endTime = endTime;
        this.spaceship = spaceship;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public DockDTO getDock() {
        return dock;
    }

    public void setDock(DockDTO dock) {
        this.dock = dock;
    }

    public SpaceShipDTO getSpaceship() {
        return spaceship;
    }

    public void setSpaceship(SpaceShipDTO spaceship) {
        this.spaceship = spaceship;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }
}

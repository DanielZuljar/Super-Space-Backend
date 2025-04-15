package com.superspace.super_space_api.dto;


import com.superspace.super_space_api.models.Dock;
import com.superspace.super_space_api.models.Profile;
import com.superspace.super_space_api.models.SpaceShip;

import java.util.Date;

public class ReservationDTO {

    public String startTime;
    public String endTime;
    public Dock dock;
    public SpaceShip spaceship;

    public ReservationDTO(Dock dock, String startTime, String endTime, SpaceShip spaceship) {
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

    public Dock getDock() {
        return dock;
    }

    public void setDock(Dock dock) {
        this.dock = dock;
    }

    public SpaceShip getSpaceship() {
        return spaceship;
    }

    public void setSpaceship(SpaceShip spaceship) {
        this.spaceship = spaceship;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }
}

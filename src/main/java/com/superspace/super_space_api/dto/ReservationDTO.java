package com.superspace.super_space_api.dto;


import com.superspace.super_space_api.models.Dock;
import com.superspace.super_space_api.models.Profile;
import com.superspace.super_space_api.models.SpaceShip;

import java.util.Date;

public class ReservationDTO {

    public Date startTime;
    public Date endTime;
    public Dock dock;
    public SpaceShip spaceship;

    public ReservationDTO(Dock dock, Date startTime, Date endTime, SpaceShip spaceship) {
        this.dock = dock;
        this.startTime = startTime;
        this.endTime = endTime;
        this.spaceship = spaceship;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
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

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }
}

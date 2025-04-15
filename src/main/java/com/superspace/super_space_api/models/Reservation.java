package com.superspace.super_space_api.models;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalTime;
import java.util.Date;

@Entity(name = "reservation")
//@Table
public class Reservation {

    @Id
    @GeneratedValue
    private int id;

    @Temporal(TemporalType.TIMESTAMP)
    private LocalTime startTime;

    @Temporal(TemporalType.TIMESTAMP)
    private LocalTime endTime;

    @ManyToOne
    private SpaceShip spaceShip;

    @ManyToOne
    private Dock dock;


    public Reservation() {
    }

    public Reservation(LocalTime startTime, LocalTime endTime, Dock dock, SpaceShip spaceShip) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.dock = dock;
        this.spaceShip = spaceShip;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public SpaceShip getSpaceShip() {
        return spaceShip;
    }

    public void setSpaceShip(SpaceShip spaceShip) {
        this.spaceShip = spaceShip;
    }

    public Dock getDock() {
        return dock;
    }

    public void setDock(Dock dock) {
        this.dock = dock;
    }
}


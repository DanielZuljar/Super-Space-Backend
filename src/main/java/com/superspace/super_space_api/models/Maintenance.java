package com.superspace.super_space_api.models;

import jakarta.persistence.*;

import java.time.LocalTime;
import java.util.Date;

@Entity
public class Maintenance {

        @Id
        @GeneratedValue
        private int id;

        @Temporal(TemporalType.TIMESTAMP)
        private LocalTime startTime;

        @Temporal(TemporalType.TIMESTAMP)
        private LocalTime endTime;

        @ManyToOne
        private Dock dock;

    public Maintenance() {
    }

    public Maintenance(LocalTime startTime, LocalTime endTime, Dock dock) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.dock = dock;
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

    public Dock getDock() {
        return dock;
    }

    public void setDock(Dock dock) {
        this.dock = dock;
    }
}




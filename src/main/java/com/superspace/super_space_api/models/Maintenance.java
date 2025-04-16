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
        private String startTime;

        @Temporal(TemporalType.TIMESTAMP)
        private String endTime;

        @ManyToOne
        private Dock dock;

    public Maintenance() {
    }

    public Maintenance(String startTime, String endTime, Dock dock) {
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

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public Dock getDock() {
        return dock;
    }

    public void setDock(Dock dock) {
        this.dock = dock;
    }
}




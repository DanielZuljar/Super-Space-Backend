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
        private Date startTime;

        @Temporal(TemporalType.TIMESTAMP)
        private Date endTime;

        @ManyToOne
        private Dock dock;

    public Maintenance() {
    }

    public Maintenance(int id, Date startTime, Date endTime, Dock dock) {
        this.id = id;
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

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public Dock getDock() {
        return dock;
    }

    public void setDock(Dock dock) {
        this.dock = dock;
    }
}




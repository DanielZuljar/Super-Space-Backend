package com.superspace.super_space_api.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.util.List;

@Entity(name = "dock")
//@Table
public class Dock {

        @Id
        @GeneratedValue
        private int id;

        private int dockNummer;
        private int level;
        private String size;

        @OneToMany(mappedBy = "dock")
        @JsonBackReference
        private List<Reservation> reservations;

        @OneToMany(mappedBy = "dock")
        @JsonBackReference
        private List<Maintenance> maintenance;


    public Dock() {
    }

    public Dock(int dockNummer, int level, String size, List<Reservation> reservations, List<Maintenance> maintenance) {
        this.dockNummer = dockNummer;
        this.level = level;
        this.size = size;
        this.reservations = reservations;
        this.maintenance = maintenance;
    }

    public Dock(int dockNummer, int level, String size) {
        this.dockNummer = dockNummer;
        this.level = level;
        this.size = size;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getDockNummer() {
        return dockNummer;
    }

    public void setDockNummer(int dockNummer) {
        this.dockNummer = dockNummer;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    public List<Maintenance> getMaintenance() {
        return maintenance;
    }

    public void setMaintenance(List<Maintenance> maintenance) {
        this.maintenance = maintenance;
    }
}



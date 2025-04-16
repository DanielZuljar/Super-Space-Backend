package com.superspace.super_space_api.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.util.List;

@Entity(name = "spaceShip")
//@Table
public class SpaceShip {

    @Id
    @GeneratedValue
    private int id;

    private String name;
    private String type;
    private String size;
    private String imageUrl;



    @ManyToOne
    @JsonBackReference
    private Profile profile;

    @OneToMany(mappedBy = "spaceShip", cascade = CascadeType.ALL)
    private List<Reservation> reservations;

    private boolean dangerous_cargo;


    public SpaceShip() {
    }

    public SpaceShip(String name, String type, String size, String imageUrl, Profile profile, boolean dangerous_cargo) {
        this.name = name;
        this.type = type;
        this.size = size;
        this.imageUrl = imageUrl;
        this.profile = profile;
        this.dangerous_cargo = dangerous_cargo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Profile getProfile() {
        return profile;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    public boolean isDangerous_cargo() {
        return dangerous_cargo;
    }

    public void setDangerous_cargo(boolean dangerous_cargo) {
        this.dangerous_cargo = dangerous_cargo;
    }
}



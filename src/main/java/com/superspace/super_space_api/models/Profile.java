package com.superspace.super_space_api.models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import javax.management.relation.Role;
import java.util.List;

@Entity(name = "Profile")
//@Table
public class Profile {

    @Id
    @GeneratedValue
    private int id;

    private String username;
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    private String faction;

    @OneToMany(mappedBy = "profile", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<SpaceShip> spaceShips;

    public enum Role {
        USER,
        ADMIN
    }

    public Profile() {
    }

    public Profile(List<SpaceShip> spaceShips, Role role, String password, String username, String faction) {
        this.spaceShips = spaceShips;
        this.role = role;
        this.password = password;
        this.username = username;
        this.faction = faction;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getFaction() {
        return faction;
    }

    public void setFaction(String faction) {
        this.faction = faction;
    }

    public List<SpaceShip> getSpaceShips() {
        return spaceShips;
    }

    public void setSpaceShips(List<SpaceShip> spaceShips) {
        this.spaceShips = spaceShips;
    }
}



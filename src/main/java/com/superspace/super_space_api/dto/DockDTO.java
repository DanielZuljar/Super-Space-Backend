package com.superspace.super_space_api.dto;

public class DockDTO {

    public int id;
    public String size;
    public int level;
    public int dockNumber;

    public DockDTO(String size, int level, int dockNumber) {
        this.size = size;
        this.level = level;
        this.dockNumber = dockNumber;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getDockNumber() {
        return dockNumber;
    }

    public void setDockNumber(int dockNumber) {
        this.dockNumber = dockNumber;
    }
}

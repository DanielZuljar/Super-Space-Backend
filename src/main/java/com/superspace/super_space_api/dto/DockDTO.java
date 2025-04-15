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
}

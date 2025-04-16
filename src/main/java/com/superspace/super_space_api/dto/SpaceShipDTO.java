package com.superspace.super_space_api.dto;

public class SpaceShipDTO {

    public int id;
    public String size;
    public String type;
    public String imageUrl;
    public String name;
    public boolean dangerousCargo;

    public SpaceShipDTO(String name, String size, String type, String imageUrl) {
        this.name = name;
        this.size = size;
        this.type = type;
        this.imageUrl = imageUrl;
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isDangerousCargo() {
        return dangerousCargo;
    }

    public void setDangerousCargo(boolean dangerousCargo) {
        this.dangerousCargo = dangerousCargo;
    }
}

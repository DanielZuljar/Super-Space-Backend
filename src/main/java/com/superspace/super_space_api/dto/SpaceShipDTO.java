package com.superspace.super_space_api.dto;

public class SpaceShipDTO {

    public String size;
    public String type;
    public String imageUrl;
    public boolean dangerousCargo;

    public SpaceShipDTO(String size, String type, String imageUrl) {
        this.size = size;
        this.type = type;
        this.imageUrl = imageUrl;
    }
}

package com.superspace.super_space_api.dto;

public class SpaceShipDTO {

    public int id;
    public int profileId;
    public String size;
    public String type;
    public String imageUrl;

    public SpaceShipDTO(int id, int profileId, String size, String type, String imageUrl) {
        this.id = id;
        this.profileId = profileId;
        this.size = size;
        this.type = type;
        this.imageUrl = imageUrl;
    }
}

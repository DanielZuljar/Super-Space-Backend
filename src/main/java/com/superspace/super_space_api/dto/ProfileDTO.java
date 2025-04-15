package com.superspace.super_space_api.dto;

public class ProfileDTO {

    public String username;
    public String token;

    public ProfileDTO(String username, String token) {
        this.username = username;
        this.token = token;
    }
}

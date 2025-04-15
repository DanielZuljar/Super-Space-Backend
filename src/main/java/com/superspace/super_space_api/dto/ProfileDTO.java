package com.superspace.super_space_api.dto;

public class ProfileDTO {
    public String username;
    public String password;

    public ProfileDTO() {
    }

    public ProfileDTO(String username, String password) {
        this.username = username;
        this.password = password;
    }
}

package com.superspace.super_space_api.dto;

public class LoginResponse {
    public String username;
    public String token;

    public LoginResponse(String username, String token) {
        this.username = username;
        this.token = token;
    }
}

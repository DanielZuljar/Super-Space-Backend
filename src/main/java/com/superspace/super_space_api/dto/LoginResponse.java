package com.superspace.super_space_api.dto;

public class LoginResponse {
    public String username;
    public String token;
    public boolean isAdmin;

    public LoginResponse(String username, String token, boolean isAdmin) {
        this.username = username;
        this.token = token;
        this.isAdmin = isAdmin;
    }



}

package com.cinecraze.free.models;

public class LoginRequest {
    private String action;
    private String email;
    private String password;

    public LoginRequest(String email, String password) {
        this.action = "login";
        this.email = email;
        this.password = password;
    }
}

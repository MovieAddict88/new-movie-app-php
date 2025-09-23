package com.cinecraze.free.models;

public class RegisterRequest {
    private String action;
    private String username;
    private String email;
    private String password;

    public RegisterRequest(String username, String email, String password) {
        this.action = "register";
        this.username = username;
        this.email = email;
        this.password = password;
    }
}

package com.cinecraze.free.models;

public class AuthRequest {
    private String action;
    private String username;
    private String email;
    private String password;

    // Constructor for login
    public AuthRequest(String action, String email, String password) {
        this.action = action;
        this.email = email;
        this.password = password;
    }

    // Constructor for registration
    public AuthRequest(String action, String username, String email, String password) {
        this.action = action;
        this.username = username;
        this.email = email;
        this.password = password;
    }
}

package com.cinecraze.free.models;

import com.google.gson.annotations.SerializedName;

public class AuthRequest {

    @SerializedName("action")
    private String action;

    @SerializedName("username")
    private String username;

    @SerializedName("email")
    private String email;

    @SerializedName("password")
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

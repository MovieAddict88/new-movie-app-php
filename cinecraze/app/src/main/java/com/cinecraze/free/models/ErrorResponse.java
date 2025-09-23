package com.cinecraze.free.models;

public class ErrorResponse {
    private String status;
    private String message;
    private String error_details;

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public String getErrorDetails() {
        return error_details;
    }
}

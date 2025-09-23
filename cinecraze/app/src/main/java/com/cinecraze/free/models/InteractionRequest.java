package com.cinecraze.free.models;

public class InteractionRequest {
    private String action;
    private int content_id;
    private String content_type;

    public InteractionRequest(String action, int content_id, String content_type) {
        this.action = action;
        this.content_id = content_id;
        this.content_type = content_type;
    }
}

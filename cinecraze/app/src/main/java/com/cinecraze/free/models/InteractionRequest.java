package com.cinecraze.free.models;

import com.google.gson.annotations.SerializedName;

public class InteractionRequest {

    @SerializedName("action")
    private String action;

    @SerializedName("content_id")
    private int contentId;

    @SerializedName("content_type")
    private String contentType;

    public InteractionRequest(String action, int contentId, String contentType) {
        this.action = action;
        this.contentId = contentId;
        this.contentType = contentType;
    }
}

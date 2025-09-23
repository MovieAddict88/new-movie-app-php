package com.cinecraze.free.models;

import com.google.gson.annotations.SerializedName;

public class InteractionResponse {

    @SerializedName("status")
    private String status;

    @SerializedName("message")
    private String message;

    @SerializedName("counts")
    private Counts counts;

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public Counts getCounts() {
        return counts;
    }

    public static class Counts {
        @SerializedName("likes")
        private int likes;

        @SerializedName("dislikes")
        private int dislikes;

        @SerializedName("views")
        private int views;

        public int getLikes() {
            return likes;
        }

        public int getDislikes() {
            return dislikes;
        }

        public int getViews() {
            return views;
        }
    }
}

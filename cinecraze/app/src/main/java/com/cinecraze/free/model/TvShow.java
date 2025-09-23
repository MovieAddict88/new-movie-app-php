package com.cinecraze.free.model;

import com.google.gson.annotations.SerializedName;

public class TvShow {

    @SerializedName("id")
    private int id;
    @SerializedName("name")
    private String name;
    @SerializedName("logo_path")
    private String logoPath;
    @SerializedName("stream_url")
    private String streamUrl;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLogoPath() {
        return logoPath;
    }

    public void setLogoPath(String logoPath) {
        this.logoPath = logoPath;
    }

    public String getStreamUrl() {
        return streamUrl;
    }

    public void setStreamUrl(String streamUrl) {
        this.streamUrl = streamUrl;
    }
}

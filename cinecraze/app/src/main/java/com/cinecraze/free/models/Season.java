package com.cinecraze.free.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class Season {

    @SerializedName("Season")
    private int seasonNumber;

    @SerializedName("SeasonPoster")
    private String seasonPoster;

    @SerializedName("Episodes")
    private List<Episode> episodes;

    // Getters
    public int getSeasonNumber() {
        return seasonNumber;
    }

    public String getSeasonPoster() {
        return seasonPoster;
    }

    public List<Episode> getEpisodes() {
        return episodes;
    }
}

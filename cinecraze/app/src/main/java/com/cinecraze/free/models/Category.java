package com.cinecraze.free.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class Category {

    @SerializedName("MainCategory")
    private String mainCategory;

    @SerializedName("Entries")
    private List<ContentEntry> entries;

    // Getters
    public String getMainCategory() {
        return mainCategory;
    }

    public List<ContentEntry> getEntries() {
        return entries;
    }
}

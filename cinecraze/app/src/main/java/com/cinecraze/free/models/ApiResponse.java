package com.cinecraze.free.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class ApiResponse {

    @SerializedName("pagination")
    private Pagination pagination;

    @SerializedName("categories")
    private List<Category> categories;

    // Getters
    public Pagination getPagination() {
        return pagination;
    }

    public List<Category> getCategories() {
        return categories;
    }
}

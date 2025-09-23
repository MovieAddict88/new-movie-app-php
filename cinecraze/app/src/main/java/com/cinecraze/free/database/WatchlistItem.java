package com.cinecraze.free.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "watchlist")
public class WatchlistItem {

    @PrimaryKey
    private int id;

    private String title;
    private String poster;
    private int year;
    private String type; // "movie" or "series"

    // Constructor
    public WatchlistItem(int id, String title, String poster, int year, String type) {
        this.id = id;
        this.title = title;
        this.poster = poster;
        this.year = year;
        this.type = type;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getPoster() {
        return poster;
    }

    public int getYear() {
        return year;
    }

    public String getType() {
        return type;
    }
}

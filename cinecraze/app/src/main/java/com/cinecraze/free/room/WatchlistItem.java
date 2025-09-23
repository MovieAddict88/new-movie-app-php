package com.cinecraze.free.room;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "watchlist")
public class WatchlistItem {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private int contentId;
    private String contentType;

    public WatchlistItem(int contentId, String contentType) {
        this.contentId = contentId;
        this.contentType = contentType;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getContentId() {
        return contentId;
    }

    public String getContentType() {
        return contentType;
    }
}

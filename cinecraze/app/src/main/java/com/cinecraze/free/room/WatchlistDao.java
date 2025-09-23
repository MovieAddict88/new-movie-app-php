package com.cinecraze.free.room;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface WatchlistDao {
    @Insert
    void addToWatchlist(WatchlistItem item);

    @Query("DELETE FROM watchlist WHERE contentId = :contentId AND contentType = :contentType")
    void removeFromWatchlist(int contentId, String contentType);

    @Query("SELECT * FROM watchlist")
    List<WatchlistItem> getWatchlist();
}

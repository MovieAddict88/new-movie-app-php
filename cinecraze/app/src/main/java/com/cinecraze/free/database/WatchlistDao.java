package com.cinecraze.free.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface WatchlistDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(WatchlistItem watchlistItem);

    @Delete
    void delete(WatchlistItem watchlistItem);

    @Query("SELECT * FROM watchlist WHERE id = :id")
    WatchlistItem getWatchlistItemById(int id);

    @Query("SELECT * FROM watchlist ORDER BY title ASC")
    LiveData<List<WatchlistItem>> getAllWatchlistItems();
}

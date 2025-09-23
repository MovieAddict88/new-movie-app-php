package com.cinecraze.free.db;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import com.cinecraze.free.models.WatchlistItem;
import java.util.List;

@Dao
public interface WatchlistDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(WatchlistItem item);

    @Delete
    void delete(WatchlistItem item);

    @Query("SELECT * FROM watchlist")
    LiveData<List<WatchlistItem>> getAllWatchlistItems();

    @Query("SELECT * FROM watchlist WHERE id = :id")
    WatchlistItem getItemById(int id);

    @Query("DELETE FROM watchlist WHERE id = :id")
    void deleteById(int id);
}

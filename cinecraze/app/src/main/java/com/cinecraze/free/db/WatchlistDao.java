package com.cinecraze.free.db;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import com.cinecraze.free.models.Entry;
import java.util.List;

@Dao
public interface WatchlistDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Entry entry);

    @Delete
    void delete(Entry entry);

    @Query("SELECT * FROM watchlist ORDER BY title ASC")
    LiveData<List<Entry>> getAllWatchlistItems();

    @Query("SELECT * FROM watchlist WHERE id = :id LIMIT 1")
    LiveData<Entry> getItemById(int id);
}

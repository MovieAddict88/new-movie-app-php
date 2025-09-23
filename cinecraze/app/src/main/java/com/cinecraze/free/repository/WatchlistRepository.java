package com.cinecraze.free.repository;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.cinecraze.free.db.AppDatabase;
import com.cinecraze.free.db.WatchlistDao;
import com.cinecraze.free.models.WatchlistItem;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class WatchlistRepository {

    private WatchlistDao watchlistDao;
    private LiveData<List<WatchlistItem>> allWatchlistItems;
    private ExecutorService executorService;

    public WatchlistRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        watchlistDao = db.watchlistDao();
        allWatchlistItems = watchlistDao.getAllWatchlistItems();
        executorService = Executors.newSingleThreadExecutor();
    }

    public LiveData<List<WatchlistItem>> getAllWatchlistItems() {
        return allWatchlistItems;
    }

    public void insert(WatchlistItem item) {
        executorService.execute(() -> watchlistDao.insert(item));
    }

    public void delete(WatchlistItem item) {
        executorService.execute(() -> watchlistDao.delete(item));
    }

    public void deleteById(int id) {
        executorService.execute(() -> watchlistDao.deleteById(id));
    }

    public WatchlistItem getItemById(int id) {
        // This is a blocking call, should be used with caution
        // For this use case, it's okay as it's a simple check
        return watchlistDao.getItemById(id);
    }
}

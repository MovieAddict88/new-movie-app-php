package com.cinecraze.free;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cinecraze.free.adapters.ItemRecyclerAdapter;
import com.cinecraze.free.models.Entry;
import android.text.TextUtils;

import com.cinecraze.free.adapters.ItemRecyclerAdapter;
import com.cinecraze.free.models.Entry;
import com.cinecraze.free.room.UserDatabase;
import com.cinecraze.free.models.ContentResponse;
import com.cinecraze.free.network.ApiClient;
import com.cinecraze.free.network.ApiService;
import com.cinecraze.free.room.WatchlistItem;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class WatchlistActivity extends AppCompatActivity {

    private RecyclerView watchlistRecycler;
    private ItemRecyclerAdapter itemRecyclerAdapter;
    private List<Entry> entryList = new ArrayList<>();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_watchlist);

        setTitle("My Watchlist");

        watchlistRecycler = findViewById(R.id.watchlist_recycler_view);
        watchlistRecycler.setLayoutManager(new GridLayoutManager(this, 3));
        itemRecyclerAdapter = new ItemRecyclerAdapter(this, entryList);
        watchlistRecycler.setAdapter(itemRecyclerAdapter);

        loadWatchlist();
    }

    private void loadWatchlist() {
        UserDatabase database = UserDatabase.getDatabase(getApplicationContext());
        App.databaseWriteExecutor.execute(() -> {
            List<WatchlistItem> watchlistItems = database.watchlistDao().getWatchlist();
            if (watchlistItems.isEmpty()) {
                return;
            }
            List<Integer> movieIds = new ArrayList<>();
            List<Integer> seriesIds = new ArrayList<>();
            List<Integer> liveTvIds = new ArrayList<>();
            for (WatchlistItem item : watchlistItems) {
                if ("movie".equals(item.getContentType())) {
                    movieIds.add(item.getContentId());
                } else if ("series".equals(item.getContentType())) {
                    seriesIds.add(item.getContentId());
                } else if ("live".equals(item.getContentType())) {
                    liveTvIds.add(item.getContentId());
                }
            }
            if (!movieIds.isEmpty()) {
                fetchWatchlistItems(movieIds, "movie");
            }
            if (!seriesIds.isEmpty()) {
                fetchWatchlistItems(seriesIds, "series");
            }
            if (!liveTvIds.isEmpty()) {
                fetchWatchlistItems(liveTvIds, "live");
            }
        });
    }

    private void fetchWatchlistItems(List<Integer> ids, String type) {
        String idString = TextUtils.join(",", ids);
        ApiService apiService = ApiClient.getClient().create(ApiService.class);
        Call<ContentResponse> call = apiService.getWatchlistItems(idString, type);
        call.enqueue(new Callback<ContentResponse>() {
            @Override
            public void onResponse(Call<ContentResponse> call, Response<ContentResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    for (com.cinecraze.free.models.Category category : response.body().getCategories()) {
                        entryList.addAll(category.getEntries());
                    }
                    runOnUiThread(() -> itemRecyclerAdapter.notifyDataSetChanged());
                }
            }

            @Override
            public void onFailure(Call<ContentResponse> call, Throwable t) {
                // Handle failure
            }
        });
    }
}

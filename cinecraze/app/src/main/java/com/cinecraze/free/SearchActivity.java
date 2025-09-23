package com.cinecraze.free;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cinecraze.free.adapters.ItemRecyclerAdapter;
import com.cinecraze.free.models.Entry;
import com.cinecraze.free.models.ContentResponse;
import com.cinecraze.free.network.ApiClient;
import com.cinecraze.free.network.ApiService;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SearchActivity extends AppCompatActivity {

    public static final String SEARCH_QUERY = "search_query";

    private RecyclerView searchRecycler;
    private ItemRecyclerAdapter itemRecyclerAdapter;
    private List<Entry> entryList = new ArrayList<>();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        String query = getIntent().getStringExtra(SEARCH_QUERY);
        if (query == null) {
            finish();
            return;
        }

        setTitle("Search results for: " + query);

        searchRecycler = findViewById(R.id.search_recycler_view);
        searchRecycler.setLayoutManager(new GridLayoutManager(this, 3));
        itemRecyclerAdapter = new ItemRecyclerAdapter(this, entryList);
        searchRecycler.setAdapter(itemRecyclerAdapter);

        searchContent(query);
    }

    private void searchContent(String query) {
        ApiService apiService = ApiClient.getClient().create(ApiService.class);
        Call<ContentResponse> call = apiService.searchContent(query, 1, 50); // Fetch first page, 50 items
        call.enqueue(new Callback<ContentResponse>() {
            @Override
            public void onResponse(Call<ContentResponse> call, Response<ContentResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    for (com.cinecraze.free.models.Category category : response.body().getCategories()) {
                        entryList.addAll(category.getEntries());
                    }
                    itemRecyclerAdapter.notifyDataSetChanged();
                }
            }

            @Override
            public void onFailure(Call<ContentResponse> call, Throwable t) {
                // Handle failure
            }
        });
    }
}

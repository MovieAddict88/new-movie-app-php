package com.cinecraze.free.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cinecraze.free.R;
import com.cinecraze.free.adapters.ItemRecyclerAdapter;
import com.cinecraze.free.models.ContentResponse;
import com.cinecraze.free.models.Entry;
import com.cinecraze.free.network.ApiClient;
import android.widget.Toast;

import com.cinecraze.free.R;
import com.cinecraze.free.adapters.ItemRecyclerAdapter;
import com.cinecraze.free.models.ContentResponse;
import com.cinecraze.free.models.Entry;
import com.cinecraze.free.network.ApiClient;
import com.cinecraze.free.network.ApiService;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MoviesFragment extends Fragment {

    private RecyclerView moviesRecycler;
    private ItemRecyclerAdapter itemRecyclerAdapter;
    private List<Entry> entryList = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_movies, container, false);

        moviesRecycler = view.findViewById(R.id.movies_recycler_view);
        moviesRecycler.setLayoutManager(new GridLayoutManager(getContext(), 3));
        itemRecyclerAdapter = new ItemRecyclerAdapter(getContext(), entryList);
        moviesRecycler.setAdapter(itemRecyclerAdapter);

        fetchMovies();

        return view;
    }

    private void fetchMovies() {
        ApiService apiService = ApiClient.getClient().create(ApiService.class);
        Call<ContentResponse> call = apiService.getContent(1, 50, "movie"); // Fetch first page, 50 items, type movie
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
                Toast.makeText(getContext(), "Network error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}

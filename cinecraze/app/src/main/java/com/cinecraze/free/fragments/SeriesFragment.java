package com.cinecraze.free.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cinecraze.free.R;
import com.cinecraze.free.adapter.ContentAdapter;
import com.cinecraze.free.models.Category;
import com.cinecraze.free.models.ContentResponse;
import com.cinecraze.free.models.Entry;
import com.cinecraze.free.network.ApiService;
import com.cinecraze.free.network.RetrofitClient;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SeriesFragment extends Fragment {

    private RecyclerView recyclerView;
    private ContentAdapter contentAdapter;
    private List<Entry> seriesList = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_series, container, false);

        recyclerView = view.findViewById(R.id.recycler_view_series);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
        contentAdapter = new ContentAdapter(getContext(), seriesList);
        recyclerView.setAdapter(contentAdapter);

        fetchSeries();

        return view;
    }

    private void fetchSeries() {
        ApiService apiService = RetrofitClient.getApiService();
        Call<ContentResponse> call = apiService.getContent(1, 50, "newest", "series");

        call.enqueue(new Callback<ContentResponse>() {
            @Override
            public void onResponse(Call<ContentResponse> call, Response<ContentResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    ContentResponse contentResponse = response.body();
                    for (Category category : contentResponse.getCategories()) {
                        if ("TV Series".equalsIgnoreCase(category.getMainCategory())) {
                            seriesList.clear();
                            seriesList.addAll(category.getEntries());
                            contentAdapter.notifyDataSetChanged();
                            break;
                        }
                    }
                } else {
                    Toast.makeText(getContext(), "Failed to load series", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ContentResponse> call, Throwable t) {
                Toast.makeText(getContext(), "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}

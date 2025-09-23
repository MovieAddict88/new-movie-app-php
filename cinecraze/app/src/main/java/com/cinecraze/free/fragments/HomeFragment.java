package com.cinecraze.free.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cinecraze.free.R;
import com.cinecraze.free.adapters.MainRecyclerAdapter;
import com.cinecraze.free.models.Category;
import com.cinecraze.free.models.ContentResponse;
import com.cinecraze.free.network.ApiClient;
import android.widget.Toast;

import com.cinecraze.free.R;
import com.cinecraze.free.adapters.MainRecyclerAdapter;
import com.cinecraze.free.models.Category;
import com.cinecraze.free.models.ContentResponse;
import com.cinecraze.free.network.ApiClient;
import com.cinecraze.free.network.ApiService;
import com.google.android.gms.ads.interstitial.InterstitialAd;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomeFragment extends Fragment {

    private RecyclerView mainRecycler;
    private MainRecyclerAdapter mainRecyclerAdapter;
    private List<Category> categoryList = new ArrayList<>();
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        mainRecycler = view.findViewById(R.id.main_recycler_view);
        mainRecycler.setLayoutManager(new LinearLayoutManager(getContext()));
        mainRecyclerAdapter = new MainRecyclerAdapter(getContext(), categoryList);
        mainRecycler.setAdapter(mainRecyclerAdapter);

        fetchContent();

        return view;
    }

    private void fetchContent() {
        ApiService apiService = ApiClient.getClient().create(ApiService.class);
        Call<ContentResponse> call = apiService.getContent(1, 20, "all"); // Fetch first page, 20 items
        call.enqueue(new Callback<ContentResponse>() {
            @Override
            public void onResponse(Call<ContentResponse> call, Response<ContentResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    categoryList.addAll(response.body().getCategories());
                    mainRecyclerAdapter.notifyDataSetChanged();
                }
            }

            @Override
            public void onFailure(Call<ContentResponse> call, Throwable t) {
                Toast.makeText(getContext(), "Network error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}

package com.cinecraze.free.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cinecraze.free.DetailActivity;
import com.cinecraze.free.R;
import com.cinecraze.free.adapters.ContentAdapter;
import com.cinecraze.free.adapters.HeroAdapter;
import com.cinecraze.free.models.CineData;
import com.cinecraze.free.models.Entry;
import com.cinecraze.free.network.ApiService;
import com.cinecraze.free.network.RetrofitClient;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomeFragment extends Fragment implements ContentAdapter.OnItemClickListener, HeroAdapter.OnItemClickListener {

    private static final String TAG = "HomeFragment";

    private RecyclerView heroRecyclerView;
    private RecyclerView contentRecyclerView;
    private HeroAdapter heroAdapter;
    private ContentAdapter contentAdapter;

    private List<Entry> heroList = new ArrayList<>();
    private List<Entry> contentList = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // Setup Hero RecyclerView
        heroRecyclerView = view.findViewById(R.id.recycler_view_hero);
        heroRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        heroAdapter = new HeroAdapter(getContext(), heroList);
        heroAdapter.setOnItemClickListener(this);
        heroRecyclerView.setAdapter(heroAdapter);

        // Setup Content RecyclerView
        contentRecyclerView = view.findViewById(R.id.recycler_view_home_content);
        contentRecyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        contentAdapter = new ContentAdapter(getContext(), contentList);
        contentAdapter.setOnItemClickListener(this);
        contentRecyclerView.setAdapter(contentAdapter);

        fetchHeroContent();
        fetchAllContent();

        return view;
    }

    private void fetchHeroContent() {
        ApiService apiService = RetrofitClient.getClient().create(ApiService.class);
        Call<CineData> call = apiService.getContent(1, 5, "popular", "movie");

        call.enqueue(new Callback<CineData>() {
            @Override
            public void onResponse(Call<CineData> call, Response<CineData> response) {
                if (response.isSuccessful() && response.body() != null) {
                    CineData cineData = response.body();
                    if (cineData.getCategories() != null && !cineData.getCategories().isEmpty()) {
                        heroAdapter.updateData(cineData.getCategories().get(0).getEntries());
                    }
                } else {
                    Log.e(TAG, "Hero API call failed. Code: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<CineData> call, Throwable t) {
                Log.e(TAG, "Hero API call failed: " + t.getMessage());
            }
        });
    }

    private void fetchAllContent() {
        ApiService apiService = RetrofitClient.getClient().create(ApiService.class);
        Call<CineData> call = apiService.getContent(1, 50, "newest", "all");

        call.enqueue(new Callback<CineData>() {
            @Override
            public void onResponse(Call<CineData> call, Response<CineData> response) {
                if (response.isSuccessful() && response.body() != null) {
                    CineData cineData = response.body();
                    List<Entry> allEntries = new ArrayList<>();
                    if (cineData.getCategories() != null) {
                        for (com.cinecraze.free.models.Category category : cineData.getCategories()) {
                            allEntries.addAll(category.getEntries());
                        }
                    }
                    contentAdapter.updateData(allEntries);
                } else {
                    Log.e(TAG, "All content API call failed. Code: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<CineData> call, Throwable t) {
                Log.e(TAG, "All content API call failed: " + t.getMessage());
            }
        });
    }

    @Override
    public void onItemClick(Entry entry) {
        Intent intent = new Intent(getActivity(), DetailActivity.class);
        intent.putExtra(DetailActivity.EXTRA_CONTENT, entry);
        startActivity(intent);
    }
}

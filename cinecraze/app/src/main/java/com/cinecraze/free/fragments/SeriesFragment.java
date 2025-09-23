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
import androidx.recyclerview.widget.RecyclerView;
import com.cinecraze.free.DetailActivity;
import com.cinecraze.free.R;
import com.cinecraze.free.adapters.ContentAdapter;
import com.cinecraze.free.models.CineData;
import com.cinecraze.free.models.Entry;
import com.cinecraze.free.network.ApiService;
import com.cinecraze.free.network.RetrofitClient;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SeriesFragment extends Fragment implements ContentAdapter.OnItemClickListener {

    private static final String TAG = "SeriesFragment";
    private RecyclerView recyclerView;
    private ContentAdapter adapter;
    private List<Entry> seriesList = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_series, container, false);

        recyclerView = view.findViewById(R.id.recycler_view_series);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        adapter = new ContentAdapter(getContext(), seriesList);
        adapter.setOnItemClickListener(this);
        recyclerView.setAdapter(adapter);

        fetchSeries();

        return view;
    }

    private void fetchSeries() {
        ApiService apiService = RetrofitClient.getClient().create(ApiService.class);
        Call<CineData> call = apiService.getContent(1, 50, "newest", "series");

        call.enqueue(new Callback<CineData>() {
            @Override
            public void onResponse(Call<CineData> call, Response<CineData> response) {
                if (response.isSuccessful() && response.body() != null) {
                    CineData cineData = response.body();
                    if (cineData.getCategories() != null && !cineData.getCategories().isEmpty()) {
                        List<Entry> entries = cineData.getCategories().get(0).getEntries();
                        adapter.updateData(entries);
                    }
                } else {
                    Log.e(TAG, "Response was not successful. Code: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<CineData> call, Throwable t) {
                Log.e(TAG, "API call failed: " + t.getMessage());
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

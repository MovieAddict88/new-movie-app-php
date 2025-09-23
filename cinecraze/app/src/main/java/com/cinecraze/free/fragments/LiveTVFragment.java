package com.cinecraze.free.fragments;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.cinecraze.free.R;
import com.cinecraze.free.adapters.LiveTvAdapter;
import com.cinecraze.free.models.ApiResponse;
import com.cinecraze.free.models.LiveTv;
import com.cinecraze.free.network.ApiService;
import com.cinecraze.free.network.RetrofitClient;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LiveTVFragment extends Fragment {

    private RecyclerView recyclerView;
    private LiveTvAdapter liveTvAdapter;
    private List<LiveTv> liveTvList;
    private ProgressBar progressBar;
    private TextView textViewError;

    public LiveTVFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_live_tv, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = view.findViewById(R.id.recycler_view_livetv);
        progressBar = view.findViewById(R.id.progress_bar_livetv);
        textViewError = view.findViewById(R.id.text_view_error_livetv);

        liveTvList = new ArrayList<>();
        liveTvAdapter = new LiveTvAdapter(getContext(), liveTvList);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(liveTvAdapter);

        fetchLiveTvChannels();
    }

    private void fetchLiveTvChannels() {
        progressBar.setVisibility(View.VISIBLE);
        textViewError.setVisibility(View.GONE);

        ApiService apiService = RetrofitClient.getClient().create(ApiService.class);
        Call<ApiResponse<LiveTv>> call = apiService.getLiveTvChannels(1); // Fetch first page

        call.enqueue(new Callback<ApiResponse<LiveTv>>() {
            @Override
            public void onResponse(Call<ApiResponse<LiveTv>> call, Response<ApiResponse<LiveTv>> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    liveTvList.addAll(response.body().getResults());
                    liveTvAdapter.notifyDataSetChanged();
                } else {
                    textViewError.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<LiveTv>> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                textViewError.setVisibility(View.VISIBLE);
            }
        });
    }
}

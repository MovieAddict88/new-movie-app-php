package com.cinecraze.free.fragments;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.cinecraze.free.R;
import com.cinecraze.free.adapters.MovieAdapter;
import com.cinecraze.free.models.ApiResponse;
import com.cinecraze.free.models.Movie;
import androidx.lifecycle.ViewModelProvider;
import com.cinecraze.free.network.ApiService;
import com.cinecraze.free.network.RetrofitClient;
import com.cinecraze.free.viewmodel.WatchlistViewModel;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MoviesFragment extends Fragment {

    private RecyclerView recyclerView;
    private MovieAdapter movieAdapter;
    private List<Movie> movieList;
    private ProgressBar progressBar;
    private TextView textViewError;
    private WatchlistViewModel watchlistViewModel;
    private Set<Integer> favoriteIds = new HashSet<>();

    public MoviesFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_movies, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        watchlistViewModel = new ViewModelProvider(this).get(WatchlistViewModel.class);

        recyclerView = view.findViewById(R.id.recycler_view_movies);
        progressBar = view.findViewById(R.id.progress_bar_movies);
        textViewError = view.findViewById(R.id.text_view_error_movies);

        movieList = new ArrayList<>();
        movieAdapter = new MovieAdapter(getContext(), movieList, favoriteIds, watchlistViewModel);

        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
        recyclerView.setAdapter(movieAdapter);

        observeWatchlist();
        fetchPopularMovies();
    }

    private void observeWatchlist() {
        watchlistViewModel.getAllWatchlistItems().observe(getViewLifecycleOwner(), watchlistItems -> {
            favoriteIds.clear();
            for (com.cinecraze.free.models.WatchlistItem item : watchlistItems) {
                if ("movie".equals(item.getMediaType())) {
                    favoriteIds.add(item.getId());
                }
            }
            movieAdapter.notifyDataSetChanged();
        });
    }

    private void fetchPopularMovies() {
        progressBar.setVisibility(View.VISIBLE);
        textViewError.setVisibility(View.GONE);

        ApiService apiService = RetrofitClient.getClient().create(ApiService.class);
        Call<ApiResponse<Movie>> call = apiService.getPopularMovies(1); // Fetch first page

        call.enqueue(new Callback<ApiResponse<Movie>>() {
            @Override
            public void onResponse(Call<ApiResponse<Movie>> call, Response<ApiResponse<Movie>> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    movieList.addAll(response.body().getResults());
                    movieAdapter.notifyDataSetChanged();
                } else {
                    textViewError.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<Movie>> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                textViewError.setVisibility(View.VISIBLE);
            }
        });
    }
}

package com.cinecraze.free.view.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cinecraze.free.R;
import com.cinecraze.free.model.Movie;
import com.cinecraze.free.util.ConnectionManager;
import com.cinecraze.free.view.adapter.MovieAdapter;
import com.cinecraze.free.viewmodel.MovieViewModel;

import java.util.ArrayList;
import java.util.List;

public class MoviesFragment extends Fragment {

    private MovieViewModel movieViewModel;
    private RecyclerView recyclerView;
    private MovieAdapter movieAdapter;
    private List<Movie> movieList = new ArrayList<>();
    private ProgressBar progressBar;
    private TextView emptyView;
    private int page = 1;
    private boolean isLoading = false;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_movies, container, false);
        recyclerView = view.findViewById(R.id.recycler_view_movies);
        progressBar = view.findViewById(R.id.progress_bar_movies);
        emptyView = view.findViewById(R.id.empty_view);

        setupRecyclerView();

        movieViewModel = new ViewModelProvider(this).get(MovieViewModel.class);

        loadMovies();

        return view;
    }

    private void setupRecyclerView() {
        movieAdapter = new MovieAdapter(getContext(), movieList);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        recyclerView.setAdapter(movieAdapter);

        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                GridLayoutManager layoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                if (layoutManager != null && layoutManager.findLastCompletelyVisibleItemPosition() == movieList.size() - 1) {
                    if (!isLoading) {
                        page++;
                        loadMovies();
                    }
                }
            }
        });
    }

    private void loadMovies() {
        if (ConnectionManager.isNetworkAvailable(getContext())) {
            isLoading = true;
            progressBar.setVisibility(View.VISIBLE);
            emptyView.setVisibility(View.GONE);
            movieViewModel.getMovies(page).observe(getViewLifecycleOwner(), movieApiResponse -> {
                if (movieApiResponse != null) {
                    movieList.addAll(movieApiResponse.getResults());
                    movieAdapter.notifyDataSetChanged();
                }
                progressBar.setVisibility(View.GONE);
                isLoading = false;
            });
        } else {
            progressBar.setVisibility(View.GONE);
            emptyView.setVisibility(View.VISIBLE);
            emptyView.setText(R.string.no_internet_connection);
        }
    }
}

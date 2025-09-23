package com.cinecraze.free.view.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cinecraze.free.R;
import com.cinecraze.free.model.Movie;
import com.cinecraze.free.view.adapter.MovieAdapter;
import com.cinecraze.free.viewmodel.MovieViewModel;

import java.util.ArrayList;
import java.util.List;

public class SearchActivity extends AppCompatActivity {

    private MovieViewModel movieViewModel;
    private RecyclerView recyclerView;
    private MovieAdapter movieAdapter;
    private List<Movie> movieList = new ArrayList<>();
    private ProgressBar progressBar;
    private String query;
    private int page = 1;
    private boolean isLoading = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        query = getIntent().getStringExtra("query");

        recyclerView = findViewById(R.id.recycler_view_search);
        progressBar = findViewById(R.id.progress_bar_search);

        setupRecyclerView();

        movieViewModel = new ViewModelProvider(this).get(MovieViewModel.class);

        loadMovies();
    }

    private void setupRecyclerView() {
        movieAdapter = new MovieAdapter(this, movieList);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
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
        isLoading = true;
        progressBar.setVisibility(View.VISIBLE);
        movieViewModel.searchMovies(query, page).observe(this, movieApiResponse -> {
            if (movieApiResponse != null) {
                movieList.addAll(movieApiResponse.getResults());
                movieAdapter.notifyDataSetChanged();
            }
            progressBar.setVisibility(View.GONE);
            isLoading = false;
        });
    }
}

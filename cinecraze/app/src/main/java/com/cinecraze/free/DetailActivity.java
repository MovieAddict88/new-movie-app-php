package com.cinecraze.free;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.cinecraze.free.adapters.EpisodeAdapter;
import com.cinecraze.free.adapters.SeasonAdapter;
import com.cinecraze.free.db.AppDatabase;
import com.cinecraze.free.db.WatchlistDao;
import com.cinecraze.free.models.Entry;
import com.cinecraze.free.models.Episode;
import com.cinecraze.free.models.InteractionRequest;
import com.cinecraze.free.models.InteractionResponse;
import com.cinecraze.free.network.ApiService;
import com.cinecraze.free.network.RetrofitClient;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DetailActivity extends AppCompatActivity implements EpisodeAdapter.OnItemClickListener {

    public static final String EXTRA_CONTENT = "extra_content";
    private static final String TAG = "DetailActivity";
    private Entry currentEntry;
    private WatchlistDao watchlistDao;
    private ExecutorService executorService;
    private Button watchlistButton;
    private Button likeButton;
    private Button dislikeButton;
    private boolean isInWatchlist = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        watchlistDao = AppDatabase.getDatabase(getApplicationContext()).watchlistDao();
        executorService = Executors.newSingleThreadExecutor();

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            currentEntry = getIntent().getParcelableExtra(EXTRA_CONTENT, Entry.class);
        } else {
            currentEntry = getIntent().getParcelableExtra(EXTRA_CONTENT);
        }

        if (currentEntry != null) {
            populateViews();
            setupButtons();
            setupSeasons();
            checkIfInWatchlist();
        }
    }

    private void populateViews() {
        CollapsingToolbarLayout collapsingToolbar = findViewById(R.id.collapsing_toolbar);
        collapsingToolbar.setTitle(currentEntry.getTitle());

        ImageView poster = findViewById(R.id.detail_poster);
        Glide.with(this).load(currentEntry.getPoster()).into(poster);

        TextView title = findViewById(R.id.detail_title);
        title.setText(currentEntry.getTitle());

        TextView yearRating = findViewById(R.id.detail_year_rating);
        String yearRatingText = currentEntry.getYear() + " • " + currentEntry.getRating() + "/10";
        yearRating.setText(yearRatingText);

        TextView description = findViewById(R.id.detail_description);
        description.setText(currentEntry.getDescription());
    }

    private void setupButtons() {
        Button playButton = findViewById(R.id.play_button);
        playButton.setOnClickListener(v -> {
            if (("movie".equals(currentEntry.getType()) || "live".equals(currentEntry.getType())) && currentEntry.getServers() != null && !currentEntry.getServers().isEmpty()) {
                playVideo(currentEntry.getServers().get(0).getUrl());
            } else if ("series".equals(currentEntry.getType())) {
                Toast.makeText(this, "Please select an episode to play.", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "No video source available.", Toast.LENGTH_SHORT).show();
            }
        });

        watchlistButton = findViewById(R.id.watchlist_button);
        watchlistButton.setOnClickListener(v -> toggleWatchlist());

        likeButton = findViewById(R.id.like_button);
        dislikeButton = findViewById(R.id.dislike_button);

        likeButton.setOnClickListener(v -> postInteraction("like"));
        dislikeButton.setOnClickListener(v -> postInteraction("dislike"));
    }

    private void checkIfInWatchlist() {
        watchlistDao.getItemById(currentEntry.getId()).observe(this, entry -> {
            isInWatchlist = entry != null;
            updateWatchlistButton();
        });
    }

    private void toggleWatchlist() {
        executorService.execute(() -> {
            final String message;
            if (isInWatchlist) {
                watchlistDao.delete(currentEntry);
                message = "Removed from Watchlist";
            } else {
                watchlistDao.insert(currentEntry);
                message = "Added to Watchlist";
            }
            runOnUiThread(() -> Toast.makeText(DetailActivity.this, message, Toast.LENGTH_SHORT).show());
        });
    }

    private void updateWatchlistButton() {
        if (isInWatchlist) {
            watchlistButton.setText("Remove from Watchlist");
        } else {
            watchlistButton.setText("Add to Watchlist");
        }
    }

    private void postInteraction(String action) {
        ApiService apiService = RetrofitClient.getClient().create(ApiService.class);
        InteractionRequest request = new InteractionRequest(action, currentEntry.getId(), currentEntry.getType());

        apiService.postInteraction(request).enqueue(new Callback<InteractionResponse>() {
            @Override
            public void onResponse(Call<InteractionResponse> call, Response<InteractionResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    String message = response.body().getMessage();
                    Toast.makeText(DetailActivity.this, message, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(DetailActivity.this, "Action failed", Toast.LENGTH_SHORT).show();
                    Log.e(TAG, "Interaction API call failed. Code: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<InteractionResponse> call, Throwable t) {
                Toast.makeText(DetailActivity.this, "Action failed: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                Log.e(TAG, "Interaction API call failed: " + t.getMessage());
            }
        });
    }

    private void setupSeasons() {
        if ("series".equals(currentEntry.getType()) && currentEntry.getSeasons() != null && !currentEntry.getSeasons().isEmpty()) {
            TextView seasonsLabel = findViewById(R.id.seasons_label);
            seasonsLabel.setVisibility(View.VISIBLE);

            RecyclerView seasonsRecyclerView = findViewById(R.id.recycler_view_seasons);
            seasonsRecyclerView.setVisibility(View.VISIBLE);
            seasonsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
            SeasonAdapter seasonAdapter = new SeasonAdapter(this, currentEntry.getSeasons(), this);
            seasonsRecyclerView.setAdapter(seasonAdapter);
        }
    }

    @Override
    public void onItemClick(Episode episode) {
        if (episode.getServers() != null && !episode.getServers().isEmpty()) {
            playVideo(episode.getServers().get(0).getUrl());
        } else {
            // This is the case based on the current API design.
            // In a real app, you might make another API call here to fetch servers for this specific episode.
            Toast.makeText(this, "No servers available for this episode.", Toast.LENGTH_SHORT).show();
        }
    }

    private void playVideo(String url) {
        Intent intent = new Intent(this, PlayerActivity.class);
        intent.putExtra(PlayerActivity.EXTRA_URL, url);
        startActivity(intent);
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}

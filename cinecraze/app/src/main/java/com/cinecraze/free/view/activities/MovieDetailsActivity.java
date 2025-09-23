package com.cinecraze.free.view.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;

import com.bumptech.glide.Glide;
import com.cinecraze.free.R;
import com.cinecraze.free.db.MovieDatabase;
import com.cinecraze.free.model.Movie;
import com.cinecraze.free.viewmodel.MovieViewModel;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MovieDetailsActivity extends AppCompatActivity {

    private MovieViewModel movieViewModel;
    private Movie movie;
    private FloatingActionButton fabFavorite;
    private Button playButton;
    private boolean isFavorite = false;
    private InterstitialAd mInterstitialAd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_movie_details);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        movieViewModel = new ViewModelProvider(this).get(MovieViewModel.class);
        movie = (Movie) getIntent().getSerializableExtra("movie");

        ImageView moviePoster = findViewById(R.id.movie_poster);
        TextView movieTitle = findViewById(R.id.movie_title);
        TextView movieReleaseDate = findViewById(R.id.movie_release_date);
        TextView movieOverview = findViewById(R.id.movie_overview);
        fabFavorite = findViewById(R.id.fab_favorite);
        playButton = findViewById(R.id.play_button);

        movieTitle.setText(movie.getTitle());
        movieReleaseDate.setText(movie.getReleaseDate());
        movieOverview.setText(movie.getOverview());

        Glide.with(this)
                .load("https://image.tmdb.org/t/p/w500" + movie.getPosterPath())
                .into(moviePoster);

        checkIfFavorite();
        loadInterstitialAd();

        fabFavorite.setOnClickListener(v -> {
            if (isFavorite) {
                movieViewModel.deleteMovie(movie);
                fabFavorite.setImageResource(R.drawable.ic_favorite_border);
                isFavorite = false;
            } else {
                movieViewModel.insertMovie(movie);
                fabFavorite.setImageResource(R.drawable.ic_favorite);
                isFavorite = true;
            }
        });

        playButton.setOnClickListener(v -> {
            if (mInterstitialAd != null) {
                mInterstitialAd.show(MovieDetailsActivity.this);
            } else {
                startPlayerActivity();
            }
        });
    }

    private void checkIfFavorite() {
        MovieDatabase.databaseWriteExecutor.execute(() -> {
            Movie movieFromDb = MovieDatabase.getDatabase(getApplicationContext()).movieDao().getMovieById(movie.getId());
            if (movieFromDb != null) {
                isFavorite = true;
                runOnUiThread(() -> fabFavorite.setImageResource(R.drawable.ic_favorite));
            } else {
                isFavorite = false;
                runOnUiThread(() -> fabFavorite.setImageResource(R.drawable.ic_favorite_border));
            }
        });
    }

    private void loadInterstitialAd() {
        AdRequest adRequest = new AdRequest.Builder().build();
        InterstitialAd.load(this, "ca-app-pub-3940256099942544/1033173712", adRequest,
                new InterstitialAdLoadCallback() {
                    @Override
                    public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
                        mInterstitialAd = interstitialAd;
                    }

                    @Override
                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                        mInterstitialAd = null;
                    }
                });
    }

    private void startPlayerActivity() {
        Intent intent = new Intent(MovieDetailsActivity.this, PlayerActivity.class);
        // TODO: Replace with actual video URL from API
        intent.putExtra("videoUrl", "http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4");
        startActivity(intent);
    }
}

package com.cinecraze.free.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.cinecraze.free.db.MovieDao;
import com.cinecraze.free.db.MovieDatabase;
import com.cinecraze.free.model.GenreApiResponse;
import com.cinecraze.free.model.Movie;
import com.cinecraze.free.model.MovieApiResponse;
import com.cinecraze.free.model.SeriesApiResponse;
import com.cinecraze.free.model.TvShowApiResponse;
import com.cinecraze.free.network.ApiClient;
import com.cinecraze.free.network.ApiService;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MovieRepository {

    private ApiService apiService;
    private MovieDao movieDao;
    private LiveData<List<Movie>> allMovies;

    public MovieRepository(Application application) {
        apiService = ApiClient.getClient().create(ApiService.class);
        MovieDatabase db = MovieDatabase.getDatabase(application);
        movieDao = db.movieDao();
        allMovies = movieDao.getAllMovies();
    }

    public LiveData<MovieApiResponse> getMovies(int page) {
        final MutableLiveData<MovieApiResponse> data = new MutableLiveData<>();
        apiService.getMovies(page).enqueue(new Callback<MovieApiResponse>() {
            @Override
            public void onResponse(Call<MovieApiResponse> call, Response<MovieApiResponse> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<MovieApiResponse> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<SeriesApiResponse> getSeries(int page) {
        final MutableLiveData<SeriesApiResponse> data = new MutableLiveData<>();
        apiService.getSeries(page).enqueue(new Callback<SeriesApiResponse>() {
            @Override
            public void onResponse(Call<SeriesApiResponse> call, Response<SeriesApiResponse> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<SeriesApiResponse> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<TvShowApiResponse> getTvShows(int page) {
        final MutableLiveData<TvShowApiResponse> data = new MutableLiveData<>();
        apiService.getTvShows(page).enqueue(new Callback<TvShowApiResponse>() {
            @Override
            public void onResponse(Call<TvShowApiResponse> call, Response<TvShowApiResponse> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<TvShowApiResponse> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<MovieApiResponse> searchMovies(String query, int page) {
        final MutableLiveData<MovieApiResponse> data = new MutableLiveData<>();
        apiService.searchMovies(query, page).enqueue(new Callback<MovieApiResponse>() {
            @Override
            public void onResponse(Call<MovieApiResponse> call, Response<MovieApiResponse> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<MovieApiResponse> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<GenreApiResponse> getGenres() {
        final MutableLiveData<GenreApiResponse> data = new MutableLiveData<>();
        apiService.getGenres().enqueue(new Callback<GenreApiResponse>() {
            @Override
            public void onResponse(Call<GenreApiResponse> call, Response<GenreApiResponse> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<GenreApiResponse> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public void insertMovie(Movie movie) {
        MovieDatabase.databaseWriteExecutor.execute(() -> {
            movieDao.insert(movie);
        });
    }

    public void deleteMovie(Movie movie) {
        MovieDatabase.databaseWriteExecutor.execute(() -> {
            movieDao.delete(movie);
        });
    }

    public LiveData<List<Movie>> getAllMovies() {
        return allMovies;
    }
}

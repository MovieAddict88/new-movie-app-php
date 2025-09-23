package com.cinecraze.free.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.cinecraze.free.model.GenreApiResponse;
import com.cinecraze.free.model.Movie;
import com.cinecraze.free.model.MovieApiResponse;
import com.cinecraze.free.repository.MovieRepository;

import java.util.List;

public class MovieViewModel extends AndroidViewModel {

    private MovieRepository movieRepository;
    private LiveData<List<Movie>> allMovies;

    public MovieViewModel(@NonNull Application application) {
        super(application);
        movieRepository = new MovieRepository(application);
        allMovies = movieRepository.getAllMovies();
    }

    public MovieViewModel(@NonNull Application application, MovieRepository movieRepository) {
        super(application);
        this.movieRepository = movieRepository;
        allMovies = movieRepository.getAllMovies();
    }

    public LiveData<MovieApiResponse> getMovies(int page) {
        return movieRepository.getMovies(page);
    }

    public LiveData<MovieApiResponse> searchMovies(String query, int page) {
        return movieRepository.searchMovies(query, page);
    }

    public LiveData<GenreApiResponse> getGenres() {
        return movieRepository.getGenres();
    }

    public void insertMovie(Movie movie) {
        movieRepository.insertMovie(movie);
    }

    public void deleteMovie(Movie movie) {
        movieRepository.deleteMovie(movie);
    }

    public LiveData<List<Movie>> getAllMovies() {
        return allMovies;
    }
}

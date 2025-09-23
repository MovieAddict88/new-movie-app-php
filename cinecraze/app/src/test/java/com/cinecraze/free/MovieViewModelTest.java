package com.cinecraze.free;

import android.app.Application;

import androidx.arch.core.executor.testing.InstantTaskExecutorRule;
import androidx.lifecycle.MutableLiveData;

import com.cinecraze.free.model.MovieApiResponse;
import com.cinecraze.free.repository.MovieRepository;
import com.cinecraze.free.viewmodel.MovieViewModel;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class MovieViewModelTest {

    @Rule
    public InstantTaskExecutorRule instantTaskExecutorRule = new InstantTaskExecutorRule();

    @Mock
    private MovieRepository movieRepository;

    @Mock
    private Application application;

    private MovieViewModel movieViewModel;

    @Before
    public void setUp() {
        movieViewModel = new MovieViewModel(application, movieRepository);
    }

    @Test
    public void getMovies() {
        MutableLiveData<MovieApiResponse> liveData = new MutableLiveData<>();
        when(movieRepository.getMovies(1)).thenReturn(liveData);

        movieViewModel.getMovies(1);
        verify(movieRepository).getMovies(1);
    }
}

package com.cinecraze.free.network;

import com.cinecraze.free.model.GenreApiResponse;
import com.cinecraze.free.model.MovieApiResponse;
import com.cinecraze.free.model.SeriesApiResponse;
import com.cinecraze.free.model.TvShowApiResponse;
import com.cinecraze.free.model.User;

import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ApiService {

    @GET("movies.php")
    Call<MovieApiResponse> getMovies(@Query("page") int page);

    @GET("series.php")
    Call<SeriesApiResponse> getSeries(@Query("page") int page);

    @GET("tv.php")
    Call<TvShowApiResponse> getTvShows(@Query("page") int page);

    @FormUrlEncoded
    @POST("login.php")
    Call<User> login(@Field("email") String email, @Field("password") String password);

    @FormUrlEncoded
    @POST("register.php")
    Call<User> register(@Field("name") String name, @Field("email") String email, @Field("password") String password);

    @GET("search.php")
    Call<MovieApiResponse> searchMovies(@Query("query") String query, @Query("page") int page);

    @GET("genres.php")
    Call<GenreApiResponse> getGenres();
}

package com.cinecraze.free.network;

import com.cinecraze.free.models.ApiResponse;
import com.cinecraze.free.models.LiveTv;
import com.cinecraze.free.models.Movie;
import com.cinecraze.free.models.AuthResponse;
import com.cinecraze.free.models.Series;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ApiService {

    @FormUrlEncoded
    @POST("auth/login")
    Call<AuthResponse> login(
            @Field("email") String email,
            @Field("password") String password
    );

    @FormUrlEncoded
    @POST("auth/register")
    Call<AuthResponse> register(
            @Field("name") String name,
            @Field("email") String email,
            @Field("password") String password
    );

    @GET("movies/popular")
    Call<ApiResponse<Movie>> getPopularMovies(@Query("page") int page);

    @GET("movies/top_rated")
    Call<ApiResponse<Movie>> getTopRatedMovies(@Query("page") int page);

    @GET("series/popular")
    Call<ApiResponse<Series>> getPopularSeries(@Query("page") int page);

    @GET("series/top_rated")
    Call<ApiResponse<Series>> getTopRatedSeries(@Query("page") int page);

    @GET("livetv/all")
    Call<ApiResponse<LiveTv>> getLiveTvChannels(@Query("page") int page);
}

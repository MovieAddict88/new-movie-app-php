package com.cinecraze.free.network;

import com.cinecraze.free.models.LoginRequest;
import com.cinecraze.free.models.LoginResponse;
import com.cinecraze.free.models.RegisterRequest;
import com.cinecraze.free.models.RegisterResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

import com.cinecraze.free.models.ContentResponse;

import retrofit2.http.GET;
import retrofit2.http.Query;

public interface ApiService {
    @POST("api/auth.php")
    Call<LoginResponse> login(@Body LoginRequest request);

    @POST("api/auth.php")
    Call<RegisterResponse> register(@Body RegisterRequest request);

    @GET("api/content.php")
    Call<ContentResponse> getContent(@Query("page") int page, @Query("limit") int limit, @Query("type") String type);

    @GET("api/content.php")
    Call<ContentResponse> searchContent(@Query("search") String query, @Query("page") int page, @Query("limit") int limit);

    @POST("api/interactions.php")
    Call<Void> likeContent(@Body com.cinecraze.free.models.InteractionRequest request);

    @GET("api/content.php")
    Call<ContentResponse> getContentById(@Query("id") int id, @Query("type") String type);

    @GET("api/content.php")
    Call<ContentResponse> getWatchlistItems(@Query("ids") String ids, @Query("type") String type);
}

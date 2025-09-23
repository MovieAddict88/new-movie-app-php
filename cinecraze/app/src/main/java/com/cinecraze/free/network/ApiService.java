package com.cinecraze.free.network;

import com.cinecraze.free.models.AuthRequest;
import com.cinecraze.free.models.AuthResponse;
import com.cinecraze.free.models.ContentResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ApiService {

    @POST("api/auth.php")
    Call<AuthResponse> performAuth(@Body AuthRequest request);

    @GET("api/content.php")
    Call<ContentResponse> getContent(
            @Query("page") int page,
            @Query("limit") int limit,
            @Query("sort") String sort,
            @Query("type") String type
    );
}

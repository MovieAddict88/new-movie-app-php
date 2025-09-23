package com.cinecraze.free.network;

import com.cinecraze.free.models.AuthRequest;
import com.cinecraze.free.models.AuthResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {

    @POST("api/auth.php")
    Call<AuthResponse> login(@Body AuthRequest request);

    @POST("api/auth.php")
    Call<AuthResponse> register(@Body AuthRequest request);
}

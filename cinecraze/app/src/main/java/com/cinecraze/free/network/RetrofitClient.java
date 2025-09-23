package com.cinecraze.free.network;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {

    // The live BASE_URL for the production API.
    private static final String BASE_URL = "https://moviefcs.infinityfreeapp.com/";

    private static Retrofit retrofit = null;

    public static Retrofit getClient() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .client(UnsafeOkHttpClient.getUnsafeOkHttpClient()) // Use the unsafe client for diagnostics
                    .build();
        }
        return retrofit;
    }
}

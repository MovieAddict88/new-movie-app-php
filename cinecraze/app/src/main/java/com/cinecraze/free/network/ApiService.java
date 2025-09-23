package com.cinecraze.free.network;

import com.cinecraze.free.models.CineData;
import com.cinecraze.free.models.InteractionRequest;
import com.cinecraze.free.models.InteractionResponse;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ApiService {

    @GET("api/content.php")
    Call<CineData> getContent(
            @Query("page") int page,
            @Query("limit") int limit,
            @Query("sort") String sort,
            @Query("type") String type
    );

    @POST("api/interactions.php")
    Call<InteractionResponse> postInteraction(@Body InteractionRequest request);
}

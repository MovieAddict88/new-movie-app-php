package com.cinecraze.free.api;

import com.cinecraze.free.models.ApiResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface ApiService {

    /**
     * Fetches the main content from the API.
     *
     * @param page  The page number for pagination.
     * @param limit The number of items per page.
     * @param sort  The sorting order ('newest', 'rating', 'popular').
     * @param type  The content type filter ('all', 'movie', 'series', 'live').
     * @return A Call object for the ApiResponse.
     */
    @GET("content.php")
    Call<ApiResponse> getContent(
            @Query("page") int page,
            @Query("limit") int limit,
            @Query("sort") String sort,
            @Query("type") String type
    );
}

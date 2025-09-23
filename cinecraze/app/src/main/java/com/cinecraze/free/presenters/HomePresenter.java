package com.cinecraze.free.presenters;

import com.cinecraze.free.api.ApiClient;
import com.cinecraze.free.api.ApiService;
import com.cinecraze.free.models.ApiResponse;
import com.cinecraze.free.models.Category;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomePresenter implements HomeContract.Presenter {

    private HomeContract.View view;
    private ApiService apiService;

    public HomePresenter() {
        this.apiService = ApiClient.getClient().create(ApiService.class);
    }

    @Override
    public void attachView(HomeContract.View view) {
        this.view = view;
    }

    @Override
    public void detachView() {
        this.view = null;
    }

    @Override
    public void loadContent(int page, int limit, String sort, String type) {
        if (view != null) {
            view.showLoading();
        }

        apiService.getContent(page, limit, sort, type).enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                if (view != null) {
                    view.hideLoading();
                    if (response.isSuccessful() && response.body() != null) {
                        List<Category> categories = response.body().getCategories();
                        if (categories != null && !categories.isEmpty()) {
                            view.displayContent(categories);
                        } else {
                            view.showError("No content found.");
                        }
                    } else {
                        view.showError("Failed to fetch data. Error code: " + response.code());
                    }
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                if (view != null) {
                    view.hideLoading();
                    view.showError("An error occurred: " + t.getMessage());
                }
            }
        });
    }
}

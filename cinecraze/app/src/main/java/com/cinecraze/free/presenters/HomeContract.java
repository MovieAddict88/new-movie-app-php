package com.cinecraze.free.presenters;

import com.cinecraze.free.models.Category;
import java.util.List;

public interface HomeContract {

    interface View {
        void showLoading();
        void hideLoading();
        void displayContent(List<Category> categories);
        void showError(String message);
    }

    interface Presenter {
        void attachView(View view);
        void detachView();
        void loadContent(int page, int limit, String sort, String type);
    }
}

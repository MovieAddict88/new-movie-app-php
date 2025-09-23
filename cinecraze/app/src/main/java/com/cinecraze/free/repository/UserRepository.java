package com.cinecraze.free.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.cinecraze.free.model.User;
import com.cinecraze.free.network.ApiClient;
import com.cinecraze.free.network.ApiService;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UserRepository {

    private ApiService apiService;

    public UserRepository() {
        apiService = ApiClient.getClient().create(ApiService.class);
    }

    public LiveData<User> login(String email, String password) {
        final MutableLiveData<User> data = new MutableLiveData<>();
        // Dummy implementation
        if (email.equals("test@test.com") && password.equals("password")) {
            User user = new User();
            user.setId(1);
            user.setName("Test User");
            user.setEmail(email);
            user.setToken("dummy_token");
            data.setValue(user);
        } else {
            data.setValue(null);
        }
        return data;
    }

    public LiveData<User> register(String name, String email, String password) {
        final MutableLiveData<User> data = new MutableLiveData<>();
        // Dummy implementation
        User user = new User();
        user.setId(2);
        user.setName(name);
        user.setEmail(email);
        user.setToken("dummy_token");
        data.setValue(user);
        return data;
    }
}

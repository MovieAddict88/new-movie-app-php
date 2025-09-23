package com.cinecraze.free.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.cinecraze.free.model.User;
import com.cinecraze.free.repository.UserRepository;

public class UserViewModel extends ViewModel {

    private UserRepository userRepository;

    public UserViewModel() {
        userRepository = new UserRepository();
    }

    public LiveData<User> login(String email, String password) {
        return userRepository.login(email, password);
    }

    public LiveData<User> register(String name, String email, String password) {
        return userRepository.register(name, email, password);
    }
}

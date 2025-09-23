package com.cinecraze.free.util;

import android.content.Context;
import android.content.SharedPreferences;

import com.cinecraze.free.model.User;

public class SessionManager {

    private static final String SHARED_PREF_NAME = "cinecraze_session";
    private static final String KEY_USER_ID = "key_user_id";
    private static final String KEY_USER_NAME = "key_user_name";
    private static final String KEY_USER_EMAIL = "key_user_email";
    private static final String KEY_USER_TOKEN = "key_user_token";

    private SharedPreferences sharedPreferences;
    private Context context;
    private SharedPreferences.Editor editor;

    public SessionManager(Context context) {
        this.context = context;
        sharedPreferences = context.getSharedPreferences(SHARED_PREF_NAME, Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }

    public void createLoginSession(User user) {
        editor.putInt(KEY_USER_ID, user.getId());
        editor.putString(KEY_USER_NAME, user.getName());
        editor.putString(KEY_USER_EMAIL, user.getEmail());
        editor.putString(KEY_USER_TOKEN, user.getToken());
        editor.commit();
    }

    public boolean isLoggedIn() {
        return sharedPreferences.getString(KEY_USER_TOKEN, null) != null;
    }

    public User getUserDetails() {
        User user = new User();
        user.setId(sharedPreferences.getInt(KEY_USER_ID, -1));
        user.setName(sharedPreferences.getString(KEY_USER_NAME, null));
        user.setEmail(sharedPreferences.getString(KEY_USER_EMAIL, null));
        user.setToken(sharedPreferences.getString(KEY_USER_TOKEN, null));
        return user;
    }

    public void logoutUser() {
        editor.clear();
        editor.commit();
    }
}

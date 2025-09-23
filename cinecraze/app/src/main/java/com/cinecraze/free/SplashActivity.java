package com.cinecraze.free;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.cinecraze.free.room.UserDatabase;
import com.cinecraze.free.room.UserEntity;

public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_TIMEOUT = 3000; // 3 seconds

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler().postDelayed(() -> {
            UserDatabase database = UserDatabase.getDatabase(getApplicationContext());
            App.databaseWriteExecutor.execute(() -> {
                UserEntity user = database.userDao().getUser();
                if (user != null) {
                    startActivity(new Intent(SplashActivity.this, MainActivity.class));
                } else {
                    startActivity(new Intent(SplashActivity.this, LoginActivity.class));
                }
                finish();
            });
        }, SPLASH_TIMEOUT);
    }
}

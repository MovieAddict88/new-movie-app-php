package com.cinecraze.free.view.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.cinecraze.free.R;
import com.cinecraze.free.viewmodel.UserViewModel;

public class RegisterActivity extends AppCompatActivity {

    private EditText name, email, password;
    private Button register;
    private TextView login;
    private UserViewModel userViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        userViewModel = new ViewModelProvider(this).get(UserViewModel.class);

        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        register = findViewById(R.id.register);
        login = findViewById(R.id.login);

        register.setOnClickListener(v -> {
            String nameStr = name.getText().toString();
            String emailStr = email.getText().toString();
            String passwordStr = password.getText().toString();
            userViewModel.register(nameStr, emailStr, passwordStr).observe(this, user -> {
                if (user != null) {
                    startActivity(new Intent(RegisterActivity.this, MainActivity.class));
                    finish();
                } else {
                    Toast.makeText(RegisterActivity.this, "Registration failed", Toast.LENGTH_SHORT).show();
                }
            });
        });

        login.setOnClickListener(v -> {
            finish();
        });
    }
}

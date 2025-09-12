package com.example.messenger.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.messenger.MainActivity;
import com.example.messenger.R;
import com.example.messenger.activities.ChatAppActivity;
import com.example.messenger.models.User;
import com.example.messenger.utils.PreferenceManager;

public class HomeActivity extends AppCompatActivity {

    private TextView welcomeText;
    private Button logoutButton;
    private PreferenceManager preferenceManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        preferenceManager = new PreferenceManager(this);
        initViews();
        setupClickListeners();
        displayUserInfo();
    }

    private void initViews() {
        welcomeText = findViewById(R.id.tv_welcome);
        logoutButton = findViewById(R.id.btn_logout);
    }

    private void setupClickListeners() {
        logoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logout();
            }
        });
    }

    private void displayUserInfo() {
        User user = preferenceManager.getLoggedInUser();
        if (user != null) {
            welcomeText.setText("Welcome, " + user.getFullName() + "!\n\nLogin Successful!");
        } else {
            welcomeText.setText("Login Successful!");
        }
    }

    private void logout() {
        preferenceManager.clearUserSession();
        Intent intent = new Intent(HomeActivity.this, ChatAppActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    @Override
    public void onBackPressed() {
        // Prevent going back to login screen after successful login
        moveTaskToBack(true);
    }
}

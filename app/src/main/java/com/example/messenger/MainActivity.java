package com.example.messenger;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.messenger.activities.WelcomeActivity;
import com.example.messenger.activities.HomeActivity;
import com.example.messenger.activities.ChatAppActivity;
import com.example.messenger.utils.PreferenceManager;

public class MainActivity extends AppCompatActivity {

    private PreferenceManager preferenceManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        preferenceManager = new PreferenceManager(this);
        
        // Check if user is already logged in and remember me is enabled
        if (preferenceManager.isLoggedIn() && preferenceManager.isRememberMeEnabled()) {
            // Go directly to home screen
            Intent intent = new Intent(MainActivity.this, HomeActivity.class);
            startActivity(intent);
            finish();
        } else if (preferenceManager.isFirstTimeLaunch()) {
            // Show onboarding for first time users only
            preferenceManager.setFirstTimeLaunch(false);
            Intent intent = new Intent(MainActivity.this, WelcomeActivity.class);
            startActivity(intent);
            finish();
        } else {
            // Go directly to ChatApp for returning users (skip onboarding)
            Intent intent = new Intent(MainActivity.this, ChatAppActivity.class);
            startActivity(intent);
            finish();
        }
    }
}
package com.example.messenger.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.messenger.R;

public class WelcomeActivity extends AppCompatActivity {

    private Button getStartedButton;
    private TextView skipText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        initViews();
        setupClickListeners();
    }

    private void initViews() {
        getStartedButton = findViewById(R.id.btn_get_started);
        skipText = findViewById(R.id.tv_skip);
    }

    private void setupClickListeners() {
        getStartedButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToSignIn();
            }
        });

        skipText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToSignIn();
            }
        });
    }

    private void navigateToSignIn() {
        Intent intent = new Intent(WelcomeActivity.this, ChatAppActivity.class);
        startActivity(intent);
    }
}

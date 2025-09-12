package com.example.messenger.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.messenger.R;

public class ChatAppActivity extends AppCompatActivity {

    private Button signInButton;
    private Button createAccountButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chatapp);

        initViews();
        setupClickListeners();
    }

    private void initViews() {
        signInButton = findViewById(R.id.btn_sign_in);
        createAccountButton = findViewById(R.id.btn_create_account);
    }

    private void setupClickListeners() {
        signInButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToSignIn();
            }
        });

        createAccountButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToCreateAccount();
            }
        });
    }

    private void navigateToSignIn() {
        Intent intent = new Intent(ChatAppActivity.this, SignInActivity.class);
        startActivity(intent);
    }

    private void navigateToCreateAccount() {
        Intent intent = new Intent(ChatAppActivity.this, CreateAccountActivity.class);
        startActivity(intent);
    }
}

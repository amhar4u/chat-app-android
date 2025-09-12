package com.example.messenger.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.messenger.R;
import com.example.messenger.database.DatabaseHelper;
import com.example.messenger.models.User;
import com.example.messenger.utils.PreferenceManager;
import com.example.messenger.utils.ValidationUtils;

public class SignInActivity extends AppCompatActivity {

    private ImageView backButton;
    private EditText emailEditText;
    private EditText passwordEditText;
    private ImageView passwordToggle;
    private CheckBox rememberMeCheckBox;
    private TextView forgotPasswordText;
    private Button signInButton;
    private TextView signUpText;
    
    private boolean isPasswordVisible = false;
    private DatabaseHelper databaseHelper;
    private PreferenceManager preferenceManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);

        databaseHelper = new DatabaseHelper(this);
        preferenceManager = new PreferenceManager(this);
        
        initViews();
        setupClickListeners();
    }

    private void initViews() {
        backButton = findViewById(R.id.iv_back);
        emailEditText = findViewById(R.id.et_email);
        passwordEditText = findViewById(R.id.et_password);
        passwordToggle = findViewById(R.id.iv_password_toggle);
        rememberMeCheckBox = findViewById(R.id.cb_remember_me);
        forgotPasswordText = findViewById(R.id.tv_forgot_password);
        signInButton = findViewById(R.id.btn_sign_in);
        signUpText = findViewById(R.id.tv_sign_up);
    }

    private void setupClickListeners() {
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        passwordToggle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                togglePasswordVisibility();
            }
        });

        forgotPasswordText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle forgot password
            }
        });

        signInButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleSignIn();
            }
        });

        signUpText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToCreateAccount();
            }
        });
    }

    private void togglePasswordVisibility() {
        if (isPasswordVisible) {
            passwordEditText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            isPasswordVisible = false;
        } else {
            passwordEditText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            isPasswordVisible = true;
        }
        passwordEditText.setSelection(passwordEditText.getText().length());
    }

    private void handleSignIn() {
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();
        boolean rememberMe = rememberMeCheckBox.isChecked();
        
        // Validate input fields
        String emailError = ValidationUtils.getEmailError(email);
        String passwordError = ValidationUtils.getPasswordError(password);
        
        if (emailError != null) {
            emailEditText.setError(emailError);
            emailEditText.requestFocus();
            return;
        }
        
        if (passwordError != null) {
            passwordEditText.setError(passwordError);
            passwordEditText.requestFocus();
            return;
        }
        
        // Clear previous errors
        emailEditText.setError(null);
        passwordEditText.setError(null);
        
        // Attempt to login
        User user = databaseHelper.loginUser(email, password);
        
        if (user != null) {
            // Login successful
            preferenceManager.saveUserSession(user, rememberMe);
            
            Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show();
            
            // Navigate to home activity
            Intent intent = new Intent(SignInActivity.this, HomeActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        } else {
            // Login failed
            Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show();
            passwordEditText.setText("");
            passwordEditText.requestFocus();
        }
    }

    private void navigateToCreateAccount() {
        Intent intent = new Intent(SignInActivity.this, CreateAccountActivity.class);
        startActivity(intent);
    }
}

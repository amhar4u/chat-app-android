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

public class CreateAccountActivity extends AppCompatActivity {

    private ImageView backButton;
    private EditText nameEditText;
    private EditText emailEditText;
    private EditText passwordEditText;
    private EditText confirmPasswordEditText;
    private ImageView passwordToggle;
    private ImageView confirmPasswordToggle;
    private CheckBox termsCheckBox;
    private TextView termsConditionText;
    private Button signUpButton;
    private TextView signInText;
    
    private boolean isPasswordVisible = false;
    private boolean isConfirmPasswordVisible = false;
    private DatabaseHelper databaseHelper;
    private PreferenceManager preferenceManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_account);

        databaseHelper = new DatabaseHelper(this);
        preferenceManager = new PreferenceManager(this);
        
        initViews();
        setupClickListeners();
    }

    private void initViews() {
        backButton = findViewById(R.id.iv_back);
        nameEditText = findViewById(R.id.et_name);
        emailEditText = findViewById(R.id.et_email);
        passwordEditText = findViewById(R.id.et_password);
        confirmPasswordEditText = findViewById(R.id.et_confirm_password);
        passwordToggle = findViewById(R.id.iv_password_toggle);
        confirmPasswordToggle = findViewById(R.id.iv_confirm_password_toggle);
        termsCheckBox = findViewById(R.id.cb_terms);
        termsConditionText = findViewById(R.id.tv_terms_condition);
        signUpButton = findViewById(R.id.btn_sign_up);
        signInText = findViewById(R.id.tv_sign_in);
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

        confirmPasswordToggle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toggleConfirmPasswordVisibility();
            }
        });

        termsConditionText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle terms and conditions click
            }
        });

        signUpButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleSignUp();
            }
        });

        signInText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Go back to sign in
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

    private void toggleConfirmPasswordVisibility() {
        if (isConfirmPasswordVisible) {
            confirmPasswordEditText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            isConfirmPasswordVisible = false;
        } else {
            confirmPasswordEditText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            isConfirmPasswordVisible = true;
        }
        confirmPasswordEditText.setSelection(confirmPasswordEditText.getText().length());
    }

    private void handleSignUp() {
        String name = nameEditText.getText().toString().trim();
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();
        String confirmPassword = confirmPasswordEditText.getText().toString().trim();
        boolean termsAccepted = termsCheckBox.isChecked();
        
        // Validate input fields
        String nameError = ValidationUtils.getNameError(name);
        String emailError = ValidationUtils.getEmailError(email);
        String passwordError = ValidationUtils.getPasswordError(password);
        String confirmPasswordError = ValidationUtils.getConfirmPasswordError(password, confirmPassword);
        
        if (nameError != null) {
            nameEditText.setError(nameError);
            nameEditText.requestFocus();
            return;
        }
        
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
        
        if (confirmPasswordError != null) {
            confirmPasswordEditText.setError(confirmPasswordError);
            confirmPasswordEditText.requestFocus();
            return;
        }
        
        if (!termsAccepted) {
            Toast.makeText(this, "Please accept the terms and conditions", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // Clear previous errors
        nameEditText.setError(null);
        emailEditText.setError(null);
        passwordEditText.setError(null);
        confirmPasswordEditText.setError(null);
        
        // Check if email already exists
        if (databaseHelper.isEmailExists(email)) {
            emailEditText.setError("Email already exists");
            emailEditText.requestFocus();
            return;
        }
        
        // Create new user
        User newUser = new User(email, password, name);
        boolean isRegistered = databaseHelper.registerUser(newUser);
        
        if (isRegistered) {
            // Registration successful
            Toast.makeText(this, "Account created successfully!", Toast.LENGTH_SHORT).show();
            
            // Auto login the user
            User loginUser = databaseHelper.loginUser(email, password);
            if (loginUser != null) {
                preferenceManager.saveUserSession(loginUser, false); // Default remember me to false for new accounts
                
                // Navigate to home activity
                Intent intent = new Intent(CreateAccountActivity.this, HomeActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        } else {
            // Registration failed
            Toast.makeText(this, "Registration failed. Please try again.", Toast.LENGTH_SHORT).show();
        }
    }
}

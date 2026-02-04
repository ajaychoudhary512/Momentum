package com.example.momentum_sportsclubmanagement;

import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;


import androidx.appcompat.app.AppCompatActivity;


public class SecondActivity extends AppCompatActivity {
    private EditText etEmail;
    private EditText etPassword;
    private Button btnLogin;
    private TextView txtForgot;
    private TextView txtSignup;

    private static final int LOGIN_DELAY_MS = 1200;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);
        initViews();
        attachListeners();
    }

    private void initViews() {
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        txtForgot = findViewById(R.id.txtForgot);
        txtSignup = findViewById(R.id.txtSignup);

        AnimationDrawable anim = (AnimationDrawable) btnLogin.getBackground();
        anim.setEnterFadeDuration(500);
        anim.setExitFadeDuration(500);
        anim.start();
    }

    private void attachListeners() {
        btnLogin.setOnClickListener(v -> attemptLogin());

        txtForgot.setOnClickListener(v -> {
            Intent i = new Intent(SecondActivity.this, ForgotActivity.class);
            startActivity(i);
        });
        txtSignup.setOnClickListener(v -> {
            Intent i = new Intent(SecondActivity.this, SignupActivity.class);
            startActivity(i);
        });


    }

    private void attemptLogin() {
        // Hide previous errors
        etEmail.setError(null);
        etPassword.setError(null);

        String email = etEmail.getText() == null ? "" : etEmail.getText().toString().trim();
        String password = etPassword.getText() == null ? "" : etPassword.getText().toString();

        if (!isValidEmail(email)) {
            etEmail.setError("Enter a valid email");
            etEmail.requestFocus();
            return;
        }

        if (!isValidPassword(password)) {
            etPassword.setError("Password must be at least 6 characters");
            etPassword.requestFocus();
            return;
        }

        // Disable UI while "logging in"
        setUiEnabled(false);

        // Simulate network/login delay
        new Handler().postDelayed(() -> {
            // Simulate login success for any credentials for demo.
            boolean loginSuccess = true;

            if (loginSuccess) {
                Toast.makeText(SecondActivity.this, "Login successful", Toast.LENGTH_SHORT).show();
                openMainActivity();
            } else {
                Toast.makeText(SecondActivity.this, "Login failed: invalid credentials", Toast.LENGTH_SHORT).show();
                setUiEnabled(true);
            }
        }, LOGIN_DELAY_MS);
    }

    private boolean isValidEmail(String email) {
        return !TextUtils.isEmpty(email) && Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

    private boolean isValidPassword(String password) {
        return !TextUtils.isEmpty(password) && password.length() >= 6;
    }

    private void setUiEnabled(boolean enabled) {
        etEmail.setEnabled(enabled);
        etPassword.setEnabled(enabled);
        btnLogin.setEnabled(enabled);

        // Visual feedback:
        btnLogin.setAlpha(enabled ? 1.0f : 0.6f);
    }

    private void openMainActivity() {
        // TODO: Replace with your app's main activity
        Intent i = new Intent(SecondActivity.this, DashboardActivity.class);
        startActivity(i);
        finish();
    }
}

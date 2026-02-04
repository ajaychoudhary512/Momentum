package com.example.momentum_sportsclubmanagement;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ForgotActivity extends AppCompatActivity {

    private EditText etForgotEmail;
    private Button btnResetPassword;
    private TextView tvBackToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot);

        // Initialize views
        etForgotEmail = findViewById(R.id.etForgotEmail);
        btnResetPassword = findViewById(R.id.btnResetPassword);
        tvBackToLogin = findViewById(R.id.tvBackToLogin);

        // Reset Password click listener
        btnResetPassword.setOnClickListener(v -> {
            String email = etForgotEmail.getText().toString().trim();

            if (TextUtils.isEmpty(email)) {
                etForgotEmail.setError("Email is required");
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etForgotEmail.setError("Enter a valid email");
                return;
            }

            // Simulate password reset (replace with backend call)
            Toast.makeText(ForgotActivity.this,
                    "Password reset link sent to " + email, Toast.LENGTH_LONG).show();

            // Go back to login
            finish();
        });

        // Back to Login click listener
        tvBackToLogin.setOnClickListener(v -> finish());
    }
}

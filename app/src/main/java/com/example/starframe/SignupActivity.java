package com.example.starframe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class SignupActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Edge-to-edge for all phones
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
        getWindow().setStatusBarColor(android.graphics.Color.TRANSPARENT);

        setContentView(R.layout.activity_signup);

        // Apply Window Insets for dynamic top/bottom padding
        View mainLayout = findViewById(android.R.id.content);
        View logo = findViewById(R.id.signup_logo);
        
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(mainLayout, (v, insets) -> {
            androidx.core.graphics.Insets statusInsets = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.statusBars());
            androidx.core.graphics.Insets navInsets = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.navigationBars());
            
            logo.setPadding(logo.getPaddingLeft(), statusInsets.top, logo.getPaddingRight(), logo.getPaddingBottom());
            v.setPadding(v.getPaddingLeft(), v.getPaddingTop(), v.getPaddingRight(), navInsets.bottom);
            
            return insets;
        });

        AppCompatButton signupButton = findViewById(R.id.signup_button);
        TextView loginLink = findViewById(R.id.login_link);

        com.google.android.material.textfield.TextInputEditText nameInput = findViewById(R.id.name_input);
        com.google.android.material.textfield.TextInputEditText emailInput = findViewById(R.id.email_input);
        com.google.android.material.textfield.TextInputEditText passwordInput = findViewById(R.id.password_input);
        com.google.android.material.textfield.TextInputEditText confirmPasswordInput = findViewById(R.id.confirm_password_input);

        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = nameInput.getText().toString().trim();
                String email = emailInput.getText().toString().trim();
                String password = passwordInput.getText().toString().trim();
                String confirmPassword = confirmPasswordInput.getText().toString().trim();

                if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                    Toast.makeText(SignupActivity.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!email.toLowerCase().endsWith("@gmail.com")) {
                    Toast.makeText(SignupActivity.this, "Please use your original Google mail ID (@gmail.com)", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!password.equals(confirmPassword)) {
                    Toast.makeText(SignupActivity.this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Save user credentials to SharedPreferences
                android.content.SharedPreferences prefs = getSharedPreferences("StarFramePrefs", MODE_PRIVATE);
                prefs.edit()
                     .putString("user_password_" + email, password)
                     .putString("user_name_" + email, name)
                     .apply();

                Toast.makeText(SignupActivity.this, "Account created successfully!", Toast.LENGTH_SHORT).show();
                
                // Navigate to Login Screen
                Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
                startActivity(intent);
                finish(); // Close signup screen
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            }
        });

        loginLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            }
        });
    }
}
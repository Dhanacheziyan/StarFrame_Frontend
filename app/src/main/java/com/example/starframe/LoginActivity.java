package com.example.starframe;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;

public class LoginActivity extends AppCompatActivity {

    private int logoClickCount = 0;
    private long lastClickTime = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Edge-to-edge for all phones
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
        getWindow().setStatusBarColor(android.graphics.Color.TRANSPARENT);

        setContentView(R.layout.activity_login);

        // Apply Window Insets for dynamic top/bottom padding
        View mainLayout = findViewById(android.R.id.content);
        View logoView = findViewById(R.id.login_logo);
        
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(mainLayout, (v, insets) -> {
            androidx.core.graphics.Insets statusInsets = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.statusBars());
            androidx.core.graphics.Insets navInsets = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.navigationBars());
            
            logoView.setPadding(logoView.getPaddingLeft(), statusInsets.top, logoView.getPaddingRight(), logoView.getPaddingBottom());
            v.setPadding(v.getPaddingLeft(), v.getPaddingTop(), v.getPaddingRight(), navInsets.bottom);
            
            return insets;
        });

        ImageView logo = findViewById(R.id.login_logo);
        CardView loginCard = findViewById(R.id.login_card);
        AppCompatButton loginButton = findViewById(R.id.login_button);
        TextView createAccount = findViewById(R.id.create_account);
        TextView forgotPassword = findViewById(R.id.forgot_password);

        // Initial state: Hidden
        logo.setAlpha(0f);
        loginCard.setAlpha(0f);
        loginCard.setScaleX(0.9f);
        loginCard.setScaleY(0.9f);

        // Logo Click Listener for Admin Access (Triple Tap)
        logo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                long clickTime = System.currentTimeMillis();
                if (clickTime - lastClickTime < 500) {
                    logoClickCount++;
                } else {
                    logoClickCount = 1;
                }
                lastClickTime = clickTime;

                if (logoClickCount == 3) {
                    logoClickCount = 0; // Reset
                    Toast.makeText(LoginActivity.this, "Admin Access Granted", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(LoginActivity.this, AdminLoginActivity.class));
                }
            }
        });

        // 1. Logo Blink and Fade In Animation
        ObjectAnimator logoFade = ObjectAnimator.ofFloat(logo, View.ALPHA, 0f, 1f, 0.5f, 1f);
        logoFade.setDuration(1500);
        logoFade.setInterpolator(new AccelerateDecelerateInterpolator());
        
        logoFade.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                // 2. Login Panel Blink and Fade In with Scale
                ObjectAnimator cardFade = ObjectAnimator.ofFloat(loginCard, View.ALPHA, 0f, 1f, 0.7f, 1f);
                ObjectAnimator cardScaleX = ObjectAnimator.ofFloat(loginCard, View.SCALE_X, 0.9f, 1f);
                ObjectAnimator cardScaleY = ObjectAnimator.ofFloat(loginCard, View.SCALE_Y, 0.9f, 1f);
                
                cardFade.setDuration(1000);
                cardScaleX.setDuration(1000);
                cardScaleY.setDuration(1000);
                
                cardFade.start();
                cardScaleX.start();
                cardScaleY.start();
            }
        });

        logoFade.start();

        com.google.android.material.textfield.TextInputEditText emailInput = findViewById(R.id.email_input);
        com.google.android.material.textfield.TextInputEditText passwordInput = findViewById(R.id.password_input);

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = emailInput.getText().toString().trim();
                String password = passwordInput.getText().toString().trim();

                if (email.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "Please enter your email", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (password.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "Please enter your password", Toast.LENGTH_SHORT).show();
                    return;
                }

                android.content.SharedPreferences prefs = getSharedPreferences("StarFramePrefs", MODE_PRIVATE);
                String savedPassword = prefs.getString("user_password_" + email, null);

                // Enforce verification of credentials registered in SharedPreferences
                if (savedPassword != null && savedPassword.equals(password)) {
                    
                    // Save active user
                    prefs.edit()
                         .putString("logged_in_user_email", email)
                         .apply();

                    startActivity(new Intent(LoginActivity.this, HomeActivity.class));
                    finish();
                    overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                } else {
                    Toast.makeText(LoginActivity.this, "Invalid email or password", Toast.LENGTH_SHORT).show();
                }
            }
        });

        createAccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LoginActivity.this, SignupActivity.class));
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            }
        });

        forgotPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LoginActivity.this, ForgotPasswordActivity.class));
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            }
        });
    }
}

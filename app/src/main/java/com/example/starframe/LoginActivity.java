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
        setContentView(R.layout.activity_login);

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

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LoginActivity.this, HomeActivity.class));
                finish();
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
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

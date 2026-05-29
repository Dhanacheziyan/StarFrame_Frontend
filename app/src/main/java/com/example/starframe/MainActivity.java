package com.example.starframe;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ImageView logo;
    private View glowView;
    private View logoContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Edge-to-edge for all phones to remove top gap
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
        getWindow().setStatusBarColor(android.graphics.Color.TRANSPARENT);

        setContentView(R.layout.activity_main);

        logo = findViewById(R.id.logo);
        glowView = findViewById(R.id.glow_view);
        logoContainer = findViewById(R.id.logo_container);

        // Set initial state for animation
        logo.setScaleX(0.4f);
        logo.setScaleY(0.4f);
        logo.setAlpha(0f);

        // Start the sequence
        startSplashScreenAnimation();
    }

    private void startSplashScreenAnimation() {
        // 1. Scale Up & Fade In Animation
        PropertyValuesHolder scaleX = PropertyValuesHolder.ofFloat(View.SCALE_X, 1f);
        PropertyValuesHolder scaleY = PropertyValuesHolder.ofFloat(View.SCALE_Y, 1f);
        PropertyValuesHolder alpha = PropertyValuesHolder.ofFloat(View.ALPHA, 1f);

        ObjectAnimator logoAnimation = ObjectAnimator.ofPropertyValuesHolder(logo, scaleX, scaleY, alpha);
        logoAnimation.setDuration(1200);
        logoAnimation.setInterpolator(new AccelerateDecelerateInterpolator());

        logoAnimation.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                // 2. Start Glow Sweep Animation (Left to Right)
                startGlowAnimation();
            }
        });

        logoAnimation.start();
    }

    private void startGlowAnimation() {
        glowView.setVisibility(View.VISIBLE);
        
        // Wait for layout if necessary, but here we can use post to get widths
        logoContainer.post(() -> {
            float startX = -glowView.getWidth();
            float endX = logoContainer.getWidth();

            ObjectAnimator glowAnimator = ObjectAnimator.ofFloat(glowView, "translationX", startX, endX);
            glowAnimator.setDuration(1500);
            glowAnimator.setInterpolator(new LinearInterpolator());
            
            glowAnimator.addListener(new AnimatorListenerAdapter() {
                @Override
                public void onAnimationEnd(Animator animation) {
                    // 3. Move to next screen
                    navigateToNext();
                }
            });
            glowAnimator.start();
        });
    }

    private void navigateToNext() {
        new Handler().postDelayed(() -> {
            // Forced to show every time during development
            Intent intent = new Intent(MainActivity.this, CinematicOnboardingActivity.class);
            
            startActivity(intent);
            finish();
            // Cinematic fade out
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        }, 500);
    }
}

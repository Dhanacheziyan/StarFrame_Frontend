package com.example.starframe;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
        getWindow().setStatusBarColor(android.graphics.Color.TRANSPARENT);

        setContentView(R.layout.activity_splash);

        ImageView logo = findViewById(R.id.splash_logo);
        View glowSweep = findViewById(R.id.glow_sweep_view);

        // Initial state
        logo.setScaleX(0.5f);
        logo.setScaleY(0.5f);
        logo.setAlpha(0f);

        // 1. Logo scale and fade in animation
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
                startGlowSweep(glowSweep);
            }
        });

        logoAnimation.start();
    }

    private void startGlowSweep(final View glowSweep) {
        glowSweep.setVisibility(View.VISIBLE);
        
        // Get container width for translation
        View container = findViewById(R.id.logo_container);
        int containerWidth = container.getWidth();
        int glowWidth = glowSweep.getWidth();

        // Start from left side (-glowWidth) to right side (containerWidth)
        ObjectAnimator sweep = ObjectAnimator.ofFloat(glowSweep, "translationX", -glowWidth, containerWidth);
        sweep.setDuration(1500);
        sweep.setInterpolator(new LinearInterpolator());
        
        sweep.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                // 3. Move to next activity
                navigateToMain();
            }
        });

        sweep.start();
    }

    private void navigateToMain() {
        Intent intent = new Intent(SplashActivity.this, CinematicOnboardingActivity.class);
        startActivity(intent);
        finish();
        // Custom transition for cinematic feel
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}

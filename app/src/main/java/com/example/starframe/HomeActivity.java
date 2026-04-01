package com.example.starframe;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationBarView;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // UI Elements
        FloatingActionButton btnAiAssistant = findViewById(R.id.btn_ai_assistant);
        MaterialCardView cardLearning = findViewById(R.id.card_learning);
        MaterialCardView cardTalents = findViewById(R.id.card_talents);
        MaterialCardView cardProfessionals = findViewById(R.id.card_professionals);
        BottomNavigationView bottomNavigation = findViewById(R.id.bottom_navigation);
        ImageView profileImage = findViewById(R.id.profile_image);

        // Set Home as selected
        bottomNavigation.setSelectedItemId(R.id.nav_home);

        // Profile Image Click - Go to Edit Profile
        profileImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomeActivity.this, EditProfileActivity.class));
            }
        });

        // AI Assistant FAB Click
        btnAiAssistant.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomeActivity.this, AiAssistantActivity.class));
            }
        });

        // Card Clicks
        cardLearning.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomeActivity.this, LearningActivity.class));
            }
        });

        cardTalents.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomeActivity.this, MyTalentsActivity.class));
            }
        });

        cardProfessionals.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomeActivity.this, ProfessionalsActivity.class));
            }
        });

        // Bottom Navigation handling
        bottomNavigation.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_home) {
                    return true;
                } else if (itemId == R.id.nav_learning) {
                    startActivity(new Intent(HomeActivity.this, LearningActivity.class));
                    return true;
                } else if (itemId == R.id.nav_professionals) {
                    startActivity(new Intent(HomeActivity.this, ProfessionalsActivity.class));
                    return true;
                } else if (itemId == R.id.nav_talents) {
                    startActivity(new Intent(HomeActivity.this, MyTalentsActivity.class));
                    return true;
                } else if (itemId == R.id.nav_settings) {
                    startActivity(new Intent(HomeActivity.this, SettingsActivity.class));
                    return true;
                }
                return false;
            }
        });
    }
}

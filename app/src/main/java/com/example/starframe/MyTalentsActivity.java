package com.example.starframe;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageButton;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationBarView;

public class MyTalentsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_talents);

        ImageButton backButton = findViewById(R.id.back_button);
        BottomNavigationView bottomNavigation = findViewById(R.id.bottom_navigation);
        View uploadButton = findViewById(R.id.upload_work_button);
        FloatingActionButton btnAiAssistant = findViewById(R.id.btn_ai_assistant);

        bottomNavigation.setSelectedItemId(R.id.nav_talents);

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        btnAiAssistant.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MyTalentsActivity.this, AiAssistantActivity.class));
            }
        });

        uploadButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Allow navigating to UploadDetailsActivity regardless of subscription
                // The limit check will happen when selecting media
                startActivity(new Intent(MyTalentsActivity.this, UploadDetailsActivity.class));
            }
        });

        bottomNavigation.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_home) {
                    startActivity(new Intent(MyTalentsActivity.this, HomeActivity.class));
                    return true;
                } else if (itemId == R.id.nav_learning) {
                    startActivity(new Intent(MyTalentsActivity.this, LearningActivity.class));
                    return true;
                } else if (itemId == R.id.nav_professionals) {
                    startActivity(new Intent(MyTalentsActivity.this, ProfessionalsActivity.class));
                    return true;
                } else if (itemId == R.id.nav_talents) {
                    return true;
                } else if (itemId == R.id.nav_settings) {
                    startActivity(new Intent(MyTalentsActivity.this, SettingsActivity.class));
                    return true;
                }
                return false;
            }
        });
    }
}

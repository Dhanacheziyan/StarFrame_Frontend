package com.example.starframe;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationBarView;

public class LearningActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_learning);

        BottomNavigationView bottomNavigation = findViewById(R.id.bottom_navigation);
        FloatingActionButton btnAiAssistant = findViewById(R.id.btn_ai_assistant);

        bottomNavigation.setSelectedItemId(R.id.nav_learning);

        btnAiAssistant.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LearningActivity.this, AiAssistantActivity.class));
            }
        });

        bottomNavigation.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_home) {
                    startActivity(new Intent(LearningActivity.this, HomeActivity.class));
                    return true;
                } else if (itemId == R.id.nav_learning) {
                    return true;
                } else if (itemId == R.id.nav_professionals) {
                    startActivity(new Intent(LearningActivity.this, ProfessionalsActivity.class));
                    return true;
                } else if (itemId == R.id.nav_talents) {
                    startActivity(new Intent(LearningActivity.this, MyTalentsActivity.class));
                    return true;
                } else if (itemId == R.id.nav_settings) {
                    startActivity(new Intent(LearningActivity.this, SettingsActivity.class));
                    return true;
                }
                return false;
            }
        });
    }
}

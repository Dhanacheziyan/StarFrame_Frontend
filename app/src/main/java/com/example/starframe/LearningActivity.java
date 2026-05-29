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
import com.google.android.material.card.MaterialCardView;

public class LearningActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Edge-to-edge for all phones
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
        getWindow().setStatusBarColor(android.graphics.Color.TRANSPARENT);

        setContentView(R.layout.activity_learning);

        BottomNavigationView bottomNavigation = findViewById(R.id.bottom_navigation);
        FloatingActionButton btnAiAssistant = findViewById(R.id.btn_ai_assistant);
        MaterialCardView cardCinematography = findViewById(R.id.card_cinematography);
        MaterialCardView cardDirection = findViewById(R.id.card_direction);
        MaterialCardView cardScript = findViewById(R.id.card_script);
        MaterialCardView cardEditing = findViewById(R.id.card_editing);
        MaterialCardView cardMaterials = findViewById(R.id.card_materials);
        ImageButton btnBack = findViewById(R.id.btn_back);

        bottomNavigation.setSelectedItemId(R.id.nav_learning);

        if (btnBack != null) {
            btnBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });
        }

        btnAiAssistant.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LearningActivity.this, AiAssistantActivity.class));
            }
        });

        if (cardCinematography != null) {
            cardCinematography.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(LearningActivity.this, VideoListActivity.class);
                    intent.putExtra("category", "Cinematography");
                    startActivity(intent);
                }
            });
        }

        if (cardDirection != null) {
            cardDirection.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(LearningActivity.this, VideoListActivity.class);
                    intent.putExtra("category", "Direction");
                    startActivity(intent);
                }
            });
        }

        if (cardScript != null) {
            cardScript.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(LearningActivity.this, VideoListActivity.class);
                    intent.putExtra("category", "Script Writing");
                    startActivity(intent);
                }
            });
        }

        if (cardEditing != null) {
            cardEditing.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(LearningActivity.this, VideoListActivity.class);
                    intent.putExtra("category", "Editing");
                    startActivity(intent);
                }
            });
        }

        if (cardMaterials != null) {
            cardMaterials.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    startActivity(new Intent(LearningActivity.this, LearningMaterialsActivity.class));
                }
            });
        }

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

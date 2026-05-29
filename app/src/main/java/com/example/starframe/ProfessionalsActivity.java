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

public class ProfessionalsActivity extends AppCompatActivity {
    private java.util.List<Professional> allProfs;
    private ProfessionalAdapter mainAdapter;
    private android.widget.TextView[] chips;
    private int selectedChipIndex = 0;
    private String currentSearchQuery = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Edge-to-edge
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
        getWindow().setStatusBarColor(android.graphics.Color.TRANSPARENT);

        setContentView(R.layout.activity_professionals);

        // Apply Window Insets for dynamic top padding
        View headerContent = findViewById(R.id.header_content);
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            androidx.core.graphics.Insets statusInsets = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.statusBars());
            headerContent.setPadding(headerContent.getPaddingLeft(), statusInsets.top + 24, headerContent.getPaddingRight(), headerContent.getPaddingBottom());
            return insets;
        });

        BottomNavigationView bottomNavigation = findViewById(R.id.bottom_navigation);
        FloatingActionButton btnAiAssistant = findViewById(R.id.btn_ai_assistant);

        bottomNavigation.setSelectedItemId(R.id.nav_professionals);

        // Initialize Recyclers
        findViewById(R.id.back_button).setOnClickListener(v -> finish());
        androidx.recyclerview.widget.RecyclerView aiRecycler = findViewById(R.id.ai_reco_recycler);
        androidx.recyclerview.widget.RecyclerView profRecycler = findViewById(R.id.professionals_recycler);

        java.util.List<Professional> aiPicks = new java.util.ArrayList<>();
        aiPicks.add(new Professional("vijay", "Director", 4.9f, 1540, R.drawable.professional, true, true, false, 18, 920000));
        aiPicks.add(new Professional("ashwin", "Music Director", 5.0f, 2100, R.drawable.img_sound, true, true, false, 45, 1200000));
        aiPicks.add(new Professional("pranav", "Cinematographer", 4.8f, 850, R.drawable.img_dop, true, true, true, 32, 450000));

        allProfs = new java.util.ArrayList<>();
        allProfs.add(new Professional("sriram", "Music Composer", 4.7f, 620, R.drawable.img_sound, true, true, true, 28, 540000));
        allProfs.add(new Professional("dhanush", "DOP", 4.6f, 430, R.drawable.img_dop, true, true, false, 15, 230000));
        allProfs.add(new Professional("narendran", "Editor", 4.5f, 310, R.drawable.curator, true, true, false, 60, 180000));
        allProfs.add(new Professional("krishna", "Actor", 4.9f, 3200, R.drawable.img_cast, true, true, false, 100, 5000000));
        allProfs.add(new Professional("madesh", "Director", 5.0f, 1800, R.drawable.professional, true, true, true, 12, 850000));
        allProfs.add(new Professional("muthu", "Director", 4.8f, 950, R.drawable.professional, true, true, true, 8, 420000));
        
        // Example of an unverified professional
        allProfs.add(new Professional("cheziyan", "Junior Editor", 4.2f, 45, R.drawable.curator, true, false, false, 5, 1200));
        allProfs.add(new Professional("rohith", "Gaffer", 4.0f, 28, R.drawable.img_art, true, false, false, 3, 850));

        aiRecycler.setAdapter(new ProfessionalAdapter(aiPicks, true));
        profRecycler.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        mainAdapter = new ProfessionalAdapter(new java.util.ArrayList<>(allProfs), false);
        profRecycler.setAdapter(mainAdapter);

        // Bind Search Input TextWatcher
        android.widget.EditText searchInput = findViewById(R.id.search_input);
        if (searchInput != null) {
            searchInput.addTextChangedListener(new android.text.TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    currentSearchQuery = s.toString().trim();
                    applyFilters();
                }

                @Override
                public void afterTextChanged(android.text.Editable s) {}
            });
        }

        // Initialize Chips
        chips = new android.widget.TextView[]{
                findViewById(R.id.chip_all),
                findViewById(R.id.chip_directors),
                findViewById(R.id.chip_actors),
                findViewById(R.id.chip_dops)
        };

        for (int i = 0; i < chips.length; i++) {
            final int index = i;
            chips[i].setOnClickListener(v -> handleChipSelection(index));
        }

        findViewById(R.id.btn_view_all_ai).setOnClickListener(v -> {
            android.widget.Toast.makeText(this, "Opening full CineAI Recommendations...", android.widget.Toast.LENGTH_SHORT).show();
        });

        btnAiAssistant.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ProfessionalsActivity.this, AiAssistantActivity.class));
            }
        });

        bottomNavigation.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_home) {
                    startActivity(new Intent(ProfessionalsActivity.this, HomeActivity.class));
                    return true;
                } else if (itemId == R.id.nav_learning) {
                    startActivity(new Intent(ProfessionalsActivity.this, LearningActivity.class));
                    return true;
                } else if (itemId == R.id.nav_professionals) {
                    return true;
                } else if (itemId == R.id.nav_talents) {
                    startActivity(new Intent(ProfessionalsActivity.this, MyTalentsActivity.class));
                    return true;
                } else if (itemId == R.id.nav_settings) {
                    startActivity(new Intent(ProfessionalsActivity.this, SettingsActivity.class));
                    return true;
                }
                return false;
            }
        });
    }

    private void handleChipSelection(int index) {
        selectedChipIndex = index;
        
        // Update UI
        for (int i = 0; i < chips.length; i++) {
            if (i == index) {
                chips[i].setBackgroundResource(R.drawable.bg_chip_selected);
                chips[i].setBackgroundTintList(null); // Clear tint to show gradient
                chips[i].setTextColor(getResources().getColor(R.color.white));
                chips[i].setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
            } else {
                chips[i].setBackgroundResource(R.drawable.tag_background);
                chips[i].setBackgroundTintList(android.content.res.ColorStateList.valueOf(getResources().getColor(R.color.white)));
                chips[i].setTextColor(getResources().getColor(R.color.charcoal_dark));
                chips[i].setTypeface(android.graphics.Typeface.DEFAULT);
            }
        }
        applyFilters();
    }

    private void applyFilters() {
        String filter = chips[selectedChipIndex].getText().toString();
        java.util.List<Professional> filteredList = new java.util.ArrayList<>();
        
        for (Professional p : allProfs) {
            // 1. Chip Check
            boolean matchesChip = false;
            if (filter.equals("All")) {
                matchesChip = true;
            } else {
                String roleFilter = filter;
                if (filter.endsWith("s")) {
                    roleFilter = filter.substring(0, filter.length() - 1); // "Directors" -> "Director"
                }
                if (filter.equals("DOPs")) roleFilter = "DOP";
                
                if (p.getRole().toLowerCase().contains(roleFilter.toLowerCase())) {
                    matchesChip = true;
                }
            }
            
            // 2. Search Text Check
            boolean matchesSearch = false;
            if (currentSearchQuery.isEmpty()) {
                matchesSearch = true;
            } else {
                String q = currentSearchQuery.toLowerCase();
                if (p.getName().toLowerCase().contains(q) || p.getRole().toLowerCase().contains(q)) {
                    matchesSearch = true;
                }
            }
            
            if (matchesChip && matchesSearch) {
                filteredList.add(p);
            }
        }
        mainAdapter.setProfessionals(filteredList);
    }
}

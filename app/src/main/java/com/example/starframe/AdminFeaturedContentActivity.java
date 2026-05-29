package com.example.starframe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;

public class AdminFeaturedContentActivity extends AppCompatActivity {

    private RecyclerView rvFeaturedItems;
    private MaterialButton btnSave;
    private ImageButton backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_featured_content);

        backButton = findViewById(R.id.back_button);
        rvFeaturedItems = findViewById(R.id.rv_featured_items);
        btnSave = findViewById(R.id.btn_save_featured);

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        // AI Assistant Button
        findViewById(R.id.btn_ai_assistant).setOnClickListener(v -> 
            startActivity(new Intent(this, AiAssistantActivity.class)));

        rvFeaturedItems.setLayoutManager(new LinearLayoutManager(this));
        // Note: You will need an adapter and a data source to populate this list.
        // For now, it's a placeholder for the design.

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(AdminFeaturedContentActivity.this, "Featured content updated!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}

package com.example.starframe;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class LearningMaterialsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_learning_materials);

        ImageButton btnBack = findViewById(R.id.btn_back);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        RecyclerView rvMaterials = findViewById(R.id.rv_materials);
        rvMaterials.setLayoutManager(new LinearLayoutManager(this));

        List<LearningMaterial> materials = new ArrayList<>();
        
        // New Guides from User
        materials.add(new LearningMaterial("Film Directing Fundamentals Guide.pdf", "Direction", "12.5 MB", "#", MaterialContent.DIRECTING_FUNDAMENTALS_GUIDE));
        materials.add(new LearningMaterial("Director's Shot List Template.pdf", "Direction", "8.2 MB", "#", MaterialContent.SHOT_LIST_GUIDE));
        
        // Script Writing Materials
        materials.add(new LearningMaterial("Screenplay Formatting Guide.pdf", "Script Writing", "15.4 MB", "#", MaterialContent.SCREENPLAY_FORMATTING_GUIDE));
        materials.add(new LearningMaterial("Story Arc & Character Development.pdf", "Script Writing", "11.2 MB", "#", MaterialContent.STORY_ARC_GUIDE));
        
        // Cinematography Materials
        materials.add(new LearningMaterial("Cinematography Masterclass Notes.pdf", "Cinematography", "18.6 MB", "#", MaterialContent.CINEMATOGRAPHY_GUIDE));
        materials.add(new LearningMaterial("Lighting Setup Diagrams.pdf", "Cinematography", "14.2 MB", "#", MaterialContent.LIGHTING_GUIDE));
        
        // Editing Materials
        materials.add(new LearningMaterial("The Art of Video Editing.pdf", "Editing", "16.8 MB", "#", MaterialContent.EDITING_GUIDE));
        materials.add(new LearningMaterial("Adobe Premiere Pro Shortcuts.pdf", "Editing", "12.2 MB", "#", MaterialContent.PREMIERE_SHORTCUTS_GUIDE));

        MaterialsAdapter adapter = new MaterialsAdapter(materials, material -> {
            if (material.getContent() != null && !material.getContent().isEmpty()) {
                MaterialPdfGenerator.generateAndSavePdf(this, material.getName(), material.getContent());
            } else {
                Toast.makeText(this, "Downloading " + material.getName() + "...", Toast.LENGTH_SHORT).show();
            }
        });
        
        rvMaterials.setAdapter(adapter);
    }
}

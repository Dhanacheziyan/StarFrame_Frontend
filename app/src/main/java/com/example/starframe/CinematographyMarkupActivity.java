package com.example.starframe;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CinematographyMarkupActivity extends AppCompatActivity {

    private View gridOverlay, lightingOverlay, vDimmer;
    private Button btnToggleGrid, btnToggleLighting, btnQuiz;
    private TextView tvTitle, tvDescription;
    private VideoLesson lesson;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Edge-to-edge
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
        getWindow().setStatusBarColor(Color.TRANSPARENT);

        setContentView(R.layout.activity_cinematography_markup);

        lesson = getIntent().getParcelableExtra("video_lesson");

        // Top Header margin handling
        View header = findViewById(R.id.header_container);
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            androidx.core.graphics.Insets statusInsets = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.statusBars());
            header.setPadding(header.getPaddingLeft(), statusInsets.top, header.getPaddingRight(), header.getPaddingBottom());
            return insets;
        });

        // Initialize views
        ImageButton btnBack = findViewById(R.id.btn_back);
        gridOverlay = findViewById(R.id.grid_overlay);
        lightingOverlay = findViewById(R.id.lighting_overlay);
        vDimmer = findViewById(R.id.v_dimmer);

        btnToggleGrid = findViewById(R.id.btn_toggle_grid);
        btnToggleLighting = findViewById(R.id.btn_toggle_lighting);
        btnQuiz = findViewById(R.id.btn_quiz);

        tvTitle = findViewById(R.id.tv_title);
        tvDescription = findViewById(R.id.tv_description);

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        // Toggle Grid Composition
        btnToggleGrid.setOnClickListener(v -> {
            boolean active = (gridOverlay.getVisibility() == View.VISIBLE);
            if (active) {
                // Deactivate
                gridOverlay.setVisibility(View.GONE);
                resetButton(btnToggleGrid);
                resetDescription();
            } else {
                // Activate Grid, turn off Lighting
                gridOverlay.setVisibility(View.VISIBLE);
                lightingOverlay.setVisibility(View.GONE);
                vDimmer.setVisibility(View.GONE);

                highlightButton(btnToggleGrid, "#00E5FF");
                resetButton(btnToggleLighting);

                tvTitle.setText("Rule of Thirds Grid");
                tvDescription.setText("The scene is aligned along the gridlines. Notice how the actor's eyes rest precisely on the upper-right intersection. Placing key subjects along these lines or intersections naturally guides the audience's focus and creates a balanced, professional shot.");
            }
        });

        // Toggle Lighting Setup
        btnToggleLighting.setOnClickListener(v -> {
            boolean active = (lightingOverlay.getVisibility() == View.VISIBLE);
            if (active) {
                // Deactivate
                lightingOverlay.setVisibility(View.GONE);
                vDimmer.setVisibility(View.GONE);
                resetButton(btnToggleLighting);
                resetDescription();
            } else {
                // Activate Lighting, turn off Grid
                lightingOverlay.setVisibility(View.VISIBLE);
                vDimmer.setVisibility(View.VISIBLE);
                gridOverlay.setVisibility(View.GONE);

                highlightButton(btnToggleLighting, "#E040FB");
                resetButton(btnToggleGrid);

                tvTitle.setText("3-Point Lighting Vector Setup");
                tvDescription.setText("Three key light sources define the depth in this frame:\n\n1. Key Light: Casts primary exposure from the side, emphasizing textures.\n2. Fill Light: Placed opposite the key light at a lower level to soften harsh shadows.\n3. Rim/Back Light: Placed behind the subject to create a glowing border, separating the actor from the dark background.");
            }
        });

        // Setup Quiz Navigation
        btnQuiz.setOnClickListener(v -> {
            Intent intent = new Intent(CinematographyMarkupActivity.this, QuizActivity.class);
            VideoLesson cineQuizLesson = new VideoLesson(
                    1,
                    "Cinematography Basics Quiz",
                    "", "",
                    "Interactive Cinematography Quiz",
                    "",
                    generateCineQuestions()
            );
            intent.putExtra("video_lesson", cineQuizLesson);
            intent.putExtra("category", "Cinematography");
            startActivity(intent);
            finish();
        });
    }

    private void highlightButton(Button btn, String colorHex) {
        btn.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(colorHex)));
        btn.setTextColor(Color.parseColor("#121212"));
    }

    private void resetButton(Button btn) {
        btn.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#2A2A2A")));
        btn.setTextColor(Color.WHITE);
    }

    private void resetDescription() {
        tvTitle.setText("Cinematography Analysis");
        tvDescription.setText("Toggle between 'Composition Grid' and 'Lighting Vectors' buttons above. Read the cinematic strategies applied in this professional still frame.");
    }

    private List<QuizQuestion> generateCineQuestions() {
        List<QuizQuestion> questions = new ArrayList<>();
        questions.add(new QuizQuestion(
                "What is the main purpose of a Fill Light?",
                Arrays.asList("To create hard shadows", "To soften the shadows created by the Key Light", "To illuminate the camera crew", "To create a glowing halo"),
                1
        ));
        questions.add(new QuizQuestion(
                "According to the Rule of Thirds, where should the key subjects be placed?",
                Arrays.asList("Always in the dead center", "Along the gridlines or intersections", "Only at the bottom edge", "Completely out of frame"),
                1
        ));
        questions.add(new QuizQuestion(
                "Which light source separates the subject from the background?",
                Arrays.asList("Key Light", "Fill Light", "Rim / Back Light", "Ambient Light"),
                2
        ));
        questions.add(new QuizQuestion(
                "What kind of lighting setup creates high contrast with deep shadows (often used in Thrillers/Noir)?",
                Arrays.asList("High-Key Lighting", "Low-Key Lighting", "Flat Lighting", "Natural Lighting"),
                1
        ));
        questions.add(new QuizQuestion(
                "The relationship between width and height of the film frame is called what?",
                Arrays.asList("Resolution", "Contrast Ratio", "Aspect Ratio", "Aperture Size"),
                2
        ));
        return questions;
    }
}

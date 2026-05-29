package com.example.starframe;

import android.content.Intent;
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

public class ScreenplayDecoderActivity extends AppCompatActivity {

    private TextView tvSlugline, tvAction1, tvCharacter, tvParenthetical, tvDialogue, tvAction2;
    private TextView tvElementTitle, tvElementDescription;
    private Button btnAction;
    private View activeSelection = null;
    private VideoLesson lesson;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Edge-to-edge design
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
        getWindow().setStatusBarColor(Color.TRANSPARENT);

        setContentView(R.layout.activity_screenplay_decoder);

        lesson = getIntent().getParcelableExtra("video_lesson");

        // Padding adjustment for status bar
        View header = findViewById(R.id.header_container);
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            androidx.core.graphics.Insets statusInsets = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.statusBars());
            header.setPadding(header.getPaddingLeft(), statusInsets.top, header.getPaddingRight(), header.getPaddingBottom());
            return insets;
        });

        // Initialize views
        ImageButton btnBack = findViewById(R.id.btn_back);
        tvSlugline = findViewById(R.id.tv_slugline);
        tvAction1 = findViewById(R.id.tv_action1);
        tvCharacter = findViewById(R.id.tv_character);
        tvParenthetical = findViewById(R.id.tv_parenthetical);
        tvDialogue = findViewById(R.id.tv_dialogue);
        tvAction2 = findViewById(R.id.tv_action2);

        tvElementTitle = findViewById(R.id.tv_element_title);
        tvElementDescription = findViewById(R.id.tv_element_description);
        btnAction = findViewById(R.id.btn_action);

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        // Click listeners for formatting items
        tvSlugline.setOnClickListener(v -> highlightElement(tvSlugline, 
                "Slugline (Scene Heading)",
                "Margin: Left: 1.5 in, Right: 1.0 in.\n\nDescription: Tells the production team where and when the scene takes place. It ALWAYS contains three parts:\n1. INT. or EXT. (Interior or Exterior)\n2. LOCATION (e.g., WRITING STUDIO)\n3. TIME (e.g., NIGHT, DAY, DUSK).\n\nIt is always written in ALL CAPS."));

        tvAction1.setOnClickListener(v -> highlightElement(tvAction1,
                "Action Line (Scene Description)",
                "Margin: Left: 1.5 in, Right: 1.0 in.\n\nDescription: Describes what the audience sees and hears. It is written in the present tense (e.g., 'paces', 'stares').\n\nTips: Avoid writing character thoughts. Only describe actions that can actually be captured by a camera."));

        tvCharacter.setOnClickListener(v -> highlightElement(tvCharacter,
                "Character Name",
                "Margin: Indented 3.7 inches from the left.\n\nDescription: Indicates who is speaking. It must be written in ALL CAPS and positioned above the corresponding dialogue."));

        tvParenthetical.setOnClickListener(v -> highlightElement(tvParenthetical,
                "Parenthetical (Action Direction)",
                "Margin: Indented 3.1 inches from the left.\n\nDescription: Provides brief instructions to the actor on how to deliver a line or a small action to do while speaking. It must always be enclosed in parentheses. Use them sparingly!"));

        tvDialogue.setOnClickListener(v -> highlightElement(tvDialogue,
                "Dialogue",
                "Margin: Indented 2.5 inches from the left.\n\nDescription: The actual words spoken by the character. Keep it natural and punchy. Proper margins make dialogue narrow and centered on the screenplay page."));

        tvAction2.setOnClickListener(v -> highlightElement(tvAction2,
                "Action Line (Scene Description)",
                "Margin: Left: 1.5 in, Right: 1.0 in.\n\nDescription: Moves the narrative forward by depicting dynamic screen movements. Written in clear, concise visual blocks."));

        // Set up Quiz navigation
        btnAction.setOnClickListener(v -> {
            Intent intent = new Intent(ScreenplayDecoderActivity.this, QuizActivity.class);
            // Construct a specialized Screenplay Quiz
            VideoLesson scriptQuizLesson = new VideoLesson(
                    207,
                    "Screenplay Formatting Quiz",
                    "", "",
                    "Interactive Script Quiz",
                    "",
                    generateScriptQuestions()
            );
            intent.putExtra("video_lesson", scriptQuizLesson);
            intent.putExtra("category", "Script Writing");
            startActivity(intent);
            finish();
        });
    }

    private void highlightElement(View target, String title, String description) {
        if (activeSelection != null) {
            activeSelection.setBackgroundColor(Color.TRANSPARENT);
        }
        activeSelection = target;
        // Highlight element with a light cyan tint background
        target.setBackgroundColor(Color.parseColor("#E0F7FA"));
        
        tvElementTitle.setText(title);
        tvElementDescription.setText(description);
    }

    private List<QuizQuestion> generateScriptQuestions() {
        List<QuizQuestion> questions = new ArrayList<>();
        questions.add(new QuizQuestion(
                "Which font is the industry standard for screenplays?",
                Arrays.asList("Arial", "Times New Roman", "Courier 12pt", "Helvetica"),
                2
        ));
        questions.add(new QuizQuestion(
                "What does 'INT.' stand for in a slugline?",
                Arrays.asList("Interactive", "Interior (Indoors)", "Intensity", "Interval"),
                1
        ));
        questions.add(new QuizQuestion(
                "How are character names written when positioned above dialogue?",
                Arrays.asList("Lowercase", "Italicized", "Bold only", "ALL CAPS"),
                3
        ));
        questions.add(new QuizQuestion(
                "What is the purpose of a Parenthetical?",
                Arrays.asList("To describe the weather", "To tell the actor how to speak the line", "To write a footnote", "To introduce a new character"),
                1
        ));
        questions.add(new QuizQuestion(
                "Action lines should be written in which tense?",
                Arrays.asList("Past tense", "Present tense", "Future tense", "Conditional tense"),
                1
        ));
        return questions;
    }
}

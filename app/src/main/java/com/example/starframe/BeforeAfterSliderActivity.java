package com.example.starframe;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BeforeAfterSliderActivity extends AppCompatActivity {

    private View sliderParent, beforeContainer, sliderHandle;
    private ImageView ivBefore;
    private TextView tvTitle, tvDescription;
    private Button btnQuiz;
    private int parentWidth = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Edge-to-edge
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
        getWindow().setStatusBarColor(Color.TRANSPARENT);

        setContentView(R.layout.activity_before_after_slider);

        // Header margin handling
        View header = findViewById(R.id.header_container);
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            androidx.core.graphics.Insets statusInsets = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.statusBars());
            header.setPadding(header.getPaddingLeft(), statusInsets.top, header.getPaddingRight(), header.getPaddingBottom());
            return insets;
        });

        // Initialize views
        ImageButton btnBack = findViewById(R.id.btn_back);
        sliderParent = findViewById(R.id.slider_parent);
        beforeContainer = findViewById(R.id.before_container);
        sliderHandle = findViewById(R.id.slider_handle);
        ivBefore = findViewById(R.id.iv_before);

        tvTitle = findViewById(R.id.tv_title);
        tvDescription = findViewById(R.id.tv_description);
        btnQuiz = findViewById(R.id.btn_quiz);

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        // Apply RAW Log Color Filter programmatically (desaturate and lower contrast)
        ColorMatrix matrix = new ColorMatrix();
        matrix.setSaturation(0.15f); // 15% saturation to look flat
        float[] colorScale = {
            0.8f, 0, 0, 0, 30, // red
            0, 0.8f, 0, 0, 30, // green
            0, 0, 0.8f, 0, 30, // blue
            0, 0, 0, 1.0f, 0   // alpha
        };
        matrix.postConcat(new ColorMatrix(colorScale));
        ivBefore.setColorFilter(new ColorMatrixColorFilter(matrix));
        ivBefore.setAlpha(0.75f); // Lower contrast look

        // Lock image view width to full parent width once layout occurs
        sliderParent.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            @Override
            public void onLayoutChange(View v, int left, int top, int right, int bottom,
                                       int oldLeft, int oldTop, int oldRight, int oldBottom) {
                parentWidth = right - left;
                if (parentWidth > 0) {
                    // Set ivBefore width to a fixed layout size to prevent it from scaling when container shrinks
                    ViewGroup.LayoutParams beforeImageParams = ivBefore.getLayoutParams();
                    beforeImageParams.width = parentWidth;
                    ivBefore.setLayoutParams(beforeImageParams);

                    // Position slider and container to center initially (50%)
                    updateSliderPosition(parentWidth / 2f);

                    // Remove listener to prevent looping
                    sliderParent.removeOnLayoutChangeListener(this);
                }
            }
        });

        // Handle Touch dragging on the parent layout
        sliderParent.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                if (parentWidth <= 0) return false;

                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                    case MotionEvent.ACTION_MOVE:
                        float touchX = event.getX();
                        // Clamp bounds
                        if (touchX < 0) touchX = 0;
                        if (touchX > parentWidth) touchX = parentWidth;

                        updateSliderPosition(touchX);
                        return true;
                }
                return false;
            }
        });

        // Setup Quiz navigation
        btnQuiz.setOnClickListener(v -> {
            Intent intent = new Intent(BeforeAfterSliderActivity.this, QuizActivity.class);
            VideoLesson editQuizLesson = new VideoLesson(
                    306,
                    "Video Editing & Grading Quiz",
                    "", "",
                    "Interactive Editing Quiz",
                    "",
                    generateEditingQuestions()
            );
            intent.putExtra("video_lesson", editQuizLesson);
            intent.putExtra("category", "Editing");
            startActivity(intent);
            finish();
        });
    }

    private void updateSliderPosition(float x) {
        // Adjust width of top container to crop the RAW image
        ViewGroup.LayoutParams containerParams = beforeContainer.getLayoutParams();
        containerParams.width = (int) x;
        beforeContainer.setLayoutParams(containerParams);

        // Center handle on the cut line
        sliderHandle.setX(x - (sliderHandle.getWidth() / 2f));
    }

    private List<QuizQuestion> generateEditingQuestions() {
        List<QuizQuestion> questions = new ArrayList<>();
        questions.add(new QuizQuestion(
                "Why is RAW camera footage desaturated and low contrast (flat)?",
                Arrays.asList("Because the camera is cheap", "To preserve the maximum dynamic range of shadows and highlights", "To save storage space on memory cards", "To make it easier to edit sound"),
                1
        ));
        questions.add(new QuizQuestion(
                "What is 'Color Correction'?",
                Arrays.asList("Creating a stylized look", "Adjusting levels to make colors look natural and balanced", "Adding special effects to frames", "Replacing background screens"),
                1
        ));
        questions.add(new QuizQuestion(
                "Which edit cut hides itself by transitioning on physical movement?",
                Arrays.asList("Jump Cut", "Cut on Action", "L-Cut", "Cross-Dissolve"),
                1
        ));
        questions.add(new QuizQuestion(
                "What is an 'L-Cut' in editing?",
                Arrays.asList("A cut shaped like an L", "When the audio from scene A continues into scene B", "A low-resolution draft render", "A fast camera zoom cut"),
                1
        ));
        questions.add(new QuizQuestion(
                "Which stage of editing involves establishing the basic sequence of the film?",
                Arrays.asList("Rough Cut", "Fine Cut", "Color Grading", "Sound Mix"),
                0
        ));
        return questions;
    }
}

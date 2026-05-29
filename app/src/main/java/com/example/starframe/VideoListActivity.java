package com.example.starframe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class VideoListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_list);
        
        // Edge-to-edge
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
        getWindow().setStatusBarColor(android.graphics.Color.TRANSPARENT);

        String categoryRaw = getIntent().getStringExtra("category");
        final String category = (categoryRaw != null) ? categoryRaw : "Lessons";

        // Insets handling for header
        android.view.View header = findViewById(R.id.header_container);
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            androidx.core.graphics.Insets statusInsets = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.statusBars());
            header.setPadding(header.getPaddingLeft(), statusInsets.top, header.getPaddingRight(), header.getPaddingBottom());
            return insets;
        });

        ImageButton btnBack = findViewById(R.id.btn_back);
        TextView tvHeader = findViewById(R.id.tvHeader);
        
        tvHeader.setText(category);

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        // Initialize Fragments
        LearningFragment learningFragment = LearningFragment.newInstance(category);
        CertificateFragment certificateFragment = CertificateFragment.newInstance(category);

        // Set default fragment
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.content_container, learningFragment)
                .commit();

        // Tab Navigation Logic
        View tabLessons = findViewById(R.id.tab_lessons);
        View tabCertificate = findViewById(R.id.tab_certificate);
        TextView tvTabLessons = findViewById(R.id.tvTabLessons);
        TextView tvTabCertificate = findViewById(R.id.tvTabCertificate);
        View indicatorLessons = findViewById(R.id.indicator_lessons);
        View indicatorCertificate = findViewById(R.id.indicator_certificate);

        tabLessons.setOnClickListener(v -> {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.content_container, learningFragment)
                    .commit();
            
            // UI Updates for tabs
            tvTabLessons.setTextColor(getResources().getColor(R.color.starframe_blue));
            tvTabLessons.setTypeface(null, android.graphics.Typeface.BOLD);
            indicatorLessons.setVisibility(View.VISIBLE);
            
            tvTabCertificate.setTextColor(getResources().getColor(R.color.text_secondary));
            tvTabCertificate.setTypeface(null, android.graphics.Typeface.NORMAL);
            indicatorCertificate.setVisibility(View.INVISIBLE);
        });

        tabCertificate.setOnClickListener(v -> {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.content_container, certificateFragment)
                    .commit();

            // UI Updates for tabs
            tvTabCertificate.setTextColor(getResources().getColor(R.color.starframe_blue));
            tvTabCertificate.setTypeface(null, android.graphics.Typeface.BOLD);
            indicatorCertificate.setVisibility(View.VISIBLE);

            tvTabLessons.setTextColor(getResources().getColor(R.color.text_secondary));
            tvTabLessons.setTypeface(null, android.graphics.Typeface.NORMAL);
            indicatorLessons.setVisibility(View.INVISIBLE);
        });
    }

    private List<VideoLesson> generateCinematographyLessons() {
        List<VideoLesson> lessons = new ArrayList<>();
        List<QuizQuestion> q = generateSampleQuestions("Cinematography", 25);

        lessons.add(new VideoLesson(1, "Introduction to Cinematography", "k_oYm7_S28M", "7ZVyNjKS90E", "Credits to the original creator for this insightful video.", "", q));
        lessons.add(new VideoLesson(2, "The Rule of Thirds", "7ZVyNjKS90E", "k_oYm7_S28M", "Credits to the original creator for this insightful video.", "", q));
        lessons.add(new VideoLesson(3, "Lighting Basics: 3-Point Lighting", "j_sov3xmgwg", "7yVInS_OAf0", "Credits to the original creator for this insightful video.", "", q));
        lessons.add(new VideoLesson(4, "Camera Angles & Their Meanings", "7yVInS_OAf0", "j_sov3xmgwg", "Credits to the original creator for this insightful video.", "", q));
        lessons.add(new VideoLesson(5, "Understanding Lenses & Focal Length", "m_W_F_v_LzU", "aXgFcNUWqX0", "Credits to the original creator for this insightful video.", "", q));
        lessons.add(new VideoLesson(6, "Color Theory in Film", "aXgFcNUWqX0", "m_W_F_v_LzU", "Credits to the original creator for this insightful video.", "", q));
        lessons.add(new VideoLesson(7, "Movement: Pan, Tilt, and Zoom", "M6S2G6p3I4k", "6-D0V7Z-3j4", "Credits to the original creator for this insightful video.", "", q));
        lessons.add(new VideoLesson(8, "Framing & Composition", "6-D0V7Z-3j4", "M6S2G6p3I4k", "Credits to the original creator for this insightful video.", "", q));
        lessons.add(new VideoLesson(9, "Exposure Triangle for Video", "v0T9S9Lp_h8", "3m6_xN_m8_c", "Credits to the original creator for this insightful video.", "", q));
        lessons.add(new VideoLesson(10, "Advanced Depth of Field", "3m6_xN_m8_c", "v0T9S9Lp_h8", "Credits to the original creator for this insightful video.", "", q));

        return lessons;
    }

    private List<VideoLesson> generateDirectionLessons() {
        List<VideoLesson> lessons = new ArrayList<>();
        
        List<QuizQuestion> qDirector = new ArrayList<>();
        qDirector.add(new QuizQuestion("What is the primary responsibility of a film director?", Arrays.asList("Managing budget", "Creative vision and storytelling", "Operating the camera", "Writing the music"), 1));
        qDirector.add(new QuizQuestion("Who does the director work most closely with to define the look of the film?", Arrays.asList("Catering team", "Cinematographer (DOP)", "Accountant", "Security"), 1));
        qDirector.add(new QuizQuestion("The director's interpretation of the script is known as what?", Arrays.asList("The Executive Order", "The Director's Vision", "The Producer's Plan", "The Script Edit"), 1));
        qDirector.add(new QuizQuestion("Which stage of production involves the director deciding on shot lists and storyboards?", Arrays.asList("Post-production", "Pre-production", "Distribution", "Exhibition"), 1));
        qDirector.add(new QuizQuestion("In the 'Director's Cut', the director has the final say in which process?", Arrays.asList("Casting", "Editing", "Accounting", "Marketing"), 1));
        qDirector.add(new QuizQuestion("What is 'Blocking' in directing?", Arrays.asList("Stopping the film", "Positioning actors and camera", "Deleting scenes", "Ignoring the crew"), 1));
        qDirector.add(new QuizQuestion("A director who is also considered the 'author' of a film is called what?", Arrays.asList("A Writer", "An Auteur", "An Artisan", "A Producer"), 1));
        qDirector.add(new QuizQuestion("Which person is responsible for the daily shooting schedule under the director's guidance?", Arrays.asList("The Gaffer", "The First Assistant Director", "The Lead Actor", "The Grip"), 1));
        qDirector.add(new QuizQuestion("What does 'Continuity' mean in filmmaking?", Arrays.asList("Constant filming", "Consistency between shots", "Long scripts", "Daily reports"), 1));
        qDirector.add(new QuizQuestion("The director's ability to communicate with actors is essential for what?", Arrays.asList("Getting coffee", "Authentic performances", "Saving money", "Buying gear"), 1));
        qDirector.add(new QuizQuestion("A 'Close-up' shot is primarily used to show what?", Arrays.asList("The landscape", "Emotion or detail", "The whole crew", "The sky"), 1));
        qDirector.add(new QuizQuestion("What is a 'Shot List'?", Arrays.asList("A list of actors", "A sequence of planned camera angles", "A shopping list", "A list of crew members"), 1));
        qDirector.add(new QuizQuestion("Why does a director use a 'Master Shot'?", Arrays.asList("To save film", "To capture the entire scene in one take", "To end the day early", "To please the producer"), 1));
        qDirector.add(new QuizQuestion("What is the 'Rule of Thirds' used for?", Arrays.asList("Counting actors", "Framing and composition", "Dividing the budget", "Timing the script"), 1));
        qDirector.add(new QuizQuestion("A 'Tracking Shot' involves what kind of movement?", Arrays.asList("No movement", "Moving the camera alongside the subject", "Zooming in", "Shaking the camera"), 1));
        qDirector.add(new QuizQuestion("What is 'Mise-en-scène'?", Arrays.asList("The lighting only", "Everything placed in front of the camera", "The sound design", "The film festival"), 1));
        qDirector.add(new QuizQuestion("The relationship between the width and height of a film frame is called what?", Arrays.asList("Resolution", "Aspect Ratio", "Contrast", "Saturation"), 1));
        qDirector.add(new QuizQuestion("What is the purpose of a 'Screen Test'?", Arrays.asList("Testing the projector", "Evaluating an actor's appearance on film", "Checking for dust", "Cleaning the camera"), 1));
        qDirector.add(new QuizQuestion("Which department handles the physical environment and props under the director's vision?", Arrays.asList("Electrical", "Production Design", "Sound", "Accounting"), 1));
        qDirector.add(new QuizQuestion("What is 'Post-production'?", Arrays.asList("Setting up the set", "Activities after filming ends", "Writing the script", "Buying the camera"), 1));
        qDirector.add(new QuizQuestion("A 'Storyboard' is most similar to what?", Arrays.asList("A novel", "A comic strip", "A map", "A receipt"), 1));
        qDirector.add(new QuizQuestion("What is the 'Captain of the Ship' metaphor used for?", Arrays.asList("The Captain", "The Director", "The Lead Actor", "The Sound Mixer"), 1));
        qDirector.add(new QuizQuestion("Directing 'Action' scenes requires high coordination with whom?", Arrays.asList("The Caterer", "The Stunt Coordinator", "The Accountant", "The Audience"), 1));
        qDirector.add(new QuizQuestion("What is 'Subtext' in a scene?", Arrays.asList("The subtitles", "The underlying meaning", "The text size", "The extra pages"), 1));
        qDirector.add(new QuizQuestion("Successful directors must be great at what skill?", Arrays.asList("Driving", "Problem-solving", "Cooking", "Singing"), 1));

        List<QuizQuestion> qGeneric = generateSampleQuestions("Direction", 25);

        // Lessons with the provided YouTube links and credits
        String credits = "Credits to the original YouTuber for this valuable educational content.";
        lessons.add(new VideoLesson(101, "The Role of a Film Director", "kDzUx6t09tg", "1n12ME8C0PY", credits, "", qDirector));
        lessons.add(new VideoLesson(102, "Visual Storytelling Basics", "iWQQgZh9EyE", "NfSeElnhBwA", credits, "", qGeneric));
        lessons.add(new VideoLesson(103, "Blocking and Staging Actors", "qInISYUHzXk", "8XQNYucz5ug", credits, "", qGeneric));
        lessons.add(new VideoLesson(104, "Script Analysis", "-3uO0Qqfklo", "Yc-k9W02rBA", credits, "", qGeneric));
        lessons.add(new VideoLesson(105, "The Director's Vision", "SIQmW-p5yQ8", "yYPc4vsWIFY", credits, "", qGeneric));
        lessons.add(new VideoLesson(106, "Communicating with the Crew", "JZZizTnyhfQ", "C42D6PL5NMM", credits, "", qGeneric));
        lessons.add(new VideoLesson(107, "Directing Performances", "roIK9ZrAlQc", "LtMq2ALUCZA", credits, "", qGeneric));
        lessons.add(new VideoLesson(108, "Cinematography Collaboration", "V-MLQz3OHKo", "GMaHMFecpyg", credits, "", qGeneric));
        lessons.add(new VideoLesson(109, "Pacing & Rhythm", "a9reuDw4cnU", "yo0PbbixkBY", credits, "", qGeneric));
        lessons.add(new VideoLesson(110, "Post Production", "qKPHNWEV5_o", "qngkjvOV2TY", credits, "", qGeneric));

        return lessons;
    }

    private List<VideoLesson> generateScriptWritingLessons() {
        List<VideoLesson> lessons = new ArrayList<>();
        List<QuizQuestion> q = generateSampleQuestions("Script Writing", 25);
        String credits = "Credits to the original YouTuber for this valuable educational content.";

        lessons.add(new VideoLesson(201, "Introduction to Scriptwriting", "0SNaOisC2II", "0GkBU78INA8", credits, "", q));
        lessons.add(new VideoLesson(202, "Story Structure & Three-Act Structure", "tvqjp1CxxD8", "SYzEe_GiDfc", credits, "", q));
        lessons.add(new VideoLesson(203, "Character Development", "7bmKc97wDTI", "qdd5lNpZUpo", credits, "", q));
        lessons.add(new VideoLesson(204, "Writing Powerful Dialogues", "thUhPT2CC4A", "dSdrKja6KOw", credits, "", q));
        lessons.add(new VideoLesson(205, "Scene Construction", "3TukzX6R57Y", "I9UzhS0w1R8", credits, "", q));
        lessons.add(new VideoLesson(206, "Conflict & Emotional Drama", "CsfLB79qhCY", "x_uEc4A-1R0", credits, "", q));
        lessons.add(new VideoLesson(207, "Screenplay Formatting", "_2uZ7IabVOM", "c1I65Ogc4Q4", credits, "", q));
        lessons.add(new VideoLesson(208, "Visual Writing Techniques", "YxWVNnwhxDA", "v8NZNu04Vrc", credits, "", q));
        lessons.add(new VideoLesson(209, "Writing Plot Twists", "YHbOVOZWhZM", "7ySXJ0GNhKA", credits, "", q));
        lessons.add(new VideoLesson(210, "Script Rewriting & Polishing", "c0arJdDxOgo", "cw4pPWZKjns", credits, "", q));

        return lessons;
    }

    private List<VideoLesson> generateEditingLessons() {
        List<VideoLesson> lessons = new ArrayList<>();
        List<QuizQuestion> q = generateSampleQuestions("Editing", 25);

        lessons.add(new VideoLesson(301, "Introduction to Video Editing", "O753uuutqfk", "y_P4K9_A_z_V", "", "", q));
        lessons.add(new VideoLesson(302, "Understanding the Edit Workflow", "y_P4K9_A_z_V", "O753uuutqfk", "", "", q));
        lessons.add(new VideoLesson(303, "Cutting for Pacing and Rhythm", "z_S9fK9_A_y", "a_T9fK9_A_x", "", "", q));
        lessons.add(new VideoLesson(304, "The Art of the Jump Cut", "a_T9fK9_A_x", "z_S9fK9_A_y", "", "", q));
        lessons.add(new VideoLesson(305, "Continuity Editing vs. Montage", "b_U9fK9_A_w", "c_V9fK9_A_v", "", "", q));
        lessons.add(new VideoLesson(306, "Sound Editing & Soundscapes", "c_V9fK9_A_v", "b_U9fK9_A_w", "", "", q));
        lessons.add(new VideoLesson(307, "Color Grading for Mood", "d_W9fK9_A_u", "e_X9fK9_A_t", "", "", q));
        lessons.add(new VideoLesson(308, "Transitions: When and Why?", "e_X9fK9_A_t", "d_W9fK9_A_u", "", "", q));
        lessons.add(new VideoLesson(309, "Storytelling Through the Edit", "f_Y9fK9_A_s", "g_Z9fK9_A_r", "", "", q));
        lessons.add(new VideoLesson(310, "Exporting and Delivering Content", "g_Z9fK9_A_r", "f_Y9fK9_A_s", "", "", q));

        return lessons;
    }

    private List<QuizQuestion> generateSampleQuestions(String category, int count) {
        List<QuizQuestion> questions = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            questions.add(new QuizQuestion(category + " Professional Quiz Q" + i + ": Which element is most crucial for a professional result?",
                    Arrays.asList("Preparation", "Equipment", "Budget", "Luck"), 0));
        }
        return questions;
    }
}

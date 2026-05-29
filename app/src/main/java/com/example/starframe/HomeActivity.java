package com.example.starframe;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationBarView;

public class HomeActivity extends AppCompatActivity {

    private androidx.viewpager2.widget.ViewPager2 bannerViewPager;
    private final android.os.Handler bannerHandler = new android.os.Handler(android.os.Looper.getMainLooper());
    private final Runnable bannerRunnable = new Runnable() {
        @Override
        public void run() {
            if (bannerViewPager != null && bannerViewPager.getAdapter() != null) {
                int current = bannerViewPager.getCurrentItem();
                int next = (current + 1) % bannerViewPager.getAdapter().getItemCount();
                bannerViewPager.setCurrentItem(next, true);
                bannerHandler.postDelayed(this, 4000);
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Edge-to-edge
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
        getWindow().setStatusBarColor(android.graphics.Color.TRANSPARENT);

        setContentView(R.layout.activity_home);

        // Apply Window Insets
        View mainLayout = findViewById(android.R.id.content);
        View topBar = findViewById(R.id.top_bar);
        View bottomNavContainer = findViewById(R.id.bottom_nav_container);

        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(mainLayout, (v, insets) -> {
            androidx.core.graphics.Insets statusInsets = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.statusBars());
            androidx.core.graphics.Insets navInsets = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.navigationBars());
            
            topBar.setPadding(topBar.getPaddingLeft(), statusInsets.top, topBar.getPaddingRight(), topBar.getPaddingBottom());
            bottomNavContainer.setTranslationY(-navInsets.bottom);
            
            return insets;
        });

        // Initialize UI
        updateResumeLearningCard();

        FloatingActionButton btnAiAssistant = findViewById(R.id.btn_ai_assistant);
        MaterialCardView cardLearning = findViewById(R.id.card_learning);
        MaterialCardView cardTalents = findViewById(R.id.card_talents);
        MaterialCardView cardProfessionals = findViewById(R.id.card_professionals);
        MaterialCardView cardFriendsCircle = findViewById(R.id.card_friends_circle);
        BottomNavigationView bottomNavigation = findViewById(R.id.bottom_navigation);
        ImageView profileImage = findViewById(R.id.profile_image);

        // Banner Slider
        bannerViewPager = findViewById(R.id.banner_viewpager);
        android.widget.LinearLayout layoutIndicators = findViewById(R.id.layout_banner_indicators);
        
        java.util.List<HomeBanner> banners = java.util.Arrays.asList(
            new HomeBanner(R.drawable.cinema_banner_1, "DIRECTOR CENTER", 0xFF00E5FF, 
                "Director's Command", "Manage lighting, camera angles, & deconstruction", DirectorRoleActivity.class, null),
            new HomeBanner(R.drawable.cinema_banner_2, "3D SIMULATOR", 0xFFFFD700, 
                "Camera Blocking Staging", "Simulate camera blueprint positions live", DirectorBlockingActivity.class, null),
            new HomeBanner(R.drawable.cinema_banner_3, "POST-PRODUCTION", 0xFFBB86FC, 
                "Color Grading Flats", "Compare raw flat log files to graded frames", BeforeAfterSliderActivity.class, null),
            new HomeBanner(R.drawable.learning, "COMPOSITION DRAW", 0xFFE1306C, 
                "Rule of Thirds Overlay", "Draw lines and deconstruct composition markup", CinematographyMarkupActivity.class, null),
            new HomeBanner(R.drawable.professional, "AI ASSISTANT", 0xFF10B981, 
                "StarFrame AI Chat", "Ask about script layout or cinematography principles", AiAssistantActivity.class, null)
        );

        bannerViewPager.setAdapter(new BannerAdapter(banners));
        
        // PageTransformer for Zoom/Fade effect
        bannerViewPager.setPageTransformer(new androidx.viewpager2.widget.ViewPager2.PageTransformer() {
            @Override
            public void transformPage(@NonNull View page, float position) {
                float absPos = Math.abs(position);
                page.setAlpha(1.0f - absPos * 0.25f);
                float scale = 0.9f + (1.0f - absPos) * 0.1f;
                page.setScaleX(scale);
                page.setScaleY(scale);
            }
        });

        // Setup dots indicator
        if (layoutIndicators != null) {
            setupBannerIndicatorDots(banners.size(), layoutIndicators);
            bannerViewPager.registerOnPageChangeCallback(new androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback() {
                @Override
                public void onPageSelected(int position) {
                    super.onPageSelected(position);
                    updateIndicatorDots(position, layoutIndicators);
                    
                    // Reset timer on swipe
                    bannerHandler.removeCallbacks(bannerRunnable);
                    bannerHandler.postDelayed(bannerRunnable, 4000);
                }
            });
        }

        // Click Listeners with SMOOTH TRANSITIONS
        profileImage.setOnClickListener(v -> navigateTo(ProfileSettingsActivity.class));
        btnAiAssistant.setOnClickListener(v -> navigateTo(AiAssistantActivity.class));
        cardLearning.setOnClickListener(v -> navigateTo(LearningActivity.class));
        cardTalents.setOnClickListener(v -> navigateTo(MyTalentsActivity.class));
        cardProfessionals.setOnClickListener(v -> navigateTo(ProfessionalsActivity.class));
        
        if (cardFriendsCircle != null) {
            cardFriendsCircle.setOnClickListener(v -> navigateTo(FriendsCircleActivity.class));
        }

        // --- New Feature Coming Soon Logic ---
        MaterialCardView cardAudition = findViewById(R.id.card_audition);
        MaterialCardView cardAcademy = findViewById(R.id.card_join_academy);

        if (cardAudition != null) {
            cardAudition.setOnClickListener(v -> {
                android.widget.Toast.makeText(this, "🎬 Audition Hub is coming soon! Stay tuned to showcase your talent.", android.widget.Toast.LENGTH_LONG).show();
            });
        }

        if (cardAcademy != null) {
            cardAcademy.setOnClickListener(v -> {
                android.widget.Toast.makeText(this, "🎓 StarFrame Academy is joining soon! Cinematic expertise at your fingertips.", android.widget.Toast.LENGTH_LONG).show();
            });
        }

        // Resume Card Click: Open exact lesson / tool activity directly
        findViewById(R.id.card_resume_learning).setOnClickListener(v -> {
            int lessonId = LearningProgressManager.getLastLessonId(this);
            String category = LearningProgressManager.getLastCategory(this);
            VideoLesson video = findLessonByIdAndCategory(lessonId, category);
            if (video != null) {
                Intent intent;
                if ("Script Writing".equals(category)) {
                    intent = new Intent(this, ScreenplayDecoderActivity.class);
                } else if ("Cinematography".equals(category)) {
                    intent = new Intent(this, CinematographyMarkupActivity.class);
                } else if ("Editing".equals(category)) {
                    intent = new Intent(this, BeforeAfterSliderActivity.class);
                } else if ("Direction".equals(category)) {
                    if (video.getId() == 101) {
                        intent = new Intent(this, DirectorRoleActivity.class);
                    } else if (video.getId() == 103) {
                        intent = new Intent(this, DirectorBlockingActivity.class);
                    } else {
                        intent = new Intent(this, ShotIndexCardsActivity.class);
                    }
                } else {
                    intent = new Intent(this, VideoPlayerActivity.class);
                }
                intent.putExtra("video_lesson", video);
                intent.putExtra("category", category);
                startActivity(intent);
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            } else {
                navigateTo(LearningActivity.class);
            }
        });

        // --- Follow Requests Logic ---
        androidx.recyclerview.widget.RecyclerView rvRequests = findViewById(R.id.rv_follow_requests);
        if (rvRequests != null) {
            java.util.List<FollowRequest> followRequests = new java.util.ArrayList<>();
            followRequests.add(new FollowRequest("akash", R.drawable.professional));
            followRequests.add(new FollowRequest("yaswanth", R.drawable.friendscircle));
            followRequests.add(new FollowRequest("suriya", R.drawable.learning));
            followRequests.add(new FollowRequest("jana", R.drawable.professional));

            FollowRequestAdapter adapter = new FollowRequestAdapter(followRequests);
            rvRequests.setAdapter(adapter);
        }

        // Bottom Nav
        bottomNavigation.setSelectedItemId(R.id.nav_home);
        bottomNavigation.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) return true;
            else if (itemId == R.id.nav_learning) navigateTo(LearningActivity.class);
            else if (itemId == R.id.nav_professionals) navigateTo(ProfessionalsActivity.class);
            else if (itemId == R.id.nav_talents) navigateTo(MyTalentsActivity.class);
            else if (itemId == R.id.nav_settings) navigateTo(SettingsActivity.class);
            return true;
        });
    }

    private void updateResumeLearningCard() {
        TextView tvCourse = findViewById(R.id.tv_resume_course);
        TextView tvLesson = findViewById(R.id.tv_resume_lesson);
        ProgressBar progressBar = findViewById(R.id.resume_progress);

        String category = LearningProgressManager.getLastCategory(this);
        String lessonTitle = LearningProgressManager.getLastLessonTitle(this);
        int progress = LearningProgressManager.getLastProgress(this);

        tvCourse.setText(category);
        tvLesson.setText(lessonTitle);
        progressBar.setProgress(progress);
    }

    private void navigateTo(Class<?> targetActivity) {
        Intent intent = new Intent(this, targetActivity);
        startActivity(intent);
        // SMOOTH CINEMATIC TRANSITION
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateResumeLearningCard();
        updatePrivacyVisibility();
        if (bannerViewPager != null) {
            bannerHandler.removeCallbacks(bannerRunnable);
            bannerHandler.postDelayed(bannerRunnable, 4000);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        bannerHandler.removeCallbacks(bannerRunnable);
    }

    private int dpToPx(int dp) {
        return (int) (dp * getResources().getDisplayMetrics().density);
    }

    private void setupBannerIndicatorDots(int count, android.widget.LinearLayout container) {
        container.removeAllViews();
        for (int i = 0; i < count; i++) {
            ImageView dot = new ImageView(this);
            int width = dpToPx(i == 0 ? 24 : 8);
            int height = dpToPx(8);
            android.widget.LinearLayout.LayoutParams params = new android.widget.LinearLayout.LayoutParams(width, height);
            params.setMargins(dpToPx(4), 0, dpToPx(4), 0);
            dot.setLayoutParams(params);
            dot.setImageResource(i == 0 ? R.drawable.indicator_active : R.drawable.indicator_inactive);
            dot.setScaleType(ImageView.ScaleType.FIT_XY);
            container.addView(dot);
        }
    }

    private void updateIndicatorDots(int selectedPosition, android.widget.LinearLayout container) {
        int count = container.getChildCount();
        for (int i = 0; i < count; i++) {
            ImageView dot = (ImageView) container.getChildAt(i);
            int width = dpToPx(i == selectedPosition ? 24 : 8);
            int height = dpToPx(8);
            android.widget.LinearLayout.LayoutParams params = (android.widget.LinearLayout.LayoutParams) dot.getLayoutParams();
            if (params != null) {
                params.width = width;
                params.height = height;
                dot.setLayoutParams(params);
            }
            dot.setImageResource(i == selectedPosition ? R.drawable.indicator_active : R.drawable.indicator_inactive);
        }
    }

    private void updatePrivacyVisibility() {
        android.content.SharedPreferences prefs = getSharedPreferences("StarFramePrefs", MODE_PRIVATE);
        // For demonstration purposes, we'll keep it visible, but still read the preference if needed
        boolean isPrivate = prefs.getBoolean("is_private_account", true); // Default to true for demo

        View sectionRequests = findViewById(R.id.section_follow_requests);
        View rvRequests = findViewById(R.id.rv_follow_requests);
        View tvTitle = findViewById(R.id.tv_requests_title);

        // Keep it visible for now so the user can see the feature
        int visibility = View.VISIBLE; 

        if (rvRequests != null) rvRequests.setVisibility(visibility);
        if (tvTitle != null) tvTitle.setVisibility(visibility);
        if (sectionRequests != null) sectionRequests.setVisibility(visibility);
    }

    private java.util.List<VideoLesson> generateCinematographyLessons() {
        java.util.List<VideoLesson> lessons = new java.util.ArrayList<>();
        lessons.add(new VideoLesson(1, "Introduction to Cinematography", "8rAe8RuICYM", "r3YEOpuX5hw", "", "", null));
        lessons.add(new VideoLesson(2, "Camera Angles & Shot Types", "wLfZL9PZI9k", "1n12ME8C0PY", "", "", null));
        lessons.add(new VideoLesson(3, "Lighting Techniques", "r2nD_knsNrc", "7U3sKOLoDEQ", "", "", null));
        lessons.add(new VideoLesson(4, "Composition & Framing", "hUmZldt0DTg", "LFXfzfm0QQ8", "", "", null));
        lessons.add(new VideoLesson(5, "Camera Movement", "IiyBo-qLDeM", "HGHrAo6jdC4", "", "", null));
        lessons.add(new VideoLesson(6, "Lens & Depth of Field", "ZGNUqNFfD8M", "5J5rRdSYVAw", "", "", null));
        lessons.add(new VideoLesson(7, "Color Theory & Color Grading", "UbYjgJuvsDg", "9WwPHzImDt0", "", "", null));
        lessons.add(new VideoLesson(8, "Visual Storytelling Through Cinematography", "iWQQgZh9EyE", "zdz9rOljoxc", "", "", null));
        lessons.add(new VideoLesson(9, "Cinematic Lighting & Mood", "r2nD_knsNrc", "XjCP1fUT0xM", "", "", null));
        lessons.add(new VideoLesson(10, "Advanced Cinematography Techniques", "wjCtuAw2V_A", "XUvTsXKtRZk", "", "", null));
        return lessons;
    }

    private java.util.List<VideoLesson> generateDirectionLessons() {
        java.util.List<VideoLesson> lessons = new java.util.ArrayList<>();
        lessons.add(new VideoLesson(101, "The Role of a Film Director", "kDzUx6t09tg", "1n12ME8C0PY", "", "", null));
        lessons.add(new VideoLesson(102, "Visual Storytelling Basics", "iWQQgZh9EyE", "NfSeElnhBwA", "", "", null));
        lessons.add(new VideoLesson(103, "Blocking and Staging Actors", "qInISYUHzXk", "8XQNYucz5ug", "", "", null));
        lessons.add(new VideoLesson(104, "Script Analysis", "-3uO0Qqfklo", "Yc-k9W02rBA", "", "", null));
        lessons.add(new VideoLesson(105, "The Director's Vision", "SIQmW-p5yQ8", "yYPc4vsWIFY", "", "", null));
        lessons.add(new VideoLesson(106, "Communicating with the Crew", "JZZizTnyhfQ", "C42D6PL5NMM", "", "", null));
        lessons.add(new VideoLesson(107, "Directing Performances", "roIK9ZrAlQc", "LtMq2ALUCZA", "", "", null));
        lessons.add(new VideoLesson(108, "Cinematography Collaboration", "V-MLQz3OHKo", "GMaHMFecpyg", "", "", null));
        lessons.add(new VideoLesson(109, "Pacing & Rhythm", "a9reuDw4cnU", "yo0PbbixkBY", "", "", null));
        lessons.add(new VideoLesson(110, "Post Production", "qKPHNWEV5_o", "qngkjvOV2TY", "", "", null));
        return lessons;
    }

    private java.util.List<VideoLesson> generateScriptWritingLessons() {
        java.util.List<VideoLesson> lessons = new java.util.ArrayList<>();
        lessons.add(new VideoLesson(201, "Introduction to Scriptwriting", "0SNaOisC2II", "0GkBU78INA8", "", "", null));
        lessons.add(new VideoLesson(202, "Story Structure & Three-Act Structure", "tvqjp1CxxD8", "SYzEe_GiDfc", "", "", null));
        lessons.add(new VideoLesson(203, "Character Development", "7bmKc97wDTI", "qdd5lNpZUpo", "", "", null));
        lessons.add(new VideoLesson(204, "Writing Powerful Dialogues", "thUhPT2CC4A", "dSdrKja6KOw", "", "", null));
        lessons.add(new VideoLesson(205, "Scene Construction", "3TukzX6R57Y", "I9UzhS0w1R8", "", "", null));
        lessons.add(new VideoLesson(206, "Conflict & Emotional Drama", "CsfLB79qhCY", "x_uEc4A-1R0", "", "", null));
        lessons.add(new VideoLesson(207, "Screenplay Formatting", "_2uZ7IabVOM", "c1I65Ogc4Q4", "", "", null));
        lessons.add(new VideoLesson(208, "Visual Writing Techniques", "YxWVNnwhxDA", "v8NZNu04Vrc", "", "", null));
        lessons.add(new VideoLesson(209, "Writing Plot Twists", "YHbOVOZWhZM", "7ySXJ0GNhKA", "", "", null));
        lessons.add(new VideoLesson(210, "Script Rewriting & Polishing", "c0arJdDxOgo", "cw4pPWZKjns", "", "", null));
        return lessons;
    }

    private java.util.List<VideoLesson> generateEditingLessons() {
        java.util.List<VideoLesson> lessons = new java.util.ArrayList<>();
        lessons.add(new VideoLesson(301, "Introduction to Video Editing", "y7Ci_H9bYEk", "3isbTXpKxpg", "", "", null));
        lessons.add(new VideoLesson(302, "Editing Software Basics", "oUlpbue-Gw0", "8SqvJLjnrO0", "", "", null));
        lessons.add(new VideoLesson(303, "Cutting & Trimming Techniques", "YtULPT1aBWM", "uze9Eu7gugA", "", "", null));
        lessons.add(new VideoLesson(304, "Transitions & Scene Flow", "4I1o75jDTZY", "yo0PbbixkBY", "", "", null));
        lessons.add(new VideoLesson(305, "Audio Editing & Sound Design", "I66_LmOTlSk", "CZh2B896cyM", "", "", null));
        lessons.add(new VideoLesson(306, "Color Correction & Color Grading", "pAh83khT1no", "6cn001GB5x0", "", "", null));
        lessons.add(new VideoLesson(307, "Editing Rhythm & Pacing", "DcA-Jfa2fdw", "XcURJM37WnM", "", "", null));
        lessons.add(new VideoLesson(308, "Cinematic Editing Techniques", "FVR8zz8ci2k", "vI_6PF45A78", "", "", null));
        lessons.add(new VideoLesson(309, "VFX & Motion Graphics Basics", "JSV9uMEosOo", "Yv3UTj-bKr0", "", "", null));
        lessons.add(new VideoLesson(310, "Exporting & Final Rendering", "DHSw4yghUZs", "-J3FIbIt2oU", "", "", null));
        return lessons;
    }

    private VideoLesson findLessonByIdAndCategory(int lessonId, String category) {
        java.util.List<VideoLesson> lessons;
        if ("Direction".equalsIgnoreCase(category)) {
            lessons = generateDirectionLessons();
        } else if ("Script Writing".equalsIgnoreCase(category)) {
            lessons = generateScriptWritingLessons();
        } else if ("Editing".equalsIgnoreCase(category)) {
            lessons = generateEditingLessons();
        } else {
            lessons = generateCinematographyLessons();
        }
        for (VideoLesson l : lessons) {
            if (l.getId() == lessonId) {
                return l;
            }
        }
        return null;
    }
}

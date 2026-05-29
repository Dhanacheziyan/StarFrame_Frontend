package com.example.starframe;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ShotIndexCardsActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private LinearLayout layoutIndicators;
    private TextView tvTitle, tvDescription;
    private Button btnQuiz;
    private List<ShotCardData> shotList;

    // Sandbox variables
    private boolean isSandboxMode = false;
    private View layoutSandbox;
    private TextView tvInstructions;
    private com.google.android.material.button.MaterialButton btnToggleMode;
    
    private ImageView ivSandboxBg;
    private ImageView ivSandboxForeground;
    private View vSandboxFocusBlur;
    
    private SeekBar sbPan, sbHeight, sbFocus;
    private TextView tvPanLabel, tvHeightLabel, tvFocusLabel;

    private boolean isCustomImageLoaded = false;
    private static final int PICK_IMAGE_REQUEST = 1001;

    private TextView tvSandboxTitle, tvSandboxDescription;
    private ImageButton btnSandboxSpeak;
    private com.google.android.material.button.MaterialButtonToggleGroup toggleSandboxLanguage;
    private android.speech.tts.TextToSpeech tts;
    private boolean isSpeaking = false;
    private String currentLanguageCode = "EN";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Edge-to-edge
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
        getWindow().setStatusBarColor(Color.TRANSPARENT);

        setContentView(R.layout.activity_shot_index_cards);

        // Header margin adjustment
        View header = findViewById(R.id.header_container);
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            androidx.core.graphics.Insets statusInsets = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.statusBars());
            header.setPadding(header.getPaddingLeft(), statusInsets.top, header.getPaddingRight(), header.getPaddingBottom());
            return insets;
        });

        // Initialize views
        ImageButton btnBack = findViewById(R.id.btn_back);
        viewPager = findViewById(R.id.view_pager);
        layoutIndicators = findViewById(R.id.layout_indicators);
        tvTitle = findViewById(R.id.tv_title);
        tvDescription = findViewById(R.id.tv_description);
        btnQuiz = findViewById(R.id.btn_quiz);

        // Initialize Sandbox views
        layoutSandbox = findViewById(R.id.layout_sandbox);
        tvInstructions = findViewById(R.id.tv_instructions);
        btnToggleMode = findViewById(R.id.btn_toggle_mode);
        
        ivSandboxBg = findViewById(R.id.ivSandboxBg);
        ivSandboxForeground = findViewById(R.id.ivSandboxForeground);
        vSandboxFocusBlur = findViewById(R.id.vSandboxFocusBlur);
        
        sbPan = findViewById(R.id.sbPan);
        sbHeight = findViewById(R.id.sbHeight);
        sbFocus = findViewById(R.id.sbFocus);
        
        tvPanLabel = findViewById(R.id.tvPanLabel);
        tvHeightLabel = findViewById(R.id.tvHeightLabel);
        tvFocusLabel = findViewById(R.id.tvFocusLabel);

        ImageButton btnChangeImage = findViewById(R.id.btn_change_image);
        if (btnChangeImage != null) {
            btnChangeImage.setOnClickListener(v -> {
                Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
                intent.setType("image/*");
                startActivityForResult(Intent.createChooser(intent, "Select Scene Image"), PICK_IMAGE_REQUEST);
            });
        }

        // Initialize TextToSpeech
        tts = new android.speech.tts.TextToSpeech(this, status -> {
            if (status != android.speech.tts.TextToSpeech.ERROR) {
                if (tts != null) {
                    tts.setLanguage(java.util.Locale.US);
                }
            }
        });

        tvSandboxTitle = findViewById(R.id.tv_sandbox_title);
        tvSandboxDescription = findViewById(R.id.tv_sandbox_description);
        btnSandboxSpeak = findViewById(R.id.btn_sandbox_speak);
        if (btnSandboxSpeak != null) {
            btnSandboxSpeak.setOnClickListener(v -> {
                if (isSpeaking) {
                    stopSpeaking();
                } else {
                    startSpeaking();
                }
            });
        }

        toggleSandboxLanguage = findViewById(R.id.toggle_sandbox_language);
        if (toggleSandboxLanguage != null) {
            toggleSandboxLanguage.addOnButtonCheckedListener((group, checkedId, isChecked) -> {
                if (isChecked) {
                    if (checkedId == R.id.btn_sandbox_lang_en) {
                        currentLanguageCode = "EN";
                    } else if (checkedId == R.id.btn_sandbox_lang_ta) {
                        currentLanguageCode = "TA";
                    }
                    updateSandboxExplanation();
                    if (isSpeaking) {
                        stopSpeaking();
                        startSpeaking();
                    }
                }
            });
        }

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        // Generate Shot Deck Data
        shotList = generateShotData();

        // Bind ViewPager Adapter
        ShotCardsAdapter adapter = new ShotCardsAdapter(shotList);
        viewPager.setAdapter(adapter);

        // Page Transformer for Premium Zooming Animation
        viewPager.setPageTransformer((page, position) -> {
            float r = 1 - Math.abs(position);
            page.setScaleY(0.85f + r * 0.15f);
            page.setAlpha(0.5f + r * 0.5f);
        });

        // Initialize indicator dots
        setupIndicators(shotList.size());
        setCurrentIndicator(0);

        // Handle page selection events
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                setCurrentIndicator(position);

                // Update bottom summary card description dynamically
                if (!isSandboxMode) {
                    ShotCardData currentShot = shotList.get(position);
                    tvTitle.setText(currentShot.name);
                    tvDescription.setText(currentShot.bottomExplanation);
                }
            }
        });

        // Seekbar listeners for real-time sandbox modifications
        SeekBar.OnSeekBarChangeListener seekListener = new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (isSandboxMode) {
                    updateSandboxVisuals();
                    updateSandboxExplanation();
                }
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        };

        if (sbPan != null) sbPan.setOnSeekBarChangeListener(seekListener);
        if (sbHeight != null) sbHeight.setOnSeekBarChangeListener(seekListener);
        if (sbFocus != null) sbFocus.setOnSeekBarChangeListener(seekListener);

        // Toggle mode action listener
        if (btnToggleMode != null) {
            btnToggleMode.setOnClickListener(v -> {
                isSandboxMode = !isSandboxMode;
                View bottomCard = findViewById(R.id.bottom_card);
                if (isSandboxMode) {
                    btnToggleMode.setText("CARD DECK");
                    layoutSandbox.setVisibility(View.VISIBLE);
                    viewPager.setVisibility(View.GONE);
                    layoutIndicators.setVisibility(View.GONE);
                    tvInstructions.setText("ADJUST THE SLIDERS TO PLAY WITH VARIATIONS");
                    btnQuiz.setVisibility(View.GONE);
                    if (bottomCard != null) {
                        bottomCard.setVisibility(View.GONE);
                    }
                    
                    updateSandboxVisuals();
                    updateSandboxExplanation();
                } else {
                    btnToggleMode.setText("SANDBOX");
                    layoutSandbox.setVisibility(View.GONE);
                    viewPager.setVisibility(View.VISIBLE);
                    layoutIndicators.setVisibility(View.VISIBLE);
                    tvInstructions.setText("SWIPE HORIZONTALLY TO EXPLORE SHOTS");
                    btnQuiz.setVisibility(View.VISIBLE);
                    if (bottomCard != null) {
                        bottomCard.setVisibility(View.VISIBLE);
                    }
                    stopSpeaking();
                    
                    int currentPos = viewPager.getCurrentItem();
                    ShotCardData currentShot = shotList.get(currentPos);
                    tvTitle.setText(currentShot.name);
                    tvDescription.setText(currentShot.bottomExplanation);
                }
            });
        }

        // Navigate to Quiz
        btnQuiz.setOnClickListener(v -> {
            Intent intent = new Intent(ShotIndexCardsActivity.this, QuizActivity.class);
            VideoLesson dirQuizLesson = new VideoLesson(
                    103,
                    "Film Directing Quiz",
                    "", "",
                    "Interactive Directing Quiz",
                    "",
                    generateDirectionQuestions()
            );
            intent.putExtra("video_lesson", dirQuizLesson);
            intent.putExtra("category", "Direction");
            startActivity(intent);
            finish();
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            Uri imageUri = data.getData();
            if (ivSandboxBg != null) {
                ivSandboxBg.setImageURI(imageUri);
                isCustomImageLoaded = true;
                if (isSandboxMode) {
                    updateSandboxVisuals();
                    updateSandboxExplanation();
                }
            }
        }
    }

    private void updateSandboxVisuals() {
        float density = getResources().getDisplayMetrics().density;
        int pan = sbPan.getProgress();
        int height = sbHeight.getProgress();
        int focus = sbFocus.getProgress();

        // 1. Pan adjustment (TranslationX)
        float panTranslationX = (pan - 50) * density * 2.0f; 
        ivSandboxBg.setTranslationX(panTranslationX);
        
        // Foreground parallax pan
        float fgTranslationX = -(pan - 50) * density * 0.5f;
        ivSandboxForeground.setTranslationX(fgTranslationX);

        // 2. Height/Angle adjustment (TranslationY & Scale)
        float heightTranslationY = 0f;
        float scale = 1.0f;
        if (height < 35) {
            // Low angle: camera low looking up. Subject shifted down and scaled up
            heightTranslationY = (35 - height) * density * 0.6f;
            scale = 1.0f + (35 - height) * 0.003f;
        } else if (height > 65) {
            // High angle: camera high looking down. Subject shifted up and scaled down
            heightTranslationY = -(height - 65) * density * 0.6f;
            scale = 1.0f - (height - 65) * 0.002f;
        }
        ivSandboxBg.setTranslationY(heightTranslationY);
        ivSandboxBg.setScaleX(scale);
        ivSandboxBg.setScaleY(scale);

        // 3. Focus adjustment (Alphas)
        if (focus <= 50) {
            // Foreground focus: background blurred
            float blurAlpha = (50 - focus) / 50.0f * 0.8f;
            vSandboxFocusBlur.setVisibility(View.VISIBLE);
            vSandboxFocusBlur.setAlpha(blurAlpha);
            ivSandboxForeground.setAlpha(1.0f);
        } else {
            // Background focus: foreground blurred
            vSandboxFocusBlur.setVisibility(View.INVISIBLE);
            float fgAlpha = 1.0f - ((focus - 50) / 50.0f * 0.6f);
            ivSandboxForeground.setAlpha(fgAlpha);
        }

        // 4. Update SeekBar label text
        tvPanLabel.setText(String.format("Camera Pan: %s", 
                pan < 40 ? "Left Aligned" : (pan > 60 ? "Right Aligned" : "Center Aligned")));
        tvHeightLabel.setText(String.format("Camera Angle: %s", 
                height < 35 ? "Low Angle Shot" : (height > 65 ? "High Angle Shot" : "Eye-Level Shot")));
        tvFocusLabel.setText(String.format("Focus Pull: %s", 
                focus <= 50 ? "Foreground Focus" : "Background Focus"));
    }

    private void updateSandboxExplanation() {
        int pan = sbPan.getProgress();
        int height = sbHeight.getProgress();
        int focus = sbFocus.getProgress();

        // Determine framing index: 0 = Left, 1 = Center, 2 = Right
        int panIndex = 1;
        if (pan < 40) panIndex = 0;
        else if (pan > 60) panIndex = 2;

        // Determine angle index: 0 = Low, 1 = Eye, 2 = High
        int heightIndex = 1;
        if (height < 35) heightIndex = 0;
        else if (height > 65) heightIndex = 2;

        // Determine focus index: 0 = Foreground, 1 = Background
        int focusIndex = (focus <= 50) ? 0 : 1;

        SandboxContentManager.SandboxContent content = SandboxContentManager.getContent(panIndex, heightIndex, focusIndex);

        String finalTitle = "";
        String moodBadge = "";
        String explanationText = "";

        if ("TA".equals(currentLanguageCode)) {
            finalTitle = content.titleTa;
            moodBadge = content.vibeTa;
            explanationText = isCustomImageLoaded ? content.descTaCustom : content.descTaPreset;
        } else {
            finalTitle = content.titleEn;
            moodBadge = content.vibeEn;
            explanationText = isCustomImageLoaded ? content.descEnCustom : content.descEnPreset;
        }

        StringBuilder explanation = new StringBuilder();
        if (isCustomImageLoaded) {
            explanation.append("TA".equals(currentLanguageCode) ? "📸 தனிப்பயன் காட்சி பகுப்பாய்வு\n\n" : "📸 CUSTOM SCENE ANALYSIS\n\n");
        }
        explanation.append("TA".equals(currentLanguageCode) ? "🎭 காட்சி உணர்வு: " : "🎭 VIBE: ").append(moodBadge).append("\n\n");
        explanation.append(explanationText);

        if (tvSandboxTitle != null) {
            tvSandboxTitle.setText(finalTitle);
        }
        if (tvSandboxDescription != null) {
            tvSandboxDescription.setText(explanation.toString());
        }
    }

    private void setupIndicators(int count) {
        ImageView[] indicators = new ImageView[count];
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(8, 0, 8, 0);

        layoutIndicators.removeAllViews();

        for (int i = 0; i < count; i++) {
            indicators[i] = new ImageView(this);
            indicators[i].setImageDrawable(androidx.core.content.ContextCompat.getDrawable(
                    this, R.drawable.indicator_inactive));
            layoutIndicators.addView(indicators[i], layoutParams);
        }
    }

    private void setCurrentIndicator(int index) {
        int childCount = layoutIndicators.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ImageView imageView = (ImageView) layoutIndicators.getChildAt(i);
            if (i == index) {
                imageView.setImageDrawable(androidx.core.content.ContextCompat.getDrawable(
                        this, R.drawable.indicator_active));
            } else {
                imageView.setImageDrawable(androidx.core.content.ContextCompat.getDrawable(
                        this, R.drawable.indicator_inactive));
            }
        }
    }

    private List<ShotCardData> generateShotData() {
        List<ShotCardData> list = new ArrayList<>();
        
        list.add(new ShotCardData(
                "Extreme Close Up (ECU)",
                "Framed from above the forehead to below the mouth.",
                "Creates intense intimacy, anxiety, or fear. Forces the audience to focus completely on micro-expressions.",
                R.drawable.cinema_banner_3,
                "In directing, an ECU is a powerful dramatic tool. It isolates the character's facial details (like eyes or twitching lips) to emphasize extreme stress, realization, or secret emotions."
        ));

        list.add(new ShotCardData(
                "Low Angle Shot",
                "The camera is positioned below the subject's eye-line, looking up.",
                "Makes the character appear powerful, imposing, tall, and dominating.",
                R.drawable.cinema_banner_1,
                "Directors use Low Angles to convey authority, heroism, or threat. Looking up at a character naturally cues the viewer's subconscious that this person holds control of the scene."
        ));

        list.add(new ShotCardData(
                "Dutch Tilt / Canted Angle",
                "The camera is rotated on its roll axis, tilting the horizon.",
                "Indicates psychological instability, tension, confusion, or a world out of balance.",
                R.drawable.cinema_banner_2,
                "A Dutch Tilt is excellent for suspense and horror. By tilting the camera orientation, it creates instant visual friction, telling the audience that something is deeply wrong or chaotic."
        ));

        list.add(new ShotCardData(
                "Extreme Wide Shot (EWS)",
                "The camera is far away, making the subject tiny compared to the environment.",
                "Conveys isolation, helplessness, vastness, or the scale of the world.",
                R.drawable.mytalent,
                "EWS is perfect for establishing locations or illustrating loneliness. The subject appears overwhelmed by their surrounding canvas (e.g. desert landscapes or towering city towers)."
        ));

        return list;
    }

    private List<QuizQuestion> generateDirectionQuestions() {
        List<QuizQuestion> questions = new ArrayList<>();
        questions.add(new QuizQuestion(
                "Which shot angle is best used to make a character look powerful or intimidating?",
                Arrays.asList("High Angle Shot", "Low Angle Shot", "Bird's Eye View", "Eye-Level Shot"),
                1
        ));
        questions.add(new QuizQuestion(
                "What emotional state does a Canted Angle (Dutch Tilt) convey?",
                Arrays.asList("Calmness and peace", "Stability and focus", "Instability, tension, or madness", "Romantic interest"),
                2
        ));
        questions.add(new QuizQuestion(
                "An Extreme Close Up (ECU) is primarily used to highlight what?",
                Arrays.asList("The wide landscape", "Character movements", "Micro-expressions and intense emotions", "Background details"),
                2
        ));
        questions.add(new QuizQuestion(
                "What is 'Blocking' in director's terminology?",
                Arrays.asList("Censoring dialogue", "Positioning and movement of actors relative to the camera", "Stopping production", "Deleting camera files"),
                1
        ));
        questions.add(new QuizQuestion(
                "A director uses an Extreme Wide Shot (EWS) to convey what feeling?",
                Arrays.asList("Extreme intimacy", "Isolation, scale, or emptiness", "Speed and fast pacing", "A sudden jump scare"),
                1
        ));
        return questions;
    }

    private void startSpeaking() {
        if (tts == null) return;
        
        tts.stop();
        
        int pan = sbPan.getProgress();
        int height = sbHeight.getProgress();
        int focus = sbFocus.getProgress();
        
        int panIndex = 1;
        if (pan < 40) panIndex = 0;
        else if (pan > 60) panIndex = 2;

        int heightIndex = 1;
        if (height < 35) heightIndex = 0;
        else if (height > 65) heightIndex = 2;

        int focusIndex = (focus <= 50) ? 0 : 1;

        SandboxContentManager.SandboxContent content = SandboxContentManager.getContent(panIndex, heightIndex, focusIndex);
        
        String speakText = "";
        if ("TA".equals(currentLanguageCode)) {
            java.util.Locale localeTa = new java.util.Locale("ta", "IN");
            int result = tts.setLanguage(localeTa);
            if (result == android.speech.tts.TextToSpeech.LANG_MISSING_DATA || result == android.speech.tts.TextToSpeech.LANG_NOT_SUPPORTED) {
                tts.setLanguage(java.util.Locale.US);
                speakText = content.titleEn + ". " + (isCustomImageLoaded ? content.descEnCustom : content.descEnPreset);
            } else {
                speakText = content.titleTa + ". " + (isCustomImageLoaded ? content.descTaCustom : content.descTaPreset);
            }
        } else {
            tts.setLanguage(java.util.Locale.US);
            speakText = content.titleEn + ". " + (isCustomImageLoaded ? content.descEnCustom : content.descEnPreset);
        }

        // Clean formatting symbols for natural sound
        speakText = speakText.replace("•", "").replace("■", "").replace("\n", " ").replace(":", ".");

        tts.setOnUtteranceProgressListener(new android.speech.tts.UtteranceProgressListener() {
            @Override
            public void onStart(String utteranceId) {}

            @Override
            public void onDone(String utteranceId) {
                runOnUiThread(() -> {
                    isSpeaking = false;
                    if (btnSandboxSpeak != null) {
                        btnSandboxSpeak.setImageResource(R.drawable.ic_volume_up);
                    }
                });
            }

            @Override
            public void onError(String utteranceId) {
                runOnUiThread(() -> {
                    isSpeaking = false;
                    if (btnSandboxSpeak != null) {
                        btnSandboxSpeak.setImageResource(R.drawable.ic_volume_up);
                    }
                });
            }
        });

        Bundle params = new Bundle();
        params.putString(android.speech.tts.TextToSpeech.Engine.KEY_PARAM_UTTERANCE_ID, "SandboxTTS");
        tts.speak(speakText, android.speech.tts.TextToSpeech.QUEUE_FLUSH, params, "SandboxTTS");
        
        isSpeaking = true;
        if (btnSandboxSpeak != null) {
            btnSandboxSpeak.setImageResource(R.drawable.ic_volume_off);
        }
    }

    private void stopSpeaking() {
        if (tts != null) {
            tts.stop();
        }
        isSpeaking = false;
        if (btnSandboxSpeak != null) {
            btnSandboxSpeak.setImageResource(R.drawable.ic_volume_up);
        }
    }

    @Override
    protected void onDestroy() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }

    // Data holder class
    private static class ShotCardData {
        String name;
        String definition;
        String psychology;
        int imageResId;
        String bottomExplanation;

        ShotCardData(String name, String definition, String psychology, int imageResId, String bottomExplanation) {
            this.name = name;
            this.definition = definition;
            this.psychology = psychology;
            this.imageResId = imageResId;
            this.bottomExplanation = bottomExplanation;
        }
    }

    // Adapter for ViewPager2
    private static class ShotCardsAdapter extends RecyclerView.Adapter<ShotCardsAdapter.ViewHolder> {
        private final List<ShotCardData> items;

        ShotCardsAdapter(List<ShotCardData> items) {
            this.items = items;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(
                    R.layout.item_shot_card, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            ShotCardData data = items.get(position);
            holder.tvName.setText(data.name);
            holder.tvDefinition.setText(data.definition);
            holder.tvPsychology.setText(data.psychology);
            holder.ivImage.setImageResource(data.imageResId);
        }

        @Override
        public int getItemCount() {
            return items.size();
        }

        static class ViewHolder extends RecyclerView.ViewHolder {
            TextView tvName, tvDefinition, tvPsychology;
            ImageView ivImage;

            ViewHolder(View itemView) {
                super(itemView);
                tvName = itemView.findViewById(R.id.tv_shot_name);
                tvDefinition = itemView.findViewById(R.id.tv_shot_definition);
                tvPsychology = itemView.findViewById(R.id.tv_shot_psychology);
                ivImage = itemView.findViewById(R.id.iv_shot_image);
            }
        }
    }
}

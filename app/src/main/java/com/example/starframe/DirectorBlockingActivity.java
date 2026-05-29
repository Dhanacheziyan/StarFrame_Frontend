package com.example.starframe;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import android.speech.tts.TextToSpeech;
import android.speech.tts.TextToSpeech;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DirectorBlockingActivity extends AppCompatActivity {

    private View canvasContainer;
    private BlueprintCanvasView blueprintCanvas;
    private ViewfinderPreviewView viewfinderPreview;
    
    // Movable Views
    private TextView tvActorA, tvActorB, tvPropTable;
    private ImageView ivCamera, ivCameraB, ivCameraC;

    // Active Camera Toggles & Props Buttons
    private TextView btnCamA, btnCamB, btnCamC, btnToggleProp;
    
    // Rotation Controls
    private SeekBar sbRotation;
    private TextView tvSelectedLabel, tvAngleValue;
    private View selectedView; // Currently selected element to rotate

    // Timeline Path Controls
    private Button btnRecord, btnPlay, btnClearPath;
    private TextView tvRecordStatus;
    private boolean isRecording = false;
    private boolean isPlaying = false;
    private List<float[]> pathA = new ArrayList<>();
    private List<float[]> pathB = new ArrayList<>();
    private Handler playbackHandler = new Handler();
    private int playbackIndex = 0;

    // Bottom Card
    private TextView tvTitle, tvDescription;
    private Button btnQuiz;
    private TextToSpeech tts;
    private ImageButton btnBlockingSpeak;

    // Staging State
    private float rotActorA = 90f;   // Facing right (90 deg)
    private float rotActorB = 270f;  // Facing left (270 deg)
    private float rotProp = 0f;
    private float[] rotCamera = new float[]{180f, 180f, 180f}; // Camera facing angles
    
    private float[] cameraX = new float[3];
    private float[] cameraY = new float[3];
    private int activeCameraIndex = 0;
    private boolean tableActive = false;

    private boolean initialSideIsPositive = true;
    private boolean hasInitializedSide = false;

    // Presets
    private TextView presetOts, presetStandoff, presetInterrogation;
    private String currentLanguageCode = "EN";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Edge-to-edge
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
        getWindow().setStatusBarColor(Color.TRANSPARENT);

        setContentView(R.layout.activity_director_blocking);

        // Top Header padding handling
        View header = findViewById(R.id.header_container);
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            androidx.core.graphics.Insets statusInsets = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.statusBars());
            header.setPadding(header.getPaddingLeft(), statusInsets.top, header.getPaddingRight(), header.getPaddingBottom());
            return insets;
        });

        // Initialize views
        ImageButton btnBack = findViewById(R.id.btn_back);
        canvasContainer = findViewById(R.id.canvas_container);
        blueprintCanvas = findViewById(R.id.blueprint_canvas);
        viewfinderPreview = findViewById(R.id.viewfinder_preview);

        tvActorA = findViewById(R.id.tv_actor_a);
        tvActorB = findViewById(R.id.tv_actor_b);
        tvPropTable = findViewById(R.id.tv_prop_table);

        ivCamera = findViewById(R.id.iv_camera);
        ivCameraB = findViewById(R.id.iv_camera_b);
        ivCameraC = findViewById(R.id.iv_camera_c);

        btnCamA = findViewById(R.id.btn_cam_a);
        btnCamB = findViewById(R.id.btn_cam_b);
        btnCamC = findViewById(R.id.btn_cam_c);
        btnToggleProp = findViewById(R.id.btn_toggle_prop);

        sbRotation = findViewById(R.id.sb_rotation);
        tvSelectedLabel = findViewById(R.id.tv_selected_label);
        tvAngleValue = findViewById(R.id.tv_angle_value);

        btnRecord = findViewById(R.id.btn_record);
        btnPlay = findViewById(R.id.btn_play);
        btnClearPath = findViewById(R.id.btn_clear_path);
        tvRecordStatus = findViewById(R.id.tv_record_status);

        presetOts = findViewById(R.id.preset_ots);
        presetStandoff = findViewById(R.id.preset_standoff);
        presetInterrogation = findViewById(R.id.preset_interrogation);

        tvTitle = findViewById(R.id.tv_title);
        tvDescription = findViewById(R.id.tv_description);
        btnQuiz = findViewById(R.id.btn_quiz);

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        btnBlockingSpeak = findViewById(R.id.btn_blocking_speak);
        if (btnBlockingSpeak != null) {
            btnBlockingSpeak.setOnClickListener(v -> speakAnalysis());
        }

        com.google.android.material.button.MaterialButton btnBlockingLang = findViewById(R.id.btn_blocking_lang);
        if (btnBlockingLang != null) {
            btnBlockingLang.setOnClickListener(v -> {
                if (tts != null && tts.isSpeaking()) {
                    tts.stop();
                    if (btnBlockingSpeak != null) {
                        btnBlockingSpeak.setImageResource(R.drawable.ic_volume_up);
                    }
                }
                if ("EN".equals(currentLanguageCode)) {
                    currentLanguageCode = "TA";
                    btnBlockingLang.setText("தமிழ்");
                } else {
                    currentLanguageCode = "EN";
                    btnBlockingLang.setText("EN");
                }
                updateCanvasAndAnalysis();
            });
        }

        // Initialize Text-to-Speech
        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                if (tts != null) {
                    tts.setOnUtteranceProgressListener(new android.speech.tts.UtteranceProgressListener() {
                        @Override
                        public void onStart(String utteranceId) {
                            runOnUiThread(() -> {
                                if (btnBlockingSpeak != null) {
                                    btnBlockingSpeak.setImageResource(R.drawable.ic_volume_off);
                                }
                            });
                        }

                        @Override
                        public void onDone(String utteranceId) {
                            runOnUiThread(() -> {
                                if (btnBlockingSpeak != null) {
                                    btnBlockingSpeak.setImageResource(R.drawable.ic_volume_up);
                                }
                            });
                        }

                        @Override
                        public void onError(String utteranceId) {
                            runOnUiThread(() -> {
                                if (btnBlockingSpeak != null) {
                                    btnBlockingSpeak.setImageResource(R.drawable.ic_volume_up);
                                }
                            });
                        }
                    });
                }
            }
        });

        // Default active selection is Camera A
        selectedView = ivCamera;

        // Setup Drag touch listeners
        tvActorA.setOnTouchListener(getDragTouchListener());
        tvActorB.setOnTouchListener(getDragTouchListener());
        tvPropTable.setOnTouchListener(getDragTouchListener());
        ivCamera.setOnTouchListener(getDragTouchListener());
        ivCameraB.setOnTouchListener(getDragTouchListener());
        ivCameraC.setOnTouchListener(getDragTouchListener());

        // Setup Tap selection listeners to switch rotation target
        setupSelectionClick(tvActorA, "Actor A");
        setupSelectionClick(tvActorB, "Actor B");
        setupSelectionClick(tvPropTable, "Prop Table");
        setupSelectionClick(ivCamera, "Camera A");
        setupSelectionClick(ivCameraB, "Camera B");
        setupSelectionClick(ivCameraC, "Camera C");

        // Active Camera index click listeners
        btnCamA.setOnClickListener(v -> setActiveCamera(0));
        btnCamB.setOnClickListener(v -> setActiveCamera(1));
        btnCamC.setOnClickListener(v -> setActiveCamera(2));

        // Prop Toggle listener
        btnToggleProp.setOnClickListener(v -> {
            tableActive = !tableActive;
            if (tableActive) {
                tvPropTable.setVisibility(View.VISIBLE);
                btnToggleProp.setText("- Remove Table");
                btnToggleProp.setTextColor(Color.WHITE);
                btnToggleProp.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor("#FF5252")));
            } else {
                tvPropTable.setVisibility(View.GONE);
                btnToggleProp.setText("+ Add Table");
                btnToggleProp.setTextColor(Color.parseColor("#212121"));
                btnToggleProp.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor("#E0E0E0")));
                if (selectedView == tvPropTable) {
                    selectElement(ivCamera, "Camera A");
                }
            }
            updateCanvasAndAnalysis();
        });

        // Rotation Seekbar listener
        sbRotation.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser && selectedView != null) {
                    setRotationForView(selectedView, progress);
                    tvAngleValue.setText(progress + "°");
                    updateCanvasAndAnalysis();
                }
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        // Timeline controls
        btnRecord.setOnClickListener(v -> {
            isRecording = !isRecording;
            if (isRecording) {
                btnRecord.setText("Stop");
                btnRecord.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor("#FFC107")));
                tvRecordStatus.setText("Recording... Drag elements to record paths");
            } else {
                btnRecord.setText("Record");
                btnRecord.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor("#FF5252")));
                tvRecordStatus.setText("Recording stopped. Paths saved.");
            }
        });

        btnPlay.setOnClickListener(v -> playRecordedAnimation());
        btnClearPath.setOnClickListener(v -> {
            pathA.clear();
            pathB.clear();
            blueprintCanvas.setPaths(null, null);
            tvRecordStatus.setText("Paths cleared");
        });

        // Presets Click handlers
        presetOts.setOnClickListener(v -> applyOtsPreset());
        presetStandoff.setOnClickListener(v -> applyStandoffPreset());
        presetInterrogation.setOnClickListener(v -> applyInterrogationPreset());

        // Default placements on layout render
        canvasContainer.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            @Override
            public void onLayoutChange(View v, int left, int top, int right, int bottom,
                                       int oldLeft, int oldTop, int oldRight, int oldBottom) {
                int width = right - left;
                int height = bottom - top;
                if (width > 0 && height > 0) {
                    applyDefaultPositions(width, height);
                    canvasContainer.removeOnLayoutChangeListener(this);
                }
            }
        });

        // Staging Quiz Navigation
        btnQuiz.setOnClickListener(v -> {
            Intent intent = new Intent(DirectorBlockingActivity.this, QuizActivity.class);
            VideoLesson blockQuizLesson = new VideoLesson(
                    103,
                    "Actors Staging & Blocking Quiz",
                    "", "",
                    "Staging & Blocking Quiz",
                    "",
                    generateBlockingQuestions()
            );
            intent.putExtra("video_lesson", blockQuizLesson);
            intent.putExtra("category", "Direction");
            startActivity(intent);
            finish();
        });

        // Support loading preset from Intent (for chat integration)
        String intentPreset = getIntent().getStringExtra("apply_preset");
        if (intentPreset != null) {
            canvasContainer.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
                @Override
                public void onLayoutChange(View v, int left, int top, int right, int bottom,
                                           int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    if (right - left > 0 && bottom - top > 0) {
                        if ("ots".equals(intentPreset)) {
                            applyOtsPreset();
                        } else if ("standoff".equals(intentPreset)) {
                            applyStandoffPreset();
                        } else if ("interrogation".equals(intentPreset)) {
                            applyInterrogationPreset();
                        }
                        canvasContainer.removeOnLayoutChangeListener(this);
                    }
                }
            });
        }
    }

    private void applyDefaultPositions(int width, int height) {
        tvActorA.setX(width * 0.3f - tvActorA.getWidth() / 2f);
        tvActorA.setY(height * 0.35f - tvActorA.getHeight() / 2f);
        rotActorA = 90f;
        tvActorA.setRotation(90f);

        tvActorB.setX(width * 0.7f - tvActorB.getWidth() / 2f);
        tvActorB.setY(height * 0.35f - tvActorB.getHeight() / 2f);
        rotActorB = 270f;
        tvActorB.setRotation(270f);

        tvPropTable.setX(width * 0.5f - tvPropTable.getWidth() / 2f);
        tvPropTable.setY(height * 0.35f - tvPropTable.getHeight() / 2f);

        // Cameras
        ivCamera.setX(width * 0.5f - ivCamera.getWidth() / 2f);
        ivCamera.setY(height * 0.75f - ivCamera.getHeight() / 2f);
        rotCamera[0] = 0f;
        ivCamera.setRotation(0f);

        ivCameraB.setX(width * 0.25f - ivCameraB.getWidth() / 2f);
        ivCameraB.setY(height * 0.65f - ivCameraB.getHeight() / 2f);
        rotCamera[1] = 45f;
        ivCameraB.setRotation(45f);

        ivCameraC.setX(width * 0.75f - ivCameraC.getWidth() / 2f);
        ivCameraC.setY(height * 0.65f - ivCameraC.getHeight() / 2f);
        rotCamera[2] = 315f;
        ivCameraC.setRotation(315f);

        activeCameraIndex = 0;
        selectElement(ivCamera, "Camera A");
        updateCanvasAndAnalysis();
    }

    private void setupSelectionClick(View view, String name) {
        view.setOnClickListener(v -> selectElement(view, name));
    }

    private void selectElement(View view, String name) {
        // Highlight selection visually or update labels
        selectedView = view;
        tvSelectedLabel.setText("Rotate Selected: " + name);
        int rotation = (int) getRotationForView(view);
        sbRotation.setProgress(rotation);
        tvAngleValue.setText(rotation + "°");
    }

    private float getRotationForView(View view) {
        if (view == tvActorA) return rotActorA;
        if (view == tvActorB) return rotActorB;
        if (view == tvPropTable) return rotProp;
        if (view == ivCamera) return rotCamera[0];
        if (view == ivCameraB) return rotCamera[1];
        if (view == ivCameraC) return rotCamera[2];
        return 0;
    }

    private void setRotationForView(View view, float rotation) {
        view.setRotation(rotation);
        if (view == tvActorA) rotActorA = rotation;
        else if (view == tvActorB) rotActorB = rotation;
        else if (view == tvPropTable) rotProp = rotation;
        else if (view == ivCamera) rotCamera[0] = rotation;
        else if (view == ivCameraB) rotCamera[1] = rotation;
        else if (view == ivCameraC) rotCamera[2] = rotation;
    }

    private void setActiveCamera(int index) {
        activeCameraIndex = index;
        
        // Reset tab designs
        btnCamA.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor("#E0E0E0")));
        btnCamA.setTextColor(Color.parseColor("#212121"));
        btnCamB.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor("#E0E0E0")));
        btnCamB.setTextColor(Color.parseColor("#212121"));
        btnCamC.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor("#E0E0E0")));
        btnCamC.setTextColor(Color.parseColor("#212121"));

        if (index == 0) {
            btnCamA.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor("#1976D2")));
            btnCamA.setTextColor(Color.WHITE);
            selectElement(ivCamera, "Camera A");
        } else if (index == 1) {
            btnCamB.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor("#BB86FC")));
            btnCamB.setTextColor(Color.parseColor("#121212"));
            selectElement(ivCameraB, "Camera B");
        } else if (index == 2) {
            btnCamC.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor("#03DAC6")));
            btnCamC.setTextColor(Color.parseColor("#121212"));
            selectElement(ivCameraC, "Camera C");
        }
        updateCanvasAndAnalysis();
    }

    private View.OnTouchListener getDragTouchListener() {
        return new View.OnTouchListener() {
            private float dX, dY;
            private boolean moved = false;

            @Override
            public boolean onTouch(View view, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        dX = view.getX() - event.getRawX();
                        dY = view.getY() - event.getRawY();
                        moved = false;
                        break;
                    case MotionEvent.ACTION_MOVE:
                        float newX = event.getRawX() + dX;
                        float newY = event.getRawY() + dY;

                        int parentWidth = canvasContainer.getWidth();
                        int parentHeight = canvasContainer.getHeight();

                        if (newX < 0) newX = 0;
                        if (newX > parentWidth - view.getWidth()) newX = parentWidth - view.getWidth();
                        if (newY < 0) newY = 0;
                        if (newY > parentHeight - view.getHeight()) newY = parentHeight - view.getHeight();

                        view.setX(newX);
                        view.setY(newY);
                        moved = true;
                        
                        updateCanvasAndAnalysis();
                        break;
                    case MotionEvent.ACTION_UP:
                        if (!moved) {
                            view.performClick(); // Trigger selection click
                        }
                        break;
                    default:
                        return false;
                }
                return true;
            }
        };
    }

    private void updateCanvasAndAnalysis() {
        // Collect coordinates
        float ax = tvActorA.getX() + tvActorA.getWidth() / 2f;
        float ay = tvActorA.getY() + tvActorA.getHeight() / 2f;

        float bx = tvActorB.getX() + tvActorB.getWidth() / 2f;
        float by = tvActorB.getY() + tvActorB.getHeight() / 2f;

        float px = tvPropTable.getX() + tvPropTable.getWidth() / 2f;
        float py = tvPropTable.getY() + tvPropTable.getHeight() / 2f;

        // Camera positions
        cameraX[0] = ivCamera.getX() + ivCamera.getWidth() / 2f;
        cameraY[0] = ivCamera.getY() + ivCamera.getHeight() / 2f;

        cameraX[1] = ivCameraB.getX() + ivCameraB.getWidth() / 2f;
        cameraY[1] = ivCameraB.getY() + ivCameraB.getHeight() / 2f;

        cameraX[2] = ivCameraC.getX() + ivCameraC.getWidth() / 2f;
        cameraY[2] = ivCameraC.getY() + ivCameraC.getHeight() / 2f;

        // active camera reference
        float cx = cameraX[activeCameraIndex];
        float cy = cameraY[activeCameraIndex];
        float activeRot = rotCamera[activeCameraIndex];

        // 1. Sync values to custom Blueprint canvas
        blueprintCanvas.updateCoordinates(ax, ay, rotActorA, bx, by, rotActorB,
                cameraX, cameraY, rotCamera, activeCameraIndex, px, py, tableActive);

        // 2. Sync values to PIP Viewfinder View
        viewfinderPreview.updateScene(ax, ay, bx, by, px, py, tableActive, cx, cy, activeRot);

        // 3. Path recorder saving coordinates if recording
        if (isRecording && !isPlaying) {
            pathA.add(new float[]{ax, ay});
            pathB.add(new float[]{bx, by});
            blueprintCanvas.setPaths(pathA, pathB);
        }

        // Geometric Calculations for Staging Analysis
        float distAB = (float) Math.sqrt(Math.pow(bx - ax, 2) + Math.pow(by - ay, 2));
        float midX = (ax + bx) / 2f;
        float midY = (ay + by) / 2f;
        float distCam = (float) Math.sqrt(Math.pow(cx - midX, 2) + Math.pow(cy - midY, 2));

        // 180° Rule math: Active camera check relative to initial line side
        float crossProduct = (bx - ax) * (cy - ay) - (by - ay) * (cx - ax);
        boolean currentSideIsPositive = (crossProduct >= 0);

        if (!hasInitializedSide) {
            initialSideIsPositive = currentSideIsPositive;
            hasInitializedSide = true;
        }

        StringBuilder analysis = new StringBuilder();
        boolean isTamil = "TA".equals(currentLanguageCode);
        boolean hasViolation = (currentSideIsPositive != initialSideIsPositive);

        // Set Title based on language and violation
        if (hasViolation) {
            tvTitle.setText(isTamil ? "⚠️ 180° விதி மீறல்!" : "⚠️ 180° Rule Violation!");
            tvTitle.setTextColor(Color.parseColor("#FF5252"));
            if (isTamil) {
                analysis.append("⚠️ எச்சரிக்கை: கேமரா 180° விதியை மீறி எதிர் பக்கத்திற்குச் சென்றுவிட்டது! இதைப் பயன்படுத்தினால் நடிகர்கள் திடீரெனத் தங்களின் திசையை மாற்றிப் பார்ப்பது போல் தோன்றும், இது பார்வையாளர்களைக் குழப்பமடையச் செய்யும்.\n\n");
            } else {
                analysis.append("⚠️ WARNING: Active Camera crossed the 180° Axis of Action! Cutting to this camera will make characters swap screen directions, confusing the audience. Shift active camera back over the red line.\n\n");
            }
        } else {
            tvTitle.setText(isTamil ? "காட்சி அமைப்பு பகுப்பாய்வு" : "Staging & Blocking Analysis");
            tvTitle.setTextColor(Color.parseColor("#1976D2"));
        }

        // 1. Actor Proximity Staging
        if (isTamil) {
            if (distAB < 200) {
                analysis.append(String.format("👥 நெருக்கம்: நெருக்கமான அமைப்பு (தூரம்: %.0fpx). கதாபாத்திரங்கள் மிக அருகில் உள்ளனர், இது நெருக்கம் அல்லது தீவிர உரையாடல்/மோதலைக் குறிக்கிறது.\n\n", distAB));
            } else if (distAB > 500) {
                analysis.append(String.format("👥 நெருக்கம்: தூரமான அமைப்பு (தூரம்: %.0fpx). கதாபாத்திரங்கள் தள்ளி நிற்பது அவர்களுக்குள் இருக்கும் மனவிலகல், பயம் அல்லது நம்பிக்கையின்மையைக் காட்டுகிறது.\n\n", distAB));
            } else {
                analysis.append(String.format("👥 நெருக்கம்: சமநிலையான அமைப்பு (தூரம்: %.0fpx). கதாபாத்திரங்கள் இயல்பான உரையாடல் தூரத்தில் உள்ளனர்.\n\n", distAB));
            }
        } else {
            if (distAB < 200) {
                analysis.append(String.format("👥 Proximity: Close Staging (Dist: %.0fpx). Characters are positioned near each other, indicating intimacy, high tension, or immediate confrontation.\n\n", distAB));
            } else if (distAB > 500) {
                analysis.append(String.format("👥 Proximity: Distant Staging (Dist: %.0fpx). Wide physical separation represents emotional distance, alienation, or distrust.\n\n", distAB));
            } else {
                analysis.append(String.format("👥 Proximity: Balanced Staging (Dist: %.0fpx). Standard conversational or cooperative spacing.\n\n", distAB));
            }
        }

        // 2. Active Camera Framing
        if (isTamil) {
            if (distCam < 250) {
                analysis.append(String.format("🎥 ஃபிரேமிங்: குளோஸ்-அப் ஷாட் (தூரம்: %.0fpx). கேமரா நடிகர்களுக்கு அருகில் உள்ளது, இது அவர்களின் முகபாவனைகளை அழுத்தமாகப் பதிவு செய்கிறது.\n\n", distCam));
            } else if (distCam > 550) {
                analysis.append(String.format("🎥 ஃபிரேமிங்: வைடு மாஸ்டர் ஷாட் (தூரம்: %.0fpx). நடிகர்களின் சுற்றுப்புற சூழல் மற்றும் அவர்கள் இருக்கும் இடத்தை அகலமாகக் காட்டுகிறது.\n\n", distCam));
            } else {
                analysis.append(String.format("🎥 ஃபிரேமிங்: மீடியம் ஷாட் (தூரம்: %.0fpx). நடிகர்களின் உரையாடல் மற்றும் உடல் அசைவுகளை இயல்பாகப் பதிவு செய்கிறது.\n\n", distCam));
            }
        } else {
            if (distCam < 250) {
                analysis.append(String.format("🎥 Framing: Close-Up Coverage (Dist: %.0fpx). Focuses on actor facial expressions and emotional intensity.\n\n", distCam));
            } else if (distCam > 550) {
                analysis.append(String.format("🎥 Framing: Wide Master Coverage (Dist: %.0fpx). Emphasizes the environment, spatial layout, and actor positions.\n\n", distCam));
            } else {
                analysis.append(String.format("🎥 Framing: Medium Shot Coverage (Dist: %.0fpx). Standard narrative coverage capturing dialogue and upper-body movements.\n\n", distCam));
            }
        }

        // 3. Eyeline Sight Vectors Alignment
        double angleToB = Math.toDegrees(Math.atan2(by - ay, bx - ax));
        double angleToA = Math.toDegrees(Math.atan2(ay - by, ax - bx));

        // Sight direction maps (0 is up, clockwise)
        double sightAngleA = rotActorA - 90;
        double sightAngleB = rotActorB - 90;

        double diffA = Math.abs((sightAngleA - angleToB + 180) % 360 - 180);
        double diffB = Math.abs((sightAngleB - angleToA + 180) % 360 - 180);

        boolean aLooksAtB = diffA < 30;
        boolean bLooksAtA = diffB < 30;

        if (isTamil) {
            if (aLooksAtB && bLooksAtA) {
                analysis.append("👁️ பார்வைக் கோடு: நேரடிப் பார்வை. கதாபாத்திரங்கள் நேருக்கு நேர் பார்ப்பது அவர்களுக்கிடையேயான ஈர்ப்பு, நம்பிக்கை அல்லது தீவிர மோதலைக் குறிக்கிறது.\n\n");
            } else if (aLooksAtB && !bLooksAtA) {
                analysis.append("👁️ பார்வைக் கோடு: ஒருதலைப்பட்சப் பார்வை (A -> B). நடிகர் A பார்க்கிறார், ஆனால் B வேறு திசையை நோக்குகிறார், இது புறக்கணிப்பு அல்லது ரகசிய கவனத்தை உணர்த்துகிறது.\n\n");
            } else if (!aLooksAtB && bLooksAtA) {
                analysis.append("👁️ பார்வைக் கோடு: ஒருதலைப்பட்சப் பார்வை (B -> A). நடிகர் B பார்க்கிறார், ஆனால் A தவிர்க்கிறார், இது தயக்கம் அல்லது ரகசிய எண்ணத்தை உணர்த்துகிறது.\n\n");
            } else {
                analysis.append("👁️ பார்வைக் கோடு: தவிர்க்கப்பட்ட பார்வை. இருவரும் ஒருவரை ஒருவர் பார்க்காமல் வேறு திசைகளைப் பார்ப்பது பெரும் மனவிலகல் அல்லது தனிமையைக் காட்டுகிறது.\n\n");
            }
        } else {
            if (aLooksAtB && bLooksAtA) {
                analysis.append("👁️ Sightlines: Direct Eye Contact. Establishes strong psychological connection, trust, or mutual confrontation.\n\n");
            } else if (aLooksAtB && !bLooksAtA) {
                analysis.append("👁️ Sightlines: Unrequited gaze (A to B). Actor A looks at B, but B is looking away, signifying avoidance, secret focus, or tension.\n\n");
            } else if (!aLooksAtB && bLooksAtA) {
                analysis.append("👁️ Sightlines: Unrequited gaze (B to A). Actor B looks at A, but A is avoiding contact, signifying alienation or hidden thoughts.\n\n");
            } else {
                analysis.append("👁️ Sightlines: Avoided Eye Contact. Both actors look away, highlighting deep emotional division or independent focus.\n\n");
            }
        }

        // 4. Props Barrier check
        if (tableActive) {
            float distATable = (float) Math.sqrt(Math.pow(px - ax, 2) + Math.pow(py - ay, 2));
            float distBTable = (float) Math.sqrt(Math.pow(px - bx, 2) + Math.pow(py - by, 2));

            // Calculate distance from Table center to the line segment AB
            float lineLen = distAB;
            boolean isBetween = false;
            if (lineLen > 0) {
                float u = (((px - ax) * (bx - ax)) + ((py - ay) * (by - ay))) / (lineLen * lineLen);
                if (u >= 0 && u <= 1) {
                    float ix = ax + u * (bx - ax);
                    float iy = ay + u * (by - ay);
                    float distToLine = (float) Math.sqrt(Math.pow(px - ix, 2) + Math.pow(py - iy, 2));
                    if (distToLine < 80) {
                        isBetween = true;
                    }
                }
            }

            if (isTamil) {
                if (isBetween) {
                    analysis.append("📦 பொருட்கள்: மேஜை ஒரு காட்சித் தடையாகும் (Staging Barrier). இருவருக்கும் நடுவே மேஜை இருப்பது தொழில்முறை தூரம், உத்தியோகபூர்வ பேச்சுவார்த்தை அல்லது அதிகாரப் போட்டியைக் குறிக்கிறது.");
                } else if (distATable < 120 && distBTable < 120) {
                    analysis.append("📦 பொருட்கள்: இருவரும் மேஜைக்கு அருகில் கூடி ஒரு திட்டத்தைக் கலந்தாலோசிப்பது அல்லது கூட்டு ஆர்வத்தை வெளிப்படுத்துவதைக் குறிக்கிறது.");
                } else if (distATable < 120) {
                    analysis.append("📦 பொருட்கள்: நடிகர் A மேஜைக்கு அருகில் நின்று தன் கட்டுப்பாட்டை அல்லது ஆதிக்கத்தை வெளிப்படுத்துகிறார்.");
                } else if (distBTable < 120) {
                    analysis.append("📦 பொருட்கள்: நடிகர் B மேஜைக்கு அருகில் நின்று தன் கட்டுப்பாட்டை வெளிப்படுத்துகிறார்.");
                } else {
                    analysis.append("📦 பொருட்கள்: மேஜை காட்சியில் உள்ளது ஆனால் தள்ளி வைக்கப்பட்டுள்ளது, உரையாடலை நேரடியாகப் பாதிக்கவில்லை.");
                }
            } else {
                if (isBetween) {
                    analysis.append("📦 Props: Table acts as a Staging Barrier. Positioning a table between actors highlights professional distance, formal negotiations, or a power standoff.");
                } else if (distATable < 120 && distBTable < 120) {
                    analysis.append("📦 Props: Both actors are gathered near the table, suggesting collaboration, joint planning, or shared interest in an object.");
                } else if (distATable < 120) {
                    analysis.append("📦 Props: Actor A is anchored near the table, showcasing spatial dominance or using it as visual support.");
                } else if (distBTable < 120) {
                    analysis.append("📦 Props: Actor B is anchored near the table, showcasing spatial dominance or using it as visual support.");
                } else {
                    analysis.append("📦 Props: Table prop is active in the environment but set aside, not directly influencing the actors' immediate conversation.");
                }
            }
        } else {
            if (isTamil) {
                analysis.append("📦 பொருட்கள்: காட்சித் தடைகள் ஏதுமில்லை. கதாபாத்திரங்கள் நேரடியாக எவ்வித உடல் தடையுமின்றி உரையாடிக் கொள்கிறார்கள்.");
            } else {
                analysis.append("📦 Props: No physical props are currently blocking the workspace. Characters interact directly with no physical boundaries.");
            }
        }

        tvDescription.setText(analysis.toString());
    }
    private void playRecordedAnimation() {
        if (pathA.size() < 2) {
            tvRecordStatus.setText("No recorded path found! Move elements while recording.");
            return;
        }

        isPlaying = true;
        isRecording = false;
        btnRecord.setText("Record");
        btnRecord.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor("#FF5252")));
        
        playbackIndex = 0;
        tvRecordStatus.setText("Playing animation...");

        Runnable playbackRunnable = new Runnable() {
            @Override
            public void run() {
                if (playbackIndex < pathA.size() && isPlaying) {
                    float[] ptA = pathA.get(playbackIndex);
                    float[] ptB = pathB.get(playbackIndex);

                    tvActorA.setX(ptA[0] - tvActorA.getWidth() / 2f);
                    tvActorA.setY(ptA[1] - tvActorA.getHeight() / 2f);

                    tvActorB.setX(ptB[0] - tvActorB.getWidth() / 2f);
                    tvActorB.setY(ptB[1] - tvActorB.getHeight() / 2f);

                    updateCanvasAndAnalysis();
                    playbackIndex++;
                    playbackHandler.postDelayed(this, 100); // Playback speed (10 fps)
                } else {
                    isPlaying = false;
                    tvRecordStatus.setText("Playback Completed");
                }
            }
        };
        playbackHandler.post(playbackRunnable);
    }

    // Presets loaders
    private void applyOtsPreset() {
        if (canvasContainer.getWidth() == 0) return;
        int w = canvasContainer.getWidth();
        int h = canvasContainer.getHeight();

        // Clear recorded paths
        pathA.clear();
        pathB.clear();
        blueprintCanvas.setPaths(null, null);

        tvActorA.setX(w * 0.35f - tvActorA.getWidth() / 2f);
        tvActorA.setY(h * 0.35f - tvActorA.getHeight() / 2f);
        setRotationForView(tvActorA, 90f);

        tvActorB.setX(w * 0.65f - tvActorB.getWidth() / 2f);
        tvActorB.setY(h * 0.35f - tvActorB.getHeight() / 2f);
        setRotationForView(tvActorB, 270f);

        // Cameras
        ivCamera.setX(w * 0.28f - ivCamera.getWidth() / 2f);
        ivCamera.setY(h * 0.45f - ivCamera.getHeight() / 2f);
        setRotationForView(ivCamera, 65f);

        ivCameraB.setX(w * 0.72f - ivCameraB.getWidth() / 2f);
        ivCameraB.setY(h * 0.45f - ivCameraB.getHeight() / 2f);
        setRotationForView(ivCameraB, 295f);

        ivCameraC.setX(w * 0.5f - ivCameraC.getWidth() / 2f);
        ivCameraC.setY(h * 0.75f - ivCameraC.getHeight() / 2f);
        setRotationForView(ivCameraC, 0f);

        // Disable table
        tableActive = false;
        tvPropTable.setVisibility(View.GONE);
        btnToggleProp.setText("+ Add Table");
        btnToggleProp.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor("#2A2A2A")));

        setActiveCamera(0);
        tvRecordStatus.setText("Preset applied: Over-the-Shoulder dialog coverage");
    }

    private void applyStandoffPreset() {
        if (canvasContainer.getWidth() == 0) return;
        int w = canvasContainer.getWidth();
        int h = canvasContainer.getHeight();

        pathA.clear();
        pathB.clear();
        blueprintCanvas.setPaths(null, null);

        tvActorA.setX(w * 0.15f - tvActorA.getWidth() / 2f);
        tvActorA.setY(h * 0.3f - tvActorA.getHeight() / 2f);
        setRotationForView(tvActorA, 90f);

        tvActorB.setX(w * 0.85f - tvActorB.getWidth() / 2f);
        tvActorB.setY(h * 0.3f - tvActorB.getHeight() / 2f);
        setRotationForView(tvActorB, 270f);

        // Cameras
        ivCamera.setX(w * 0.5f - ivCamera.getWidth() / 2f);
        ivCamera.setY(h * 0.8f - ivCamera.getHeight() / 2f);
        setRotationForView(ivCamera, 0f); // Master wide camera

        ivCameraB.setX(w * 0.2f - ivCameraB.getWidth() / 2f);
        ivCameraB.setY(h * 0.55f - ivCameraB.getHeight() / 2f);
        setRotationForView(ivCameraB, 45f);

        ivCameraC.setX(w * 0.8f - ivCameraC.getWidth() / 2f);
        ivCameraC.setY(h * 0.55f - ivCameraC.getHeight() / 2f);
        setRotationForView(ivCameraC, 315f);

        tableActive = false;
        tvPropTable.setVisibility(View.GONE);
        btnToggleProp.setText("+ Add Table");
        btnToggleProp.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor("#2A2A2A")));

        setActiveCamera(0);
        tvRecordStatus.setText("Preset applied: Dramatic Standoff wide coverage");
    }

    private void applyInterrogationPreset() {
        if (canvasContainer.getWidth() == 0) return;
        int w = canvasContainer.getWidth();
        int h = canvasContainer.getHeight();

        pathA.clear();
        pathB.clear();
        blueprintCanvas.setPaths(null, null);

        tvActorA.setX(w * 0.5f - tvActorA.getWidth() / 2f);
        tvActorA.setY(h * 0.25f - tvActorA.getHeight() / 2f);
        setRotationForView(tvActorA, 180f); // Looking down

        tvActorB.setX(w * 0.5f - tvActorB.getWidth() / 2f);
        tvActorB.setY(h * 0.45f - tvActorB.getHeight() / 2f);
        setRotationForView(tvActorB, 0f); // Looking up standing

        tvPropTable.setX(w * 0.5f - tvPropTable.getWidth() / 2f);
        tvPropTable.setY(h * 0.35f - tvPropTable.getHeight() / 2f);
        tableActive = true;
        tvPropTable.setVisibility(View.VISIBLE);
        btnToggleProp.setText("- Remove Table");
        btnToggleProp.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor("#FF5252")));

        // Cameras
        ivCamera.setX(w * 0.32f - ivCamera.getWidth() / 2f);
        ivCamera.setY(h * 0.35f - ivCamera.getHeight() / 2f);
        setRotationForView(ivCamera, 90f); // Profile camera

        ivCameraB.setX(w * 0.5f - ivCameraB.getWidth() / 2f);
        ivCameraB.setY(h * 0.65f - ivCameraB.getHeight() / 2f);
        setRotationForView(ivCameraB, 0f); // Low angle looking up at B

        ivCameraC.setX(w * 0.68f - ivCameraC.getWidth() / 2f);
        ivCameraC.setY(h * 0.2f - ivCameraC.getHeight() / 2f);
        setRotationForView(ivCameraC, 225f); // High angle over-shoulder of A

        setActiveCamera(1); // Select Camera B (low angle view)
        tvRecordStatus.setText("Preset applied: Interrogation Room with table barrier");
    }

    private List<QuizQuestion> generateBlockingQuestions() {
        List<QuizQuestion> questions = new ArrayList<>();
        questions.add(new QuizQuestion(
                "What is the imaginary line connecting two interacting characters called?",
                Arrays.asList("The Gridline", "The Axis of Action (180° Line)", "The Focal Line", "The Staging Vector"),
                1
        ));
        questions.add(new QuizQuestion(
                "What happens visually if you cross the 180-degree line with a camera cut?",
                Arrays.asList("The image becomes blurry", "The actors appear to switch screen directions and look the wrong way", "The audio goes out of sync", "The shot becomes wider"),
                1
        ));
        questions.add(new QuizQuestion(
                "In staging terminology, placing characters physically far apart symbolizes what?",
                Arrays.asList("Romantic intimacy", "A dynamic action scene", "Emotional distance, alienation, or distrust", "Camera lens zoom"),
                2
        ));
        questions.add(new QuizQuestion(
                "Why would a director choose a Close staging (actors standing extremely close)?",
                Arrays.asList("To save camera battery", "To emphasize intimacy, secrets, or high-stakes confrontation", "To establish the weather", "To test actor heights"),
                1
        ));
        questions.add(new QuizQuestion(
                "What is 'Blocking'?",
                Arrays.asList("Editing audio tracks", "The physical placement and movement of actors and camera in a scene", "Writing script scene headings", "Casting secondary actors"),
                2
        ));
        return questions;
    }

    private void speakAnalysis() {
        if (tts == null) return;
        if (tts.isSpeaking()) {
            tts.stop();
            if (btnBlockingSpeak != null) {
                btnBlockingSpeak.setImageResource(R.drawable.ic_volume_up);
            }
            return;
        }
        String textToSpeak = tvDescription.getText().toString();
        if (textToSpeak.isEmpty()) return;

        boolean isTamil = "TA".equals(currentLanguageCode);
        int langResult;
        if (isTamil) {
            langResult = tts.setLanguage(new java.util.Locale("ta", "IN"));
        } else {
            langResult = tts.setLanguage(java.util.Locale.US);
        }

        if (langResult == TextToSpeech.LANG_MISSING_DATA || langResult == TextToSpeech.LANG_NOT_SUPPORTED) {
            // TTS language not supported fallback
        }

        Bundle params = new Bundle();
        params.putString(TextToSpeech.Engine.KEY_PARAM_UTTERANCE_ID, "BlockingSpeechId");
        
        // Play speech
        tts.speak(textToSpeak, TextToSpeech.QUEUE_FLUSH, params, "BlockingSpeechId");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        playbackHandler.removeCallbacksAndMessages(null);
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
    }
}

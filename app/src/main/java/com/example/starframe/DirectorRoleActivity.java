package com.example.starframe;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.media.AudioManager;
import android.media.ToneGenerator;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import android.speech.tts.TextToSpeech;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class DirectorRoleActivity extends AppCompatActivity {

    private TextView btnDop, btnCast, btnArt, btnSound, btnScript;
    private Button btnQuiz;
    private TextView tvDepName, tvDepDescription;
    private TextView tvBadComm, tvGoodComm;
    private TextView tvDirectorResp, tvCrewResp;
    private EditText etCustomThought;
    private Button btnDecodeCustom;
    private TextView activeSelectionButton = null;
    private TextView tvHeader;

    // Language switch & Illustration fields
    private Button btnLangEn, btnLangTa;
    private View layoutLanguageBadge;
    private View layoutLanguagePanel;
    private TextView tvActiveLangLabel;
    private TextView tvLangArrow;
    private ImageView ivIllustration;
    private boolean isTamil = false;
    private int currentDepartmentIndex = 0;
    private boolean isCustomThoughtMode = false;
    private String customThoughtInput = "";

    // Collapsible Bottom Card fields
    private TextView tvBottomToggle;
    private View layoutBottomContent;
    private View bottomCard;
    private boolean isBottomExpanded = true;

    // Voice-Over Text-To-Speech
    private TextToSpeech textToSpeech;

    // Simulators Views
    private View layoutDopSimulator, layoutSoundSimulator;
    private ImageView ivDopPreview;
    private TextView tvActiveFilter;
    private SeekBar sbColorGrade;
    private Button btnSoundWind, btnSoundFootsteps, btnSoundMusic;

    // ToneGenerator for Foley Sounds
    private ToneGenerator toneGenerator;

    private final List<DepartmentData> departmentsList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Edge-to-edge
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
        getWindow().setStatusBarColor(Color.TRANSPARENT);

        setContentView(R.layout.activity_director_role);

        // Top Header margin handling
        View header = findViewById(R.id.header_container);
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            androidx.core.graphics.Insets statusInsets = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.statusBars());
            header.setPadding(header.getPaddingLeft(), statusInsets.top, header.getPaddingRight(), header.getPaddingBottom());
            return insets;
        });

        // Populate bilingual datasets
        populateDepartmentsData();

        // Initialize Audio ToneGenerator
        try {
            toneGenerator = new ToneGenerator(AudioManager.STREAM_MUSIC, 100);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Initialize TextToSpeech engine
        textToSpeech = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                textToSpeech.setLanguage(isTamil ? new Locale("ta", "IN") : Locale.US);
                textToSpeech.setPitch(0.95f); // Cinematic slightly deep pitch
                textToSpeech.setSpeechRate(0.9f); // Dramatic slower pacing
            }
        });

        // Initialize general views
        ImageButton btnBack = findViewById(R.id.btn_back);
        tvHeader = findViewById(R.id.tvHeader);
        btnDop = findViewById(R.id.btn_dep_dop);
        btnCast = findViewById(R.id.btn_dep_cast);
        btnArt = findViewById(R.id.btn_dep_art);
        btnSound = findViewById(R.id.btn_dep_sound);
        btnScript = findViewById(R.id.btn_dep_script);
        btnQuiz = findViewById(R.id.btn_quiz);

        tvDepName = findViewById(R.id.tv_dep_name);
        tvDepDescription = findViewById(R.id.tv_dep_description);
        tvBadComm = findViewById(R.id.tv_bad_communication);
        tvGoodComm = findViewById(R.id.tv_good_communication);
        tvDirectorResp = findViewById(R.id.tv_director_responsibility);
        tvCrewResp = findViewById(R.id.tv_crew_responsibility);

        etCustomThought = findViewById(R.id.et_custom_thought);
        btnDecodeCustom = findViewById(R.id.btn_decode_custom);

        // Language toggle views
        btnLangEn = findViewById(R.id.btn_lang_en);
        btnLangTa = findViewById(R.id.btn_lang_ta);
        layoutLanguageBadge = findViewById(R.id.layout_language_badge);
        layoutLanguagePanel = findViewById(R.id.layout_language_panel);
        tvActiveLangLabel = findViewById(R.id.tv_active_lang_label);
        tvLangArrow = findViewById(R.id.tv_lang_arrow);
        ivIllustration = findViewById(R.id.iv_department_illustration);

        if (layoutLanguageBadge != null && layoutLanguagePanel != null) {
            layoutLanguageBadge.setOnClickListener(v -> {
                boolean show = layoutLanguagePanel.getVisibility() == View.GONE;
                // Smooth slide-down transition
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.KITKAT) {
                    android.transition.TransitionManager.beginDelayedTransition((android.view.ViewGroup) findViewById(android.R.id.content));
                }
                layoutLanguagePanel.setVisibility(show ? View.VISIBLE : View.GONE);
                if (tvLangArrow != null) {
                    tvLangArrow.setText(show ? " ^" : " v");
                }
            });
        }

        if (btnLangEn != null && btnLangTa != null) {
            btnLangEn.setOnClickListener(v -> setLanguage(false));
            btnLangTa.setOnClickListener(v -> setLanguage(true));
        }

        // Collapsible Bottom Card views
        tvBottomToggle = findViewById(R.id.tv_bottom_toggle);
        layoutBottomContent = findViewById(R.id.layout_bottom_content);
        bottomCard = findViewById(R.id.bottom_card);

        if (tvBottomToggle != null && layoutBottomContent != null) {
            tvBottomToggle.setOnClickListener(v -> {
                isBottomExpanded = !isBottomExpanded;
                // Smooth transition animation
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.KITKAT && bottomCard instanceof android.view.ViewGroup) {
                    android.transition.TransitionManager.beginDelayedTransition((android.view.ViewGroup) bottomCard);
                }
                layoutBottomContent.setVisibility(isBottomExpanded ? View.VISIBLE : View.GONE);
                tvBottomToggle.setText(isBottomExpanded ? "▲" : "▼");
            });
        }

        // Simulators Initializations
        layoutDopSimulator = findViewById(R.id.layout_dop_simulator);
        layoutSoundSimulator = findViewById(R.id.layout_sound_simulator);
        ivDopPreview = findViewById(R.id.iv_dop_preview);
        tvActiveFilter = findViewById(R.id.tv_active_filter);
        sbColorGrade = findViewById(R.id.sb_color_grade);

        btnSoundWind = findViewById(R.id.btn_sound_wind);
        btnSoundFootsteps = findViewById(R.id.btn_sound_footsteps);
        btnSoundMusic = findViewById(R.id.btn_sound_music);

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        // Setup Custom thought decoder
        if (btnDecodeCustom != null) {
            btnDecodeCustom.setOnClickListener(v -> {
                String input = etCustomThought.getText().toString().trim();
                if (input.isEmpty()) {
                    isCustomThoughtMode = false;
                    selectDepartment(currentDepartmentIndex);
                    return;
                }
                // Hide soft keyboard
                android.view.inputmethod.InputMethodManager imm = (android.view.inputmethod.InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
                if (imm != null && getCurrentFocus() != null) {
                    imm.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
                }
                customThoughtInput = input;
                isCustomThoughtMode = true;
                decodeCustomThought(input);
            });
        }

        // Tap to play Voice-Over
        View layoutGoodComm = findViewById(R.id.layout_good_communication);
        View.OnClickListener ttsClickListener = v -> {
            String speakText = tvGoodComm.getText().toString();
            if (!speakText.isEmpty() && textToSpeech != null) {
                speakText = speakText.replace("DOP:", " ")
                                     .replace("Sound:", " ")
                                     .replace("Cast:", " ")
                                     .replace("Art:", " ")
                                     .replace("Script:", " ")
                                     .replace("ஒலி:", " ")
                                     .replace("நடிப்பு:", " ")
                                     .replace("கலை:", " ")
                                     .replace("தொடர்ச்சி:", " ")
                                     .replace("•", "");
                
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
                    textToSpeech.speak(speakText, TextToSpeech.QUEUE_FLUSH, null, "VoiceOverId");
                } else {
                    textToSpeech.speak(speakText, TextToSpeech.QUEUE_FLUSH, null);
                }
                Toast.makeText(this, isTamil ? "சினிமா வாய்ஸ்-ஓவர் ஒலிக்கிறது..." : "Playing Cinematic Voice-Over...", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, isTamil ? "ஆடியோ சாதனம் தயாராகிறது..." : "Voice-over player is initializing...", Toast.LENGTH_SHORT).show();
            }
        };

        if (layoutGoodComm != null) {
            layoutGoodComm.setOnClickListener(ttsClickListener);
        }
        if (tvGoodComm != null) {
            tvGoodComm.setOnClickListener(ttsClickListener);
        }

        // Setup Color Grading Slider logic
        sbColorGrade.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                applyColorFilter(progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
        applyColorFilter(10); // initial RAW profile

        // Setup Foley Soundboard Tone triggers
        btnSoundWind.setOnClickListener(v -> playFoleyTone(ToneGenerator.TONE_CDMA_PIP, 250, isTamil ? "காற்றின் ஒலி சேர்க்கப்பட்டது!" : "Wind sound effect cued!"));
        btnSoundFootsteps.setOnClickListener(v -> playFoleyTone(ToneGenerator.TONE_PROP_ACK, 100, isTamil ? "காலடிச் சத்தம் இயக்கப்பட்டது!" : "Footstep Foley triggered!"));
        btnSoundMusic.setOnClickListener(v -> playFoleyTone(ToneGenerator.TONE_DTMF_D, 300, isTamil ? "செலோ இசை ஒலிக்கிறது!" : "Melancholic cello cue played!"));

        // Department Click Listeners
        btnDop.setOnClickListener(v -> selectDepartment(0));
        btnCast.setOnClickListener(v -> selectDepartment(1));
        btnArt.setOnClickListener(v -> selectDepartment(2));
        btnSound.setOnClickListener(v -> selectDepartment(3));
        btnScript.setOnClickListener(v -> selectDepartment(4));

        // Setup Quiz navigation
        btnQuiz.setOnClickListener(v -> {
            Intent intent = new Intent(DirectorRoleActivity.this, QuizActivity.class);
            VideoLesson roleQuizLesson = new VideoLesson(
                    101,
                    isTamil ? "இயக்குநரின் பணி வினாடி வினா" : "Role of a Film Director Quiz",
                    "", "",
                    isTamil ? "ஊடாடும் இயக்குநர் வினாடி வினா" : "Interactive Director Role Quiz",
                    "",
                    generateRoleQuestions()
            );
            intent.putExtra("video_lesson", roleQuizLesson);
            intent.putExtra("category", "Direction");
            startActivity(intent);
            finish();
        });

        // Set default language state
        setLanguage(false);

        // Set default selection
        selectDepartment(0);
    }

    private void populateDepartmentsData() {
        departmentsList.add(new DepartmentData(
                "🎥 Cinematography (DOP) Department",
                "🎥 ஒளிப்பதிவுத் துறை (DOP)",
                "The Director of Photography (DOP) is the director's visual collaborator. They translate script emotions into camera angles, lenses, composition, and lighting. A director must communicate the emotional subtext (e.g., 'this character is feeling trapped') rather than technical values (e.g., 'use a 24mm lens'). The DOP then chooses the right gear (lenses, lights, dollies) to achieve that feeling.",
                "ஒளிப்பதிவாளர் (DOP) இயக்குநரின் காட்சிக் கூட்டாளி ஆவார். அவர் திரைக்கதையின் உணர்ச்சிகளை கேமரா கோணங்கள், லென்ஸ்கள், கம்போசிஷன் மற்றும் விளக்குகள் மூலமாக காட்சியாக மாற்றுகிறார். இயக்குநர் தொழில்நுட்ப மதிப்புகளைக் கூறாமல் (எ.கா. '24மிமீ லென்ஸ் போடுங்கள்'), காட்சியின் உணர்ச்சியை மட்டும் விவரிக்க வேண்டும் (எ.கா. 'இந்த கதாபாத்திரம் சிக்கிக்கொண்டது போல் உணர வேண்டும்'). ஒளிப்பதிவாளர் அதற்கு ஏற்றவாறு சரியான கேமரா மற்றும் விளக்கு அமைப்புகளைத் தேர்ந்தெடுத்து அந்த உணர்வை உருவாக்குவார்.",
                "\"Make the scene look sad and lonely.\"",
                "\"காட்சியை சோகமாகவும் தனிமையாகவும் காட்டுங்கள்.\"",
                "DOP: \"Let's use cool temperature grading (blues), low-key lighting with high shadow contrast, and place the subject off-center with massive negative space.\"",
                "DOP: \"காட்சியில் நீல நிற குளிர்ச்சியைப் பயன்படுத்துவோம், குறைந்த வெளிச்சம் மற்றும் அடர்ந்த நிழல்களோடு, கதாபாத்திரத்தை ஒரு மூலையில் வைத்து தனிமையைக் காட்டுவோம்.\"",
                "• Establish the visual style, color palette, and lighting reference during pre-production.\n• Collaborate with the DOP to draw storyboards and compose the daily shot list.\n• Approve camera movement decisions (e.g., pan, tilt, tracking shots, or handheld dynamic style).\n• Establish the psychological intent of camera placement (e.g., low angles to represent power, high angles for vulnerability).",
                "• படத்தின் ஒட்டுமொத்த காட்சி பாணி, வண்ணத் திட்டங்கள் மற்றும் குறிப்புகளை முன்கூட்டியே திட்டமிடுதல்.\n• ஒளிப்பதிவாளருடன் இணைந்து காட்சிப் பலகைகள் (Storyboards) மற்றும் தினசரி ஷாட் பட்டியலை வரைதல்.\n• கேமராவின் அசைவுகளை (டோலி, ஹேண்ட்ஹெல்டு, ட்ராக்கிங்) அங்கீகரித்தல்.\n• கேமரா வைப்பதன் உளவியல் நோக்கத்தை முடிவு செய்தல் (எ.கா. அதிகாரத்தைக் காட்ட லோ-ஆங்கிள், பலவீனத்தைக் காட்ட ஹை-ஆங்கிள்).",
                "• Operating the physical camera body, rigging heavy tripods, and setting up gear safety lines.\n• Setting up light stands, hanging lighting fixtures, and configuring electric power supply units on set.\n• Manually pulling focus rings on the lens during dynamic camera movement (Focus Puller's job).\n• Determining exact light bulb wattages and electrical power requirements on set.",
                "• கேமராவை இயக்குவது, ஹெவி முக்காலி ஸ்டாண்டுகளை அமைப்பது மற்றும் பாதுகாப்பு உபகரணங்களை நிர்வகிப்பது.\n• விளக்குகள் மற்றும் எலக்ட்ரிக் பவர் சப்ளை யூனிட்களை அமைப்பது.\n• கேமரா நகரும் போது லென்ஸின் போக்கஸ் வளையத்தை கைகளால் மாற்றி போக்கஸை நிலைநிறுத்துவது (Focus Puller-ன் வேலை).\n• விளக்குகளின் வாட்டேஜ் மற்றும் மின்னோட்டத் தேவைகளைத் துல்லியமாகக் கணக்கிடுவது.",
                R.drawable.img_dop
        ));
        
        departmentsList.add(new DepartmentData(
                "🎭 Cast / Actors Department",
                "🎭 நடிகர் மற்றும் நடிப்புத் துறை",
                "Directing actors is about guiding performances. A director must give action-oriented motivation notes rather than result-based instructions. Result-directing (e.g., 'cry more', 'be angrier') makes performances stiff and unnatural. Instead, use active verbs or psychological subtext (e.g., 'speak as if you are keeping a deep secret'). The actor will naturally show the correct physical emotions.",
                "நடிகர்களை இயக்குவது என்பது அவர்களின் நடிப்பை வழிநடத்துவதாகும். அவர்களுக்கு கத்தவோ அல்லது அழவோ சொல்லாமல், அவர்களின் கதாபாத்திர உணர்வுகளைப் புரிய வைக்க வேண்டும். வெறும் ரிசல்ட்-டைரக்ஷன் (எ.கா. 'இன்னும் அதிகமாக அழு', 'கோபப்படு') நடிப்பைக் செயற்கையாக மாற்றும். அதற்குப் பதிலாக, கதாபாத்திர நோக்கங்களை விவரிக்க வேண்டும் (எ.கா. 'உங்களுக்குள் ஒரு பெரிய ரகசியத்தை மறைத்து வைத்திருப்பது போல் பேசுங்கள்'). அப்போதுதான் நடிகர் இயல்பான நடிப்பை வெளிப்படுத்துவார்.",
                "\"Kavin, be angrier in this scene. Shout more!\"",
                "\"கவின், இந்த காட்சியில் இன்னும் கோபமாக இருங்கள். சத்தமாக கத்துங்கள்!\"",
                "Cast: \"Kavin, try delivering the lines as if you are accusing him of betrayal. You have been holding this secret for years.\"",
                "நடிப்பு: \"கவின், அவரிடம் உங்கள் துரோகத்தை வெளிப்படுத்துவது போல் வசனத்தைப் பேசுங்கள். இந்த ரகசியத்தை நீங்கள் பல வருடங்களாக மறைத்து வைத்திருக்கிறீர்கள்.\"",
                "• Define character backstories, motivations, and emotional beats for each scene.\n• Direct block actions and physical staging on set (Blocking actors).\n• Give psychological performance notes (adjusting subtext and intention).\n• Conduct rehearsals during pre-production to align character growth.",
                "• கதாபாத்திரங்களின் பின்னணி, நோக்கங்கள் மற்றும் ஒவ்வொரு காட்சியின் உணர்ச்சி அலைகளை வரையறுத்தல்.\n• படப்பிடிப்பில் நடிகர்களின் நடமாட்டம் (Blocking) மற்றும் இருப்பிடங்களை வழிநடத்துதல்.\n• நடிகர்களுக்கு கதாபாத்திரத்தின் உள் உணர்வுகளைப் புரிய வைத்தல் (துணை வசனங்கள் மற்றும் நோக்கம்).\n• கதாபாத்திர வளர்ச்சியை ஒருங்கிணைக்க தயாரிப்பிற்கு முந்தைய ஒத்திகைகளை நடத்துதல்.",
                "• Teaching actors basic dialog lines or repeating setups mechanically.\n• Forcing actors to match a physical visual trick without explanation.\n• Micro-managing actor physical expressions without character justification.\n• Providing personal feedback unrelated to the character's performance.",
                "• நடிகர்களுக்கு எளிய வசனங்களை அல்லது காட்சிகளை மனப்பாடம் செய்ய வைப்பது.\n• எந்த விளக்கமும் இல்லாமல் நடிகர்களை முக பாவனைகளை மாற்ற கட்டாயப்படுத்துவது.\n• கதாபாத்திர காரணங்கள் இல்லாமல் நடிகர்களின் அசைவுகளை மைக்ரோ மேனேஜ் செய்வது.\n• கதாபாத்திரத்தின் நடிப்பிற்கு தொடர்பில்லாத தனிப்பட்ட கருத்துக்களை வழங்குவது.",
                R.drawable.img_cast
        ));

        departmentsList.add(new DepartmentData(
                "🎨 Art & Production Design Department",
                "🎨 கலை மற்றும் தயாரிப்பு வடிவமைப்புத் துறை",
                "The Art and Production Design Department designs and builds the physical environment (sets, colors, costumes, and props) of the movie. The director collaborates to choose color palettes that visually support the subtext. For example, warm colors can show comfort or nostalgia, while cold/industrial colors show isolation. Directors approve mood boards but leave the building, painting, and sewing to the art crew.",
                "கலை மற்றும் தயாரிப்பு வடிவமைப்புத் துறை திரைப்படத்தின் உலகத்தை (அரங்குகள், வண்ணங்கள், ஆடைகள் மற்றும் பொருட்கள்) உருவாக்குகிறது. கதையைத் தாங்கும் வண்ணங்கள், பொருட்கள் (Props) மற்றும் அரங்கு வடிவமைப்பு ஆகியவற்றைத் தேர்ந்தெடுக்க இயக்குநர் கலை இயக்குநருடன் இணைந்து பணியாற்ற வேண்டும். சூடான வண்ணங்கள் ஆறுதலையும், வைப்ரன்ட் வண்ணங்கள் மகிழ்ச்சியையும், குளிர்ந்த வண்ணங்கள் தனிமையையும் காட்டும். இயக்குநர் வண்ணத் திட்டங்களை அங்கீகரிக்க வேண்டுமே தவிர, அரங்கு அமைப்பது, வண்ணம் பூசுவது போன்ற வேலைகளை படக்குழுவிடம் விட்டுவிட வேண்டும்.",
                "\"Make the villain's room look scary.\"",
                "\"வில்லனின் அறையை மிகவும் பயமுறுத்துவது போல் மாற்றுங்கள்.\"",
                "Art: \"Let's paint the walls dark charcoal gray, add sharp geometric props, and put a single vintage lamp on the heavy mahogany desk.\"",
                "கலை: \"சுவர்களுக்கு அடர்ந்த கரி நிறத்தைப் பூசுவோம், கூர்மையான வடிவியல் பொருள்களை வைப்போம், மேலும் கனமான மேஜையில் ஒரு பழைய விளக்கை வைப்போம்.\"",
                "• Approve set color palette boards, texture plans, and visual mood boards.\n• Approve key story props that drive the plot (e.g. a key, a watch, a book).\n• Decide the overall aesthetic style of sets, props, and costumes.\n• Conduct set walkthroughs to verify visual depth and framing opportunities.",
                "• வண்ண தட்டுகள் (Mood boards) மற்றும் அரங்கு வண்ணங்களை அங்கீகரிப்பது.\n• கதையை நகர்த்தும் முக்கிய பொருள்களை (எ.கா. சாவி, கடிகாரம்) தேர்ந்தெடுப்பது.\n• உடைகள் மற்றும் அரங்கின் ஒட்டுமொத்த அழகியல் பாணியை முடிவு செய்வது.\n• காட்சியின் ஆழம் மற்றும் பிரேமிங்கை சரிபார்க்க செட்களை பார்வையிடுதல்.",
                "• Painting walls, constructing wooden panels, or building furniture setups manually.\n• Sewing costumes, making custom alterations, or sorting fabric colors.\n• Sourcing minor background props or managing art department tools.\n• Carrying set walls or physically rigging background objects.",
                "• சுவர்களுக்கு வண்ணம் தீட்டுவது அல்லது மேஜை நாற்காலிகளை உருவாக்குவது.\n• உடைகளைத் தையல் செய்வது அல்லது துணிகளைத் தேர்ந்தெடுப்பது.\n• பின்னணியில் இருக்கும் சிறிய பொருள்களைத் தேடி எடுத்து வருவது.\n• செட் சுவர்களைச் சுமப்பது அல்லது பின்னணிப் பொருட்களை அமைப்பது.",
                R.drawable.img_art
        ));

        departmentsList.add(new DepartmentData(
                "🔊 Sound & Music Department",
                "🔊 ஒலி மற்றும் இசைத் துறை",
                "Sound and music are 50% of the theatrical film experience. The director collaborates with the composer and sound designer to craft the auditory landscape (Foley sounds, ambient noises, dialogue levels, and original scores). Directors communicate emotional cues and silence beats (e.g., 'this scene needs absolute silence before the crash') and let the sound crew handle the recording, editing, and mixing.",
                "திரைப்படம் அனுபவத்தில் 50% ஒலியால் உருவாக்கப்படுகிறது. இசையமைப்பாளர் மற்றும் ஒலி வடிவமைப்பாளருடன் இணைந்து காட்சிக்கான பின்னணி ஒலியை (Foley ஒலிகள், இயற்கை ஒலிகள், வசன அளவு மற்றும் பின்னணி இசை) இயக்குநர் வடிவமைக்க வேண்டும். இயக்குநர் காட்சியின் முக்கிய அமைதி மற்றும் உணர்ச்சித் தருணங்களை விவரித்து, ஒலிப்பதிவு, எடிட்டிங் மற்றும் மிக்ஸிங் வேலைகளை ஒலித் துறைப் படக்குழுவிடம் ஒப்படைக்க வேண்டும்.",
                "\"Put some cool music in the background during the walk.\"",
                "\"அவர் நடக்கும்போது பின்னணியில் ஏதேனும் ஒரு நல்ல இசையைப் போடுங்கள்.\"",
                "Sound: \"Let's add a slow, low-frequency cello track, mixed with heavy Foley footsteps and high-contrast ambient wind sounds.\"",
                "ஒலி: \"இங்கே ஒரு மெதுவான, குறைந்த அதிர்வெண் கொண்ட செலோ (Cello) இசையைச் சேர்ப்போம், கனமான காலடி சத்தம் மற்றும் காற்றின் ஒலியையும் இணைப்போம்.\"",
                "• Define the emotional intent and cues for original musical scores.\n• Approve ambient noise layers and Foley focus highlights (e.g., wind speed, floor creaks).\n• Finalize sound mix levels (balancing Dialogue vs Sound Effects vs Music).\n• Decide the visual placement of sound sources to match screen space.",
                "• பாடல்கள் மற்றும் பின்னணி இசைக்கான உணர்ச்சிகளை விவரிப்பது.\n• பின்னணி இயற்கை ஒலிகள் மற்றும் ஃபூலி (Foley) ஒலிகளை அங்கீகரிப்பது (எ.கா. காற்றின் வேகம், தரை சத்தம்).\n• ஒலியின் இறுதி கலவையை (Sound Mix) உறுதி செய்வது (வசனம் vs பின்னணி இசை).\n• காட்சிகளின் இருப்பிடங்களுக்கு ஏற்ப ஒலியின் திசைகளைத் திட்டமிடுதல்.",
                "• Composing musical notes, recording foley sounds, or creating sound effects.\n• Editing audio tracks in DAWs or applying reverb plug-ins.\n• Holding microphone boom poles on set or managing field recorders.\n• Setting up soundproofing panels or wiring audio systems.",
                "• இசையை உருவாக்குவது அல்லது ஒலி விளைவுகளைப் பதிவு செய்வது.\n• மென்பொருளில் ஆடியோ டிராக்குகளை எடிட் செய்வது.\n• மைக்ரோஃபோன் பூம் கம்பிகளைப் பிடிப்பது.\n• ஒலித் தடுப்பு பேனல்களை அல்லது ஆடியோ வயர்களை அமைப்பது.",
                R.drawable.img_sound
        ));

        departmentsList.add(new DepartmentData(
                "📝 Script Supervisor & Continuity",
                "📝 திரைக்கதை மேற்பார்வை மற்றும் தொடர்ச்சி",
                "The Script Supervisor (or Continuity) is the director's safeguard on set. They track every take, write down director notes, and monitor visual continuity (e.g., checking if an actor held a glass in the left hand in the wide shot, so they match it in the close-up). They also ensure the camera lines do not cross the 180-degree line of action, ensuring that shots will edit together smoothly in the editing room.",
                "திரைக்கதை மேற்பார்வையாளர் (தொடர்ச்சி) படப்பிடிப்பு தளத்தில் இயக்குநரின் முக்கிய ஆலோசகர் ஆவார். அவர் ஒவ்வொரு டேக்கையும் கண்காணித்து, இயக்குநரின் குறிப்புகளை எழுதி, காட்சியின் தொடர்ச்சியை உறுதி செய்கிறார் (எ.கா. வைடு ஷாட்டில் நடிகர் இடது கையில் கண்ணாடி டம்ளரை வைத்திருந்தாரா என்று சரிபார்த்தல், அப்போதுதான் குளோஸ்-அப் ஷாட்டில் அதை சரியாகப் பொருத்த முடியும்). மேலும் கேமரா கோணங்கள் 180 டிகிரி விதியை மீறாமல் இருப்பதையும் கண்காணித்து, எடிட்டிங்கில் காட்சிகள் சரியாகப் பொருந்த உதவுகிறார்.",
                "\"Hope all these scene cuts will edit fine.\"",
                "\"இந்த காட்சிகள் எடிட்டிங்கில் சரியாகப் பொருந்தும் என்று நம்புகிறேன்.\"",
                "Script: \"Check if the actor held the glass in their left hand during the wide shot so that we match it in the close-up cut.\"",
                "தொடர்ச்சி: \"வைடு ஷாட்டில் நடிகர் இடது கையில் கண்ணாடி டம்ளரை வைத்திருந்தாரா என்று சரிபார்க்கவும், அப்போதுதான் குளோஸ்-அப் ஷாட்டில் அதை சரியாகப் பொருத்த முடியும்.\"",
                "• Review continuity sheets and reports before altering camera setups.\n• Confirm screen directions (obeying the 180-degree rule) during character blocking.\n• Track script dialog lines covered in finished takes to ensure no missing cuts.\n• Approve the daily editor log sheet compiled by the supervisor.",
                "• கேமரா கோணத்தை மாற்றும் முன் தொடர்ச்சி குறிப்புகள் மற்றும் அறிக்கைகளைச் சரிபார்த்தல்.\n• காட்சியின் Blocking-ன் போது திரை திசையை (180 டிகிரி விதி) உறுதி செய்தல்.\n• எடுக்கப்பட்ட காட்சிகளில் வசனங்கள் விடுபடாமல் இருக்கக் கண்காணித்தல்.\n• தினசரி எடிட்டர் லாக் ஷீட்டை அங்கீகரிப்பது.",
                "• Writing daily script supervisor logs or formatting shot sheets.\n• Holding the physical clapperboard (slate) or adjusting scene numbers.\n• Running scene times manually or organizing editor bins.\n• Taking visual photos of actor costumes for continuity records.",
                "• தினசரி திரைக்கதை மேற்பார்வை பதிவுகளை (Log sheets) எழுதுவது.\n• கிளாப்பர் போர்டைப் (Slate) பிடிப்பது அல்லது காட்சி எண்களை மாற்றுவது.\n• காட்சியின் நேரத்தை அளவிடுவது அல்லது எடிட்டிங் கோப்புகளை ஒழுங்கமைப்பது.\n• நடிகர்களின் உடைகளைத் தொடர்ச்சிக்காகப் புகைப்படம் எடுப்பது.",
                R.drawable.img_script
        ));
    }

    private void selectDepartment(int index) {
        if (index < 0 || index >= departmentsList.size()) return;
        currentDepartmentIndex = index;

        DepartmentData data = departmentsList.get(index);
        TextView targetButton;
        if (index == 0) targetButton = btnDop;
        else if (index == 1) targetButton = btnCast;
        else if (index == 2) targetButton = btnArt;
        else if (index == 3) targetButton = btnSound;
        else targetButton = btnScript;

        // Reset old button style (Pill Normal)
        if (activeSelectionButton != null) {
            activeSelectionButton.setBackgroundResource(R.drawable.bg_dept_tab_normal);
            activeSelectionButton.setTextColor(Color.parseColor("#212121"));
        }

        // Highlight new button (Pill Active)
        activeSelectionButton = targetButton;
        activeSelectionButton.setBackgroundResource(R.drawable.bg_dept_tab_active);
        activeSelectionButton.setTextColor(Color.WHITE);

        // Update illustration image
        if (ivIllustration != null) {
            ivIllustration.setImageResource(data.imgResId);
        }

        // Check if we are in custom thought mode
        if (isCustomThoughtMode) {
            decodeCustomThought(customThoughtInput);
        } else {
            // Update text fields based on language setting
            tvDepName.setText(isTamil ? data.nameTa : data.nameEn);
            tvDepDescription.setText(isTamil ? data.descTa : data.descEn);
            tvBadComm.setText(isTamil ? data.badCommTa : data.badCommEn);
            tvGoodComm.setText(isTamil ? data.goodCommTa : data.goodCommEn);
            tvDirectorResp.setText(isTamil ? data.dirRespTa : data.dirRespEn);
            tvCrewResp.setText(isTamil ? data.crewRespTa : data.crewRespEn);
        }

        // Toggle Simulators visibility based on selected department
        if (targetButton == btnDop) {
            layoutDopSimulator.setVisibility(View.VISIBLE);
            layoutSoundSimulator.setVisibility(View.GONE);
        } else if (targetButton == btnSound) {
            layoutSoundSimulator.setVisibility(View.VISIBLE);
            layoutDopSimulator.setVisibility(View.GONE);
        } else {
            layoutDopSimulator.setVisibility(View.GONE);
            layoutSoundSimulator.setVisibility(View.GONE);
        }
    }

    private void setLanguage(boolean tamil) {
        isTamil = tamil;
        if (isTamil) {
            if (btnLangTa != null) {
                btnLangTa.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#1976D2")));
                btnLangTa.setTextColor(Color.WHITE);
            }
            if (btnLangEn != null) {
                btnLangEn.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#E0E0E0")));
                btnLangEn.setTextColor(Color.parseColor("#212121"));
            }
            if (tvActiveLangLabel != null) {
                tvActiveLangLabel.setText("தமிழ்");
            }
            if (textToSpeech != null) {
                textToSpeech.setLanguage(new Locale("ta", "IN"));
            }
        } else {
            if (btnLangEn != null) {
                btnLangEn.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#1976D2")));
                btnLangEn.setTextColor(Color.WHITE);
            }
            if (btnLangTa != null) {
                btnLangTa.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#E0E0E0")));
                btnLangTa.setTextColor(Color.parseColor("#212121"));
            }
            if (tvActiveLangLabel != null) {
                tvActiveLangLabel.setText("EN");
            }
            if (textToSpeech != null) {
                textToSpeech.setLanguage(Locale.US);
            }
        }

        // Auto-collapse the language selection panel
        if (layoutLanguagePanel != null) {
            layoutLanguagePanel.setVisibility(View.GONE);
        }
        if (tvLangArrow != null) {
            tvLangArrow.setText(" v");
        }

        updateUiLanguage();
    }

    private void updateUiLanguage() {
        if (isTamil) {
            tvHeader.setText("இயக்குநரின் துறை கட்டளை மையம்");
            TextView tvInstructions = findViewById(R.id.tv_instructions);
            if (tvInstructions != null) tvInstructions.setText("கட்டளையிட ஒரு துறையைத் தேர்ந்தெடுக்கவும்");
            
            btnDop.setText("🎥 DOP (கேமரா)");
            btnCast.setText("🎭 நடிப்பு (நடிகர்கள்)");
            btnArt.setText("🎨 கலை (அரங்குகள்)");
            btnSound.setText("🔊 ஒலி/இசை");
            btnScript.setText("📝 தொடர்ச்சி");
            
            TextView tvDecoderTitle = findViewById(R.id.tv_decoder_title);
            if (tvDecoderTitle != null) tvDecoderTitle.setText("🗣️ படக்குழு தகவல் தொடர்பு குறியீட்டு நீக்கி");
            
            etCustomThought.setHint("சொந்த எண்ணத்தை உள்ளிடவும் (எ.கா. 'காதல்')");
            btnDecodeCustom.setText("விளக்கு");
            
            TextView tvInsteadOf = findViewById(R.id.tv_instead_of_label);
            if (tvInsteadOf != null) tvInsteadOf.setText("இப்படி கூறுவதற்கு பதிலாக:");
            
            TextView tvTranslateTo = findViewById(R.id.tv_translate_to_label);
            if (tvTranslateTo != null) tvTranslateTo.setText("தொழில்முறை படக்குழு மொழியில் மொழிபெயர்க்கவும்:");
            
            TextView tvTapVoiceOver = findViewById(R.id.tv_tap_voiceover_label);
            if (tvTapVoiceOver != null) tvTapVoiceOver.setText("🔊 வாய்ஸ்-ஓவரை இயக்க பெட்டியைத் தட்டவும்");
            
            TextView tvDoLabel = findViewById(R.id.tv_do_label);
            if (tvDoLabel != null) tvDoLabel.setText("✅ உங்கள் பொறுப்பு (இயக்குநரின் பணி)");
            
            TextView tvDontLabel = findViewById(R.id.tv_dont_label);
            if (tvDontLabel != null) tvDontLabel.setText("❌ உங்கள் பணி அல்ல (படக்குழுவின் பணி)");
            
            TextView tvBottomTitle = findViewById(R.id.tv_bottom_title);
            if (tvBottomTitle != null) tvBottomTitle.setText("கப்பலின் கேப்டன்");
            
            TextView tvBottomDesc = findViewById(R.id.tv_bottom_desc);
            if (tvBottomDesc != null) tvBottomDesc.setText("இயக்குநர் அனைவரையும் ஒருங்கிணைக்கிறார், ஆனால் குறுக்கிடுவதில்லை என்பதைப் புரிந்து கொள்ளுங்கள். ஒவ்வொரு துறைக்கும் வரம்புகள் உள்ளன. உங்கள் மேலாண்மைத் திறனைச் சோதித்துப் பாருங்கள்.");
            
            btnQuiz.setText("இயக்குநர் பணி வினாடி வினா எடு");
        } else {
            tvHeader.setText("Director's Department Command");
            TextView tvInstructions = findViewById(R.id.tv_instructions);
            if (tvInstructions != null) tvInstructions.setText("SELECT A DEPARTMENT TO COMMAND");
            
            btnDop.setText("🎥 DOP (Camera)");
            btnCast.setText("🎭 Cast (Actors)");
            btnArt.setText("🎨 Art (Sets)");
            btnSound.setText("🔊 Sound/Music");
            btnScript.setText("📝 Continuity");
            
            TextView tvDecoderTitle = findViewById(R.id.tv_decoder_title);
            if (tvDecoderTitle != null) tvDecoderTitle.setText("🗣️ CREW COMMUNICATION DECODER");
            
            etCustomThought.setHint("Type custom thought (e.g. 'romantic')");
            btnDecodeCustom.setText("Decode");
            
            TextView tvInsteadOf = findViewById(R.id.tv_instead_of_label);
            if (tvInsteadOf != null) tvInsteadOf.setText("Instead of saying:");
            
            TextView tvTranslateTo = findViewById(R.id.tv_translate_to_label);
            if (tvTranslateTo != null) tvTranslateTo.setText("Translate to professional crew language:");
            
            TextView tvTapVoiceOver = findViewById(R.id.tv_tap_voiceover_label);
            if (tvTapVoiceOver != null) tvTapVoiceOver.setText("🔊 Tap box to play Voice-Over");
            
            TextView tvDoLabel = findViewById(R.id.tv_do_label);
            if (tvDoLabel != null) tvDoLabel.setText("✅ YOUR RESPONSIBILITY (DIRECTOR'S JOB)");
            
            TextView tvDontLabel = findViewById(R.id.tv_dont_label);
            if (tvDontLabel != null) tvDontLabel.setText("❌ NOT YOUR JOB (DOP'S JOB)");
            
            TextView tvBottomTitle = findViewById(R.id.tv_bottom_title);
            if (tvBottomTitle != null) tvBottomTitle.setText("The Captain of the Ship");
            
            TextView tvBottomDesc = findViewById(R.id.tv_bottom_desc);
            if (tvBottomDesc != null) tvBottomDesc.setText("Understand that a director coordinates but does not micro-manage. Each department has its boundaries. Test your crew management knowledge.");
            
            btnQuiz.setText("Take Director's Role Quiz");
        }
        
        // Refresh display of the current selected department or custom deconstruction
        if (isCustomThoughtMode) {
            decodeCustomThought(customThoughtInput);
        } else {
            selectDepartment(currentDepartmentIndex);
        }
    }

    private void applyColorFilter(int progress) {
        ColorMatrix matrix = new ColorMatrix();
        if (progress <= 25) {
            tvActiveFilter.setText("RAW FLAT LOG (0-25%)");
            matrix.setSaturation(0.12f);
            float[] colorScale = {
                0.85f, 0, 0, 0, 20,
                0, 0.85f, 0, 0, 20,
                0, 0, 0.85f, 0, 20,
                0, 0, 0, 1f, 0
            };
            matrix.postConcat(new ColorMatrix(colorScale));
        } else if (progress <= 50) {
            tvActiveFilter.setText("REC.709 STANDARD (26-50%)");
            matrix.setSaturation(1.0f);
        } else if (progress <= 75) {
            tvActiveFilter.setText("WARM GOLDEN HOUR (51-75%)");
            matrix.setSaturation(1.35f);
            float[] colorScale = {
                1.15f, 0, 0, 0, 15,
                0, 0.95f, 0, 0, 5,
                0, 0, 0.8f, 0, -10,
                0, 0, 0, 1f, 0
            };
            matrix.postConcat(new ColorMatrix(colorScale));
        } else {
            tvActiveFilter.setText("TEAL & ORANGE COLD (76-100%)");
            matrix.setSaturation(1.4f);
            float[] colorScale = {
                1.2f, 0, 0, 0, 10,
                0, 1.05f, 0, 0, 10,
                0, 0, 1.25f, 0, 20,
                0, 0, 0, 1f, 0
            };
            matrix.postConcat(new ColorMatrix(colorScale));
        }
        ivDopPreview.setColorFilter(new ColorMatrixColorFilter(matrix));
    }

    private void playFoleyTone(int type, int duration, String toastMsg) {
        if (toneGenerator != null) {
            toneGenerator.startTone(type, duration);
        }
        Toast.makeText(this, toastMsg, Toast.LENGTH_SHORT).show();
    }

    private void decodeCustomThought(String input) {
        String lower = input.toLowerCase();

        // Deselect current department buttons for Custom Thought Mode
        if (activeSelectionButton != null) {
            activeSelectionButton.setBackgroundResource(R.drawable.bg_dept_tab_normal);
            activeSelectionButton.setTextColor(Color.parseColor("#212121"));
            activeSelectionButton = null;
        }

        // Hide simulators for general Custom thought unless it triggers Sound/DOP specifically
        layoutDopSimulator.setVisibility(View.GONE);
        layoutSoundSimulator.setVisibility(View.GONE);

        tvDepName.setText(isTamil ? "💡 சொந்த எண்ணம் பகுப்பாய்வு செய்யப்பட்டது" : "💡 Custom Thought Deconstructed");
        tvDepDescription.setText(isTamil ? 
                "பகுப்பாய்வு செய்யப்படுகிறது: \"" + input + "\"\n\nவெவ்வேறு துறைகள் இந்த எண்ணத்தை எவ்வாறு தங்களின் தொழில்முறை வேலைகளாக மாற்றுகின்றன என்று பார்ப்போம்." :
                "Deconstructing: \"" + input + "\"\n\nLet's see how different crew departments translate this directorial thought into actual set work.");
        tvBadComm.setText("\"" + input + "\"");

        // Keywords lists (English + Tamil script + Romanized Tamil)
        List<String> sadTerms = Arrays.asList("sad", "depress", "lonely", "pain", "alone", "sorrow", "grief", "gloomy", "heartbreak", "bored",
                "சோக", "அழு", "தனிமை", "வலி", "வருத்த", "கவலை", "துயர", "sogam", "sogama", "azhugai", "thanimai", "vali", "sogamaa", "sohama", "soham", "kavalai", "kavalaya", "valikuthu");
        List<String> happyTerms = Arrays.asList("happy", "joy", "fun", "excite", "cheerful", "bright", "sunny", "celebrate", "dancing", "energetic", "party", "silly",
                "மகிழ", "சந்தோ", "சிரி", "கொண்டா", "ஆனந்த", "santhosam", "magizhchi", "sirippu", "kondattam", "santhoshama", "santhoshamaa", "happly");
        List<String> romanticTerms = Arrays.asList("romantic", "love", "date", "kiss", "intimate", "couple", "passion", "hug", "marriage", "propose", "soft", "sweet",
                "காதல்", "முத்த", "அன்பு", "கொஞ்சு", "kadhal", "mutham", "anbu", "kathal", "lovea", "loves");
        List<String> scaryTerms = Arrays.asList("scary", "horror", "fear", "spooky", "tense", "suspense", "creepy", "dead", "blood", "threat", "terrifying", "nightmare",
                "பய", "பேய்", "மிரட்ட", "இருட்டு", "அச்ச", "bayam", "pei", "iruttu", "bayangaram", "bayama", "bayangara", "pesasu");
        List<String> actionTerms = Arrays.asList("action", "fast", "speed", "dynamic", "jump", "danger", "blast", "explode", "explosion",
                "சண்டை", "ஓட", "வேக", "உதை", "அடி", "பற", "sandai", "ottam", "vegam", "adi", "uthai", "sanda", "adithadi", "flight", "fightu");
        List<String> angryTerms = Arrays.asList("angry", "mad", "furious", "yell", "shout", "anger", "rage", "screaming",
                "கோப", "ஆத்திர", "கத்து", "அலறு", "kobam", "aathiram", "kathu", "kobama", "kovam", "kovama", "kovamaa");
        List<String> mysteriousTerms = Arrays.asList("mysterious", "secret", "hide", "shadowy", "hidden", "riddle", "suspenseful",
                "இரகசிய", "மறை", "புதிர்", "சந்தேக", "ragasiyam", "marai", "pudhir", "ragasiya", "marma", "marmama");
        List<String> epicTerms = Arrays.asList("epic", "heroic", "grand", "cool", "powerful", "brave", "war", "battle",
                "பிரம்மாண்ட", "வீர", "போர்", "கெத்து", "mass", "por", "veera", "brammanda", "brammandama", "getha");

        List<String> runTerms = Arrays.asList("run", "chase", "escape", "flee", "running", "chasing", "escaping");
        List<String> fightTerms = Arrays.asList("fight", "punch", "hit", "kick", "shoot", "kill", "fighting", "punching", "kicking", "shooting", "killing");
        List<String> talkTerms = Arrays.asList("talk", "speak", "discuss", "chat", "say", "dialogue", "whisper", "talking", "speaking", "discussing", "whispering");
        List<String> walkTerms = Arrays.asList("walk", "stroll", "wander", "walking", "strolling", "wandering");
        List<String> cryTerms = Arrays.asList("cry", "weep", "sob", "crying", "weeping", "sobbing");
        List<String> laughTerms = Arrays.asList("laugh", "smile", "laughing", "smiling");

        List<String> ghostTerms = Arrays.asList("ghost", "monster", "creature", "demon", "shadow", "spirit");
        List<String> vehicleTerms = Arrays.asList("car", "bike", "truck", "vehicle", "train", "bus", "driving");
        List<String> objectTerms = Arrays.asList("gun", "knife", "weapon", "letter", "phone", "key", "ring", "watch", "glass", "cup", "object", "mirror", "book", "sword");

        List<String> nightTerms = Arrays.asList("night", "darkness", "dark", "evening", "midnight");
        List<String> rainTerms = Arrays.asList("rain", "storm", "thunder", "wind", "cloud", "raining", "windy");
        List<String> forestTerms = Arrays.asList("forest", "woods", "outdoor", "jungle", "nature", "tree", "garden");
        List<String> indoorTerms = Arrays.asList("room", "house", "inside", "interior", "office", "school", "classroom", "kitchen", "bedroom");

        boolean isSad = containsAny(lower, sadTerms);
        boolean isHappy = containsAny(lower, happyTerms);
        boolean isRomantic = containsAny(lower, romanticTerms);
        boolean isScary = containsAny(lower, scaryTerms);
        boolean isAction = containsAny(lower, actionTerms);
        boolean isAngry = containsAny(lower, angryTerms);
        boolean isMysterious = containsAny(lower, mysteriousTerms);
        boolean isEpic = containsAny(lower, epicTerms);

        boolean isRunning = containsAny(lower, runTerms);
        boolean isFighting = containsAny(lower, fightTerms);
        boolean isTalking = containsAny(lower, talkTerms);
        boolean isWalking = containsAny(lower, walkTerms);
        boolean isCrying = containsAny(lower, cryTerms);
        boolean isLaughing = containsAny(lower, laughTerms);

        boolean isGhost = containsAny(lower, ghostTerms);
        boolean isVehicle = containsAny(lower, vehicleTerms);
        boolean isObject = containsAny(lower, objectTerms);

        boolean isNight = containsAny(lower, nightTerms);
        boolean isRain = containsAny(lower, rainTerms);
        boolean isForest = containsAny(lower, forestTerms);
        boolean isIndoor = containsAny(lower, indoorTerms);

        // Smart dynamic components (English & Tamil)
        String finalShotEn = "a Medium Shot (MS)";
        String finalShotTa = "ஒரு மீடியம் ஷாட் (MS)";

        String finalMovementEn = "a static camera lock-off";
        String finalMovementTa = "ஒரு நிலையான கேமரா லாக்-ஆஃப்";

        String finalLightingEn = "naturalistic three-point lighting";
        String finalLightingTa = "இயற்கையான த்ரீ-பாயிண்ட் வெளிச்சம்";

        String finalColorEn = "Rec.709 standard colors";
        String finalColorTa = "Rec.709 தரநிலை வண்ணங்கள்";

        String finalAmbienceEn = "clean room tone";
        String finalAmbienceTa = "தெளிவான அறை ஒலியமைப்பு";

        String finalFoleyEn = "subtle clothes rustling";
        String finalFoleyTa = "ஆடைகளின் அசைவு ஒலி";

        String stagingNoteEn = "Position the characters comfortably and guide them to deliver lines naturally.";
        String stagingNoteTa = "கதாபாத்திரங்களை வசதியாக இருத்தி, வசனங்களை இயல்பாகப் பேச வழிநடத்துங்கள்.";

        String crewNoteEn = "Position soft diffuse lights and capture clean room tone.";
        String crewNoteTa = "மென்மையான விளக்குகளை அமைத்து, தெளிவான அறை ஒலியமைப்பைப் பதிவு செய்யுங்கள்.";

        // Apply mood configurations
        if (isSad) {
            finalShotEn = "a Wide Shot (WS) with massive negative space";
            finalShotTa = "அதிக இடைவெளி கொண்ட வைடு ஷாட் (WS)";
            
            finalLightingEn = "cool, flat, soft light with overcast sky motivation";
            finalLightingTa = "மேகமூட்டமான வானத்தை ஒத்த தட்டையான மென்மையான நீல விளக்குகள்";
            
            finalColorEn = "desaturated cold blues";
            finalColorTa = "குறைந்த செறிவு கொண்ட குளிர் நீல வண்ணங்கள்";
            
            finalAmbienceEn = "melancholic cello drone";
            finalAmbienceTa = "சோகமான செலோ (Cello) பின்னணி இசை";
            
            stagingNoteEn = "Place the character in vast empty spaces, guiding the actor to internalize pain.";
            stagingNoteTa = "கதாபாத்திரத்தை ஒரு பெரிய வெற்று இடத்தில் வைக்கவும், நடிகரின் உள் உணர்வுகளை வெளிக்கொணரவும்.";
            
            crewNoteEn = "Apply a desaturated blue LUT and mix atmospheric rain tracks.";
            crewNoteTa = "குளிர் நீல வண்ண தட்டை (LUT) அமைத்து, பின்னணியில் மழையின் ஒலியை இணைக்கவும்.";
        }
        if (isHappy) {
            finalShotEn = "a medium shot with organic 50mm framing";
            finalShotTa = "ஒரு இயல்பான 50 மிமீ லென்ஸ் கொண்ட மீடியம் ஷாட்";
            
            finalLightingEn = "bright high-key soft lighting";
            finalLightingTa = "நிழல்கள் இல்லாத பிரகாசமான மென்மையான விளக்குகள்";
            
            finalColorEn = "highly saturated warm colors";
            finalColorTa = "அதிக செறிவு கொண்ட பிரகாசமான சூடான வண்ணங்கள்";
            
            finalAmbienceEn = "upbeat acoustic tunes";
            finalAmbienceTa = "துடிப்பான அக்வஸ்டிக் கிதார் பின்னணி இசை";
            
            stagingNoteEn = "Encourage swift dialogue pacing, keeping character movements lively.";
            stagingNoteTa = "நடிகர்களின் வசன உச்சரிப்பை வேகமாகவும், சுறுசுறுப்பாகவும் வைத்திருக்கவும்.";
            
            crewNoteEn = "Set up large diffuse softboxes and clean background hums.";
            crewNoteTa = "பெரிய சாஃப்ட்பாக்ஸ் விளக்குகளை அமைக்கவும் மற்றும் எடிட்டிங்கில் பின்னணி சத்தத்தை நீக்கவும்.";
        }
        if (isRomantic) {
            finalShotEn = "a Close-Up (CU) with shallow depth of field (85mm lens)";
            finalShotTa = "குறைந்த ஆழம் கொண்ட ஒரு குளோஸ்-அப் ஷாட் (85 மிமீ லென்ஸ்)";
            
            finalLightingEn = "soft, warm golden backlighting (rim light) to create a glowing halo";
            finalLightingTa = "கதாபாத்திரங்களைச் சுற்றி ஒளிரும் சூடான பொன்னிற பின்னணி வெளிச்சம்";
            
            finalColorEn = "warm golden-hour hues and soft contrast";
            finalColorTa = "பொன்னிற மாலை நேர வண்ணங்கள் மற்றும் மென்மையான கான்ட்ராஸ்ட்";
            
            finalAmbienceEn = "soft piano chords";
            finalAmbienceTa = "மென்மையான பியானோ பின்னணி இசை";
            
            stagingNoteEn = "Place the actors close in frame, directing them to deliver lines softly.";
            stagingNoteTa = "நடிகர்களை மிக நெருக்கமாக வைத்து, வசனங்களை மெதுவாகவும் உணர்வுபூர்வமாகவும் பேசச் செய்யவும்.";
            
            crewNoteEn = "Pull focus carefully between characters and set soft hair rim lights.";
            crewNoteTa = "போக்கஸை கவனமாக மாற்றவும், மற்றும் கதாபாத்திரங்களின் தலைமுடிக்கு மென்மையான ரிம் விளக்குகளை அமைக்கவும்.";
        }
        if (isScary) {
            finalShotEn = "a low-angle wide shot (18mm lens) to distort perspectives";
            finalShotTa = "அதிர்ச்சியை ஏற்படுத்தக்கூடிய ஒரு லோ-ஆங்கிள் வைடு ஷாட் (18 மிமீ லென்ஸ்)";
            
            finalLightingEn = "unnatural bottom-up uplighting to cast long shadows upward";
            finalLightingTa = "முகத்தில் விசித்திரமான நிழல்களை உருவாக்கும் கீழ்நோக்கிய விளக்குகள்";
            
            finalColorEn = "cold desaturated greens and deep shadows";
            finalColorTa = "குளிர்ந்த பச்சை வண்ணங்கள் மற்றும் அடர்ந்த நிழல்கள்";
            
            finalAmbienceEn = "low sub-bass drone and screeching strings";
            finalAmbienceTa = "திடீர் அதிர்ச்சியூட்டும் இசை மற்றும் குறைந்த சத்தமுடைய பேஸ் ஒலிகள்";
            
            stagingNoteEn = "Place characters in shadow regions, instructing the actor to express paranoia.";
            stagingNoteTa = "கதாபாத்திரங்களை நிழலான இடங்களில் நிறுத்தி, அவர்களின் பயத்தை அசைவுகளின் மூலம் வெளிப்படுத்தச் செய்யவும்.";
            
            crewNoteEn = "Mix high-pitched squeaks and sub-bass drones; rig under-eye key lights.";
            crewNoteTa = "பயமுறுத்தும் ஒலிகளை மிக்ஸ் செய்யவும், மற்றும் கீழ்நோக்கிய விளக்குகளை அமைக்கவும்.";
        }
        if (isAction) {
            finalShotEn = "a close-up framing with a high shutter speed to eliminate motion blur";
            finalShotTa = "வேகமான அசைவுகளைக் காட்டும் ஒரு குளோஸ்-அப் ஷாட்";
            
            finalMovementEn = "handheld tracking shots and rapid visual cuts";
            finalMovementTa = "கைப்பிடி கேமரா (Handheld) அசைவுகள் மற்றும் வேகமான கட்ஸ்";
            
            finalAmbienceEn = "punchy mid-range impacts";
            finalAmbienceTa = "வேகமான டிரம்ஸ் இசை மற்றும் கனமான மூச்சு ஒலிகள்";
            
            finalFoleyEn = "heavy breathing and running footsteps";
            finalFoleyTa = "கனமான காலடி சத்தம் மற்றும் மூச்சு வாங்கும் ஒலி";
            
            stagingNoteEn = "Set up choreography paths with the stunt coordinator; approve fast cutting rates.";
            stagingNoteTa = "ஸ்டண்ட் மாஸ்டருடன் இணைந்து சண்டை அசைவுகளைத் திட்டமிடவும்; எடிட்டிங்கில் வேகமான கட்ஸை அங்கீகரிக்கவும்.";
            
            crewNoteEn = "Run with a gimbal/stabilizer next to actors; sync punch/fall audio cues.";
            crewNoteTa = "கிம்பல் அல்லது ஹேண்ட்ஹெல்டுடன் ஓடவும்; அடிதடி ஒலிகளைச் சரியாக இணைக்கவும்.";
        }
        if (isAngry) {
            finalShotEn = "a tight Close-Up (CU) to emphasize facial tension";
            finalShotTa = "முக இறுக்கத்தைக் காட்டும் ஒரு நெருக்கமான குளோஸ்-அப் ஷாட்";
            
            finalLightingEn = "harsh side-lighting (chiaroscuro)";
            finalLightingTa = "முகத் தசைகளின் இறுக்கத்தைக் காட்டும் கடுமையான பக்கவாட்டு விளக்குகள்";
            
            finalColorEn = "warm red/amber tints with high contrast";
            finalColorTa = "அதிக கான்ட்ராஸ்ட் கொண்ட சிவப்பு அல்லது ஆம்பர் வண்ணங்கள்";
            
            finalAmbienceEn = "impactful dialogue boost";
            finalAmbienceTa = "கோபமான வசனங்கள் மற்றும் கனமான மூச்சு ஒலிகள்";
            
            stagingNoteEn = "Direct the actor to deliver aggressive, front-facing movements.";
            stagingNoteTa = "நடிகரை கேமராவை நோக்கி ஆக்ரோஷமாக நகரச் சொல்லுங்கள்.";
            
            crewNoteEn = "Use dynamic microphones to prevent clipping; apply high contrast color curves.";
            crewNoteTa = "சத்தம் அதிகமாகும் போது ஆடியோ கிளிப்பிங் ஆகாமல் பார்த்துக் கொள்ளவும், மற்றும் அதிக கான்ட்ராஸ்ட் கலர் கொடுக்கவும்.";
        }
        if (isMysterious) {
            finalShotEn = "an extreme close-up of eyes or partially hidden silhouettes";
            finalShotTa = "கண்களின் எக்ஸ்ட்ரீம் குளோஸ்-அப் அல்லது மறைந்திருக்கும் நிழல்கள்";
            
            finalLightingEn = "chiaroscuro lighting exposing only half of the face";
            finalLightingTa = "முகத்தின் பாதியை மட்டும் காட்டி மீதியை இருட்டில் வைக்கும் விளக்குகள் (Chiaroscuro)";
            
            finalColorEn = "teal and orange color grade with deep dark shadows";
            finalColorTa = "அடர்ந்த நிழல்களுடன் கூடிய டீல் மற்றும் ஆரஞ்சு வண்ணங்கள்";
            
            finalAmbienceEn = "ticking clock";
            finalAmbienceTa = "கடிகாரத்தின் டிக்-டிக் சத்தம் மற்றும் இதயத் துடிப்பு ஒலிகள்";
            
            finalFoleyEn = "low heartbeat pulses";
            finalFoleyTa = "இதயத் துடிப்பு ஒலிகள்";
            
            stagingNoteEn = "Keep the actor's gaze off-camera, moving deliberately slow to build tension.";
            stagingNoteTa = "கதாபாத்திரத்தை கேமராவைப் பார்க்காமல், ரகசியத்தைக் காப்பது போல் மெதுவாக நகரச் சொல்லுங்கள்.";
            
            crewNoteEn = "Position solid flags to block light spill, and sync heartbeat audio.";
            crewNoteTa = "வெளிச்சம் தேவையில்லாமல் சிதறாமல் தடுக்க பிளாக் ஃபிளாக்ஸ்களைப் பயன்படுத்தவும், இதயத்துடிப்பு ஒலியை இணைக்கவும்.";
        }
        if (isEpic) {
            finalShotEn = "a Low-Angle Hero Shot (WS)";
            finalShotTa = "கதாபாத்திரத்தை பிரம்மாண்டமாகக் காட்டும் லோ-ஆங்கிள் ஹீரோ ஷாட்";
            
            finalMovementEn = "a slow push-in with a circular tracking arc";
            finalMovementTa = "ஒரு மெதுவான வட்டப்பாதை கேமரா அசைவு (Tracking Arc)";
            
            finalLightingEn = "strong rim lighting to separate the hero from the background with motivated flares";
            finalLightingTa = "கதாபாத்திரத்தை பின்னணியில் இருந்து பிரித்துக் காட்டும் பலமான ரிம் விளக்குகள்";
            
            finalColorEn = "cinematic high-contrast teal-and-orange";
            finalColorTa = "சினிமாட்டிக் டீல் மற்றும் ஆரஞ்சு வண்ணங்கள்";
            
            finalAmbienceEn = "swelling orchestral brass";
            finalAmbienceTa = "பிரம்மாண்டமான ஆர்செஸ்ட்ரா பிராஸ் இசை";
            
            finalFoleyEn = "deep epic percussion drops";
            finalFoleyTa = "கனமான பின்னணி மேள சத்தங்கள்";
            
            stagingNoteEn = "Position the character at the center in a dominant posture looking above eye-line.";
            stagingNoteTa = "கதாபாத்திரத்தை காட்சியின் மையத்தில் கம்பீரமாக நிற்க வைத்து, கேமரா மட்டத்திற்கு மேல் பார்க்க வைக்கவும்.";
            
            crewNoteEn = "Mount camera on a jib arm or motorized gimbal; use haze/fog machines.";
            crewNoteTa = "கேமராவை ஜிப் ஆர்ம் அல்லது கியர் மவுண்டில் அமைக்கவும், மற்றும் ஆழத்தை உருவாக்க புகை இயந்திரங்களைப் பயன்படுத்தவும்.";
        }

        // Apply verbs
        if (isRunning) {
            finalShotEn = "a Wide Tracking Shot (WS)";
            finalShotTa = "ஒரு வைடு ட்ராக்கிங் ஷாட் (WS)";
            
            finalMovementEn = "a dynamic handheld camera follow";
            finalMovementTa = "வேகமாகப் பின்தொடரும் ஹேண்ட்ஹெல்டு கேமரா அசைவு";
            
            finalFoleyEn = "heavy running footsteps and heavy breathing Foley";
            finalFoleyTa = "வேகமான காலடி சத்தம் மற்றும் மூச்சு வாங்கும் ஒலி";
        } else if (isFighting) {
            finalShotEn = "rapid Tight Close-Ups (CU)";
            finalShotTa = "வேகமான நெருக்கமான குளோஸ்-அப் ஷாட்கள்";
            
            finalMovementEn = "shaky handheld camera movements";
            finalMovementTa = "அதிர்வை ஏற்படுத்தும் ஹேண்ட்ஹெல்டு கேமரா அசைவுகள்";
            
            finalFoleyEn = "punchy impact hits and metal swishes";
            finalFoleyTa = "அடி மற்றும் உதை படும் பலத்த ஒலிகள்";
        } else if (isTalking) {
            finalShotEn = "a clean Over-the-Shoulder (OTS) medium close-up shot";
            finalShotTa = "ஒரு ஓவர்-தி-ஷோல்டர் (OTS) மீடியம் குளோஸ்-அப் ஷாட்";
            
            finalMovementEn = "subtle, slow dolly-in pushes";
            finalMovementTa = "மெதுவான டோலி-இன் (Dolly-in) அசைவுகள்";
            
            finalFoleyEn = "high-clarity dialogue mixing with minimal noise";
            finalFoleyTa = "எந்த பின்னணி சத்தமும் இல்லாத தெளிவான வசனங்கள்";
        } else if (isWalking) {
            finalShotEn = "a Medium Wide tracking shot";
            finalShotTa = "ஒரு மீடியம் வைடு ட்ராக்கிங் ஷாட்";
            
            finalMovementEn = "a smooth Steadicam tracking shot alongside the character";
            finalMovementTa = "பாத்திரத்துடன் நகரும் ஒரு மென்மையான ஸ்டெடிகாம் அசைவு";
            
            finalFoleyEn = "steady rhythmic footstep Foley";
            finalFoleyTa = "இயல்பான காலடி சத்தங்கள்";
        } else if (isCrying) {
            finalShotEn = "an extreme Close-Up (ECU) focusing on the eyes";
            finalShotTa = "கண்ணீரைத் தெளிவாகக் காட்டும் எக்ஸ்ட்ரீம் குளோஸ்-அப் ஷாட்";
            
            finalMovementEn = "a lingering static lock-off shot";
            finalMovementTa = "நகராத ஒரு நிலையான கேமரா லாக்-ஆஃப்";
            
            finalFoleyEn = "soft sniffling and sighing audio layers";
            finalFoleyTa = "விம்மல் மற்றும் லேசான அழுகை ஒலிகள்";
        } else if (isLaughing) {
            finalShotEn = "a Medium Close-Up (MCU)";
            finalShotTa = "ஒரு மீடியம் குளோஸ்-அப் ஷாட் (MCU)";
            
            finalMovementEn = "a sudden crash zoom push-in for emphasis";
            finalMovementTa = "டிடீரென அருகில் நகரும் க்ராஷ் ஜூம் அசைவு";
            
            finalFoleyEn = "ambient vocal reverb and clear voice peaks";
            finalFoleyTa = "வசனத்தின் உச்சக்கட்ட ஒலிகள் மற்றும் எதிரொலி";
        }

        // Apply subjects
        if (isGhost) {
            finalShotEn = "a Dutch Angle (tilted frame) wide shot";
            finalShotTa = "ஒரு சாய்ந்த கேமரா கோணம் கொண்ட டச் ஆங்கிள் (Dutch Angle) ஷாட்";
            
            finalLightingEn = "high-contrast low-key lighting with bottom-up uplighting";
            finalLightingTa = "கீழிருந்து ஒளிரும் விசித்திரமான விளக்குகள்";
            
            finalColorEn = "desaturated cool greens or shadow-heavy cyan";
            finalColorTa = "பச்சை அல்லது சியான் நிற நிழல்கள்";
        } else if (isVehicle) {
            finalShotEn = "a low-angle tracking shot close to the wheels";
            finalShotTa = "சக்கரத்திற்கு அருகில் இருக்கும் ஒரு லோ-ஆங்கிள் ட்ராக்கிங் ஷாட்";
            
            finalMovementEn = "fast whip pans or crane jib shots";
            finalMovementTa = "வேகமான விப் பேன் (Whip pan) அல்லது கிரேன் அசைவுகள்";
            
            finalFoleyEn = "loud engine revs, tire squeals, and wind rushes";
            finalFoleyTa = "இன்ஜின் சத்தம், டயர் வழுக்கும் சத்தம் மற்றும் காற்றின் வேகம்";
        } else if (isObject) {
            finalShotEn = "an Insert Shot (Close-Up) highlighting the object";
            finalShotTa = "பொருளை மட்டும் காட்டும் ஒரு இன்செர்ட் குளோஸ்-அப் ஷாட்";
            
            finalLightingEn = "a pinpoint spot-light to create specular reflections on the object";
            finalLightingTa = "பொருளின் மேல் மட்டும் ஒளிரும் குறுகிய ஸ்பாட்லைட்";
            
            finalFoleyEn = "sharp clinks, clicks, or paper rustles";
            finalFoleyTa = "பொருட்களின் உரசல்கள் மற்றும் கூர்மையான ஒலிகள்";
        }

        // Apply environments
        if (isNight) {
            finalLightingEn = "low-key lighting with high-contrast shadows and moonlight motivated backlighting";
            finalLightingTa = "நிலவொளியைப் போன்ற பலமான பின்னணி வெளிச்சம் மற்றும் அடர்ந்த நிழல்கள்";
            
            finalColorEn = "deep blues and high-contrast blacks";
            finalColorTa = "அடர்ந்த நீலம் மற்றும் கறுப்பு வண்ணங்கள்";
            
            finalAmbienceEn = "distant crickets, wind howling, or low frequency synth drone";
            finalAmbienceTa = "வண்டுகளின் சத்தம், காற்றின் ஓசை அல்லது குறைந்த அதிர்வெண் இசை";
        }
        if (isRain) {
            finalLightingEn = "backlit water droplets using strong key lights from behind";
            finalLightingTa = "மழைத்துளிகளைத் துல்லியமாகக் காட்டும் பின்னணி விளக்குகள்";
            
            finalColorEn = "cool slate-grey tones";
            finalColorTa = "குளிர்ந்த சாம்பல் நிற வண்ணங்கள்";
            
            finalAmbienceEn = "heavy patter of rain and deep thunder rumbles";
            finalAmbienceTa = "பலத்த மழை மற்றும் இடியின் ஒலிகள்";
        }
        if (isForest) {
            finalLightingEn = "dappled sunlight breaking through trees using leaves as natural gobo stencils";
            finalLightingTa = "மரக் கிளைகளுக்கு இடையே சிதறி விழும் சூரிய ஒளி";
            
            finalColorEn = "earthy greens and golden highlights";
            finalColorTa = "இயற்கையான பச்சை மற்றும் பொன்னிற வண்ணங்கள்";
            
            finalAmbienceEn = "rustling leaves, birds chirping, and ambient wind";
            finalAmbienceTa = "இலைகளின் அசைவு, பறவைகளின் சத்தம் மற்றும் அமைதியான காற்று";
        }
        if (isIndoor) {
            finalLightingEn = "motivated light sources from window panels or practical lamps";
            finalLightingTa = "ஜன்னல் அல்லது அறையின் விளக்குகளில் இருந்து வரும் இயற்கையான ஒளி";
            
            finalAmbienceEn = "low indoor hum, HVAC system buzz, or distant wall chatter";
            finalAmbienceTa = "அறையின் லேசான ஏசி சத்தம் அல்லது தொலைதூர மக்களின் பேச்சு சத்தம்";
        }

        // Smart dynamic fallback if no keyword matches at all
        boolean anyMatched = isSad || isHappy || isRomantic || isScary || isAction || isAngry || isMysterious || isEpic ||
                             isRunning || isFighting || isTalking || isWalking || isCrying || isLaughing ||
                             isGhost || isVehicle || isObject ||
                             isNight || isRain || isForest || isIndoor;

        if (!anyMatched) {
            String topic = "";
            String[] words = lower.split("\\s+");
            for (String w : words) {
                if (w.length() > 3 && !w.equals("want") && !w.equals("show") && !w.equals("make") && 
                    !w.equals("look") && !w.equals("feel") && !w.equals("like") && !w.equals("scene") && 
                    !w.equals("this") && !w.equals("that") && !w.equals("with") && !w.equals("some")) {
                    topic = w;
                    break;
                }
            }
            if (topic.isEmpty() && words.length > 0) {
                topic = words[0];
            }
            if (!topic.isEmpty()) {
                finalShotEn = "a descriptive medium shot focused on the " + topic;
                finalShotTa = "கதாபாத்திரத்தின் " + topic + " மீது கவனம் செலுத்தும் ஒரு மீடியம் ஷாட்";
                
                stagingNoteEn = "Position the subject related to the " + topic + " clearly in the scene blocking.";
                stagingNoteTa = "காட்சியின் Blocking-ல் " + topic + " தொடர்பான பொருளை அல்லது பாத்திரத்தை தெளிவாக நிலைநிறுத்தவும்.";
                
                crewNoteEn = "Prepare clean framing and audio capture matching the " + topic + ".";
                crewNoteTa = "அந்த " + topic + "-க்கு ஏற்றவாறு பிரேமிங் மற்றும் ஒலியைத் தயார் செய்யவும்.";
            }
        }

        // Format final sentences based on selected department
        if (isTamil) {
            String translationText = "";
            if (currentDepartmentIndex == 0) { // DOP
                translationText = "DOP: \"நாங்கள் " + finalShotTa + " கோணத்தை " + finalMovementTa + " அசைவைப் பயன்படுத்தி படமாக்குவோம், மேலும் இதை " + finalLightingTa + " மற்றும் " + finalColorTa + " வண்ணங்களுடன் வடிவமைப்போம்.\"";
            } else if (currentDepartmentIndex == 1) { // Cast
                String performanceTa = "வசனங்களை உள்வாங்கி இயல்பாகப் பேசுங்கள், எதிர்வினைகளைச் சரியாக வெளிப்படுத்துங்கள்.";
                if (isSad) performanceTa = "வசனங்களை குறைந்த குரலில், பார்வையை கீழே வைத்தவாறு பேசுங்கள். சோகத்தை வெளிப்படுத்த அசைவுகளைக் குறைத்துக் கொள்ளவும்.";
                else if (isHappy) performanceTa = "உயர்ந்த குரலில், கதாபாத்திரங்களுடன் நேரடிப் பார்வையைப் பராமரித்து, இயல்பான புன்னகையுடன் பேசுங்கள்.";
                else if (isRomantic) performanceTa = "வசனங்களை மெதுவாக, முணுமுணுக்கும் தொனியில் பேசுங்கள். மற்ற நடிகரின் கண்களைப் பார்த்து மென்மையான அசைவுகளைப் பயன்படுத்துங்கள்.";
                else if (isScary) performanceTa = "வேகமாக மூச்சு விடுங்கள், கண்களை விரித்து பதற்றத்துடன் சுற்றிப் பாருங்கள். நடுக்கமான குரலில் பேசுங்கள்.";
                else if (isAction) performanceTa = "உடலை இறுக்கமாக வைத்து, அதிகாரத்துடன் பேசுங்கள். அசைவுகள் மிக வேகமாகவும் துல்லியமாகவும் இருக்க வேண்டும்.";
                else if (isAngry) performanceTa = "வசனங்களைக் கடுமையான, ஆக்ரோஷமான குரலில் பேசுங்கள். கேமராவை நோக்கி கோபத்தை வெளிப்படுத்துங்கள்.";
                else if (isMysterious) performanceTa = "முக பாவனைகளை சாதாரணமாக வைத்து, வசனங்களை மெதுவாக இடைவெளி விட்டுப் பேசுங்கள். ரகசியமான உடல் மொழியைப் பயன்படுத்துங்கள்.";
                else if (isEpic) performanceTa = "கம்பீரமான உடல் மொழியுடன், பலமான குரலில் வசனங்களைப் பேசுங்கள். லென்ஸிற்கு சற்று மேலே பார்த்துப் பேசவும்.";
                
                translationText = "நடிப்பு: \"" + performanceTa + "\"";
            } else if (currentDepartmentIndex == 2) { // Art
                String designTa = "கதையின் காலத்திற்கு ஏற்றவாறு அரங்கு அலங்காரம் மற்றும் வண்ணக் கலைகளை அமைப்போம்.";
                if (isSad) designTa = "தனிமையைக் காட்ட சுவர்களுக்கு அடர்ந்த கரி நிறம் பூசி, வெற்று மரத்தரை மற்றும் குறைந்த மரச்சாமான்களை அமைப்போம்.";
                else if (isHappy) designTa = "அரங்கை பிரகாசமான வண்ண உடைகள், மென்மையான விளக்குகள் மற்றும் பசுமையான செடிகளால் அலங்கரிப்போம்.";
                else if (isRomantic) designTa = "மென்மையான வெல்வெட் துணிகள், சூடான விண்டேஜ் விளக்குகள் மற்றும் சிவப்பு/இளஞ்சிவப்பு மலர் அலங்காரங்களை அமைப்போம்.";
                else if (isScary) designTa = "கூர்மையான சுவர் பேனல்கள், தூசிகள், சிலந்தி வலைகள் மற்றும் பாழடைந்த அடர்ந்த வண்ணங்களைச் சேர்ப்போம்.";
                else if (isAction) designTa = "உடையக்கூடிய எளிய பொருட்கள், கேமரா நகர்வதற்கான அகலமான பாதைகள் மற்றும் உலோக அரங்கு கூறுகளை அமைப்போம்.";
                else if (isAngry) designTa = "கூர்மையான வடிவியல் மரச்சாமான்கள், சிவப்பு அரங்கு கூறுகள் மற்றும் கடினமான உலோகப் பரப்புகளைப் பயன்படுத்துவோம்.";
                else if (isMysterious) designTa = "நிழல் கோடுகளை உருவாக்கும் ஜன்னல் திரைகள், பழைய புத்தக அலமாரிகள் மற்றும் ரகசியமான பொருட்களை வைப்போம்.";
                else if (isEpic) designTa = "பெரிய தூண்கள், தங்க நிற வேலைப்பாடுகள் மற்றும் ஆழமான பிரம்மாண்டமான கட்டிடக் கூறுகளை உருவாக்குவோம்.";
                
                translationText = "கலை: \"" + designTa + "\"";
            } else if (currentDepartmentIndex == 3) { // Sound
                translationText = "ஒலி: \"நாங்கள் பின்னணியில் " + finalAmbienceTa + " மற்றும் " + finalFoleyTa + " ஆகியவற்றை இணைப்போம்.\"";
            } else { // Script Supervisor
                String continuityTa = "தொடர்ச்சிப் பிழைகளைத் தவிர்க்க வசனங்கள், திசைகள் மற்றும் பொருட்களைக் கண்காணிக்கவும்.";
                if (isSad) continuityTa = "வைடு ஷாட் மற்றும் குளோஸ்-அப் ஷாட்களில் நடிகர் தலையைக் கீழே குனிந்திருக்கும் நிலை சரியாக ஒத்துப்போகிறதா என்று சரிபார்க்கவும்.";
                else if (isHappy) continuityTa = "நடிகரின் சிரிப்பின் அளவும் கை அசைவுகளும் வெவ்வேறு ஷாட்களில் சரியாக ஒத்துப்போகிறதா என்று சரிபார்க்கவும்.";
                else if (isRomantic) continuityTa = "ஷாட் மாற்றங்களின் போது நடிகர்களின் உடல் தூரமும் கண் பார்வையின் திசையும் சரியாக உள்ளதா என்று சரிபார்க்கவும்.";
                else if (isScary) continuityTa = "முக்கிய நிழல்களின் நிலைகளைக் கண்காணிக்கவும், நடிகரின் நடுக்கம் எல்லா ஷாட்களிலும் ஒரே மாதிரி உள்ளதா என்று சரிபார்க்கவும்.";
                else if (isAction) continuityTa = "எடிட்டிங் கட்ஸ் தெரியாமல் இருக்க, சண்டை அல்லது குதிக்கும் வேகத்தின் உச்சக்கட்ட தருணத்தில் சரியாக ஷாட்டை மாற்றவும்.";
                else if (isAngry) continuityTa = "மீடியம் ஷாட் மற்றும் குளோஸ்-அப் ஷாட்களில் வசன உச்சரிப்பும் மூச்சு விடும் நேரமும் ஒரே மாதிரியாக உள்ளதா என்று சரிபார்க்கவும்.";
                else if (isMysterious) continuityTa = "ரகசியப் பொருட்கள் வெவ்வேறு கேமரா கோணங்களிலும் துல்லியமாக ஒரே இடத்தில் உள்ளனவா என்று சரிபார்க்கவும்.";
                else if (isEpic) continuityTa = "பிரம்மாண்டமான கோணங்களில் கதாபாத்திரங்கள் நகரும் போது 180-டிகிரி விதி மீறப்படாமல் இருப்பதை உறுதி செய்யவும்.";
                
                translationText = "தொடர்ச்சி: \"" + continuityTa + "\"";
            }
            tvGoodComm.setText(translationText);
            tvDirectorResp.setText("• " + stagingNoteTa);
            tvCrewResp.setText("• " + crewNoteTa);
        } else {
            String translationText = "";
            if (currentDepartmentIndex == 0) { // DOP
                translationText = "DOP: \"We will frame " + finalShotEn + " using " + finalMovementEn + ", set with " + finalLightingEn + " and color graded with " + finalColorEn + ".\"";
            } else if (currentDepartmentIndex == 1) { // Cast
                String performanceEn = "Deliver your performance naturally, focusing on consistent emotional subtext and realistic reaction timing.";
                if (isSad) performanceEn = "Deliver your dialogue in a low tone, keeping your gaze downward. Avoid rapid movements to convey internal sorrow.";
                else if (isHappy) performanceEn = "Speak with a high vocal pitch, maintaining continuous eye contact and smiling naturally to project high energy.";
                else if (isRomantic) performanceEn = "Deliver your lines softly, almost in whispers. Lock eyes with the other actor and use subtle, intimate gestures.";
                else if (isScary) performanceEn = "Breath rapidly, widen your eyes, and look around nervously. Speak in a trembling, anxious tone.";
                else if (isAction) performanceEn = "Keep your muscles tensed, speak with sharp authority, and perform swift, decisive movements.";
                else if (isAngry) performanceEn = "Deliver lines in a harsh, low-pitched voice, projecting intense front-facing movements and absolute focus.";
                else if (isMysterious) performanceEn = "Maintain a neutral facial expression, deliver dialogue slowly with pauses, and keep your body language guarded.";
                else if (isEpic) performanceEn = "Stand tall with a dominant posture, deliver your lines with powerful resonance, looking slightly above the lens.";
                
                translationText = "Cast: \"" + performanceEn + "\"";
            } else if (currentDepartmentIndex == 2) { // Art
                String designEn = "Set up motivated set dressing, clean color palettes, and props matching the character's status.";
                if (isSad) designEn = "Let's use dark charcoal-gray walls, minimal desaturated dressing, and empty wooden floors to represent isolation.";
                else if (isHappy) designEn = "Dress the set with bright, highly saturated pastel colors, warm lighting props, and lively green houseplants.";
                else if (isRomantic) designEn = "Set up soft velvet textures, warm-toned vintage lamps, and delicate red or pink floral arrangements.";
                else if (isScary) designEn = "Create sharp, crooked wall panels, dust layers, spider webs, and paint the walls in peeling dark textures.";
                else if (isAction) designEn = "Arrange lightweight breakable props, open hallways for tracking paths, and metallic/industrial elements.";
                else if (isAngry) designEn = "Use sharp geometric furniture, strong red details in dressing, and harsh metal surfaces.";
                else if (isMysterious) designEn = "Install heavy venetian blinds to cast shadow patterns, dark bookshelves, and ancient, cryptic props.";
                else if (isEpic) designEn = "Build large grand pillars, high-contrast gold trims, and spacious architectural elements with depth.";
                
                translationText = "Art: \"" + designEn + "\"";
            } else if (currentDepartmentIndex == 3) { // Sound
                translationText = "Sound: \"We will mix a background of " + finalAmbienceEn + " with " + finalFoleyEn + ".\"";
            } else { // Script Supervisor
                String continuityEn = "Monitor dialog coverage, screen direction, and matching props to avoid continuity errors.";
                if (isSad) continuityEn = "Ensure the character holds their head down in the exact same posture during both the wide shot and close-up cuts.";
                else if (isHappy) continuityEn = "Check that the actor's facial smile intensity and hand gestures match perfectly between master shots.";
                else if (isRomantic) continuityEn = "Verify actor physical distance and eye-line match accurately between shot changes.";
                else if (isScary) continuityEn = "Track the positioning of key shadow props and ensure the character's hand tremors match across shots.";
                else if (isAction) continuityEn = "Coordinate action cuts precisely at the moment of peak velocity (e.g. cut on a punch or jump) to hide edit lines.";
                else if (isAngry) continuityEn = "Ensure the dialogue delivery and breath points match consistently during the medium shot and the tight close-up.";
                else if (isMysterious) continuityEn = "Verify that the reveal objects remain hidden or exposed in the exact same positions during matching shots.";
                else if (isEpic) continuityEn = "Ensure screen direction is maintained (180-degree rule) as characters move in grand wide angles.";
                
                translationText = "Script: \"" + continuityEn + "\"";
            }
            tvGoodComm.setText(translationText);
            tvDirectorResp.setText("• " + stagingNoteEn);
            tvCrewResp.setText("• " + crewNoteEn);
        }
    }

    private boolean containsAny(String text, List<String> list) {
        for (String item : list) {
            if (text.contains(item)) return true;
        }
        return false;
    }

    private List<QuizQuestion> generateRoleQuestions() {
        List<QuizQuestion> questions = new ArrayList<>();
        questions.add(new QuizQuestion(
                isTamil ? "இயக்குநர் ஏன் 'கப்பலின் கேப்டன்' என்று அழைக்கப்படுகிறார்?" : "Why is a director called the 'Captain of the Ship'?",
                isTamil ? Arrays.asList(
                        "ஏனென்றால் அவர்கள் படப்பிடிப்பில் படகுகளை ஓட்டுகிறார்கள்",
                        "ஏனென்றால் அவர்கள் அனைத்து துறைகளின் படைப்பு பார்வையையும் ஒருங்கிணைக்கிறார்கள்",
                        "ஏனென்றால் அவர்கள் படப்பிடிப்பில் அனைவரின் வேலைகளையும் செய்கிறார்கள்",
                        "ஏனென்றால் அவர்கள் முழு படத்திற்கும் நிதி வழங்குகிறார்கள்"
                ) : Arrays.asList(
                        "Because they drive boats on set",
                        "Because they coordinate and align the creative vision of all crew departments",
                        "Because they do everyone's jobs on set",
                        "Because they finance the entire film"
                ),
                1
        ));
        questions.add(new QuizQuestion(
                isTamil ? "கீழே உள்ளவற்றில் எது கலைத் துறையில் இயக்குநரின் பணி அல்ல?" : "Which of the following is NOT a director's job in the Art Department?",
                isTamil ? Arrays.asList(
                        "அரங்கின் வண்ண தட்டுகள் மற்றும் மூட் போர்டுகளை அங்கீகரிப்பது",
                        "கதைக்குத் தேவையான முக்கியப் பொருட்களைத் தேர்ந்தெடுப்பது",
                        "சுவர்களுக்கு வண்ணம் தீட்டுவது அல்லது உடைகளைத் தைப்பது",
                        "உடைகளின் ஒட்டுமொத்த அழகியல் பாணியைத் தேர்ந்தெடுப்பது"
                ) : Arrays.asList(
                        "Approving the set color palette mood boards",
                        "Selecting the key story props",
                        "Physically painting set walls and sewing costume buttons",
                        "Choosing the overall aesthetic style of costumes"
                ),
                2
        ));
        questions.add(new QuizQuestion(
                isTamil ? "நடிகர்களை வழிநடத்தும் போது அவர்களுக்கு எவ்வாறு குறிப்புகள் வழங்க வேண்டும்?" : "When directing actors, what is the best way to communicate performance notes?",
                isTamil ? Arrays.asList(
                        "முடிவு அடிப்படையிலான இயக்கம் (எ.கா. 'இன்னும் கோபப்படுங்கள்', 'அழுங்கள்')",
                        "பாத்திரங்களின் உள் உணர்வுகள் மற்றும் உந்துதல் குறிப்புகள்",
                        "முக தசைகளை நேரடியாகக் கட்டுப்படுத்துவது",
                        "நீங்களே நடித்துக் காட்டி அதேபோல் நடிக்கக் கட்டாயப்படுத்துவது"
                ) : Arrays.asList(
                        "Result directing (e.g. 'be angrier', 'cry more')",
                        "Action verbs and psychological motivation notes",
                        "Micro-managing facial muscles directly",
                        "Showing them how to act by doing it yourself"
                ),
                1
        ));
        questions.add(new QuizQuestion(
                isTamil ? "திரைக்கதை மேற்பார்வையாளர் ஏன் இயக்குநருக்கு மிகவும் முக்கியம்?" : "Why is the Script Supervisor crucial to the Director on set?",
                isTamil ? Arrays.asList(
                        "அவர்கள் படக்குழுவிற்கு டீ கொண்டு வருகிறார்கள்",
                        "காட்சிகள் எடிட்டிங்கில் சரியாகப் பொருந்தும் வகையில் தொடர்ச்சியை உறுதி செய்கிறார்கள்",
                        "அவர்கள் திரைக்கதைகளை எழுதுகிறார்கள்",
                        "அவர்கள் கேமராவை இயக்குகிறார்கள்"
                ) : Arrays.asList(
                        "They bring tea to the crew",
                        "They safeguard visual and script continuity so the film can be edited smoothly",
                        "They write the screenplays",
                        "They operate the camera"
                ),
                1
        ));
        questions.add(new QuizQuestion(
                isTamil ? "ஒரு சோகமான காட்சியை ஒளிப்பதிவாளருக்கு (DOP) இயக்குநர் எவ்வாறு விவரிக்க வேண்டும்?" : "How should a Director communicate a sad mood scene to the Cinematographer (DOP)?",
                isTamil ? Arrays.asList(
                        "காட்சியை சோகமாக மாற்றுங்கள் என்று மட்டும் கூறுவது",
                        "கேமரா மற்றும் விளக்கு அளவுருக்கள் மூலம் விவரிப்பது (எ.கா. குளிர்ந்த நீல வண்ணம், குறைந்த வெளிச்சம்)",
                        "கேமரா அமைப்புகளை நீங்களே மாற்றுவது",
                        "இயக்குநரின் உதவி இல்லாமல் லைட்டிங் குழுவை முடிவு செய்ய விடுவது"
                ) : Arrays.asList(
                        "Simply say 'make the frame look sad'",
                        "Translate to camera/light parameters (e.g. cool color tones, low-key light, negative space)",
                        "Operate the camera settings yourself",
                        "Let the lighting crew decide without your input"
                ),
                1
        ));
        return questions;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (toneGenerator != null) {
            toneGenerator.release();
        }
        if (textToSpeech != null) {
            textToSpeech.stop();
            textToSpeech.shutdown();
        }
    }

    // Static nested class to keep bilingual data organized
    private static class DepartmentData {
        String nameEn, nameTa;
        String descEn, descTa;
        String badCommEn, badCommTa;
        String goodCommEn, goodCommTa;
        String dirRespEn, dirRespTa;
        String crewRespEn, crewRespTa;
        int imgResId;

        DepartmentData(String nameEn, String nameTa, String descEn, String descTa,
                       String badCommEn, String badCommTa, String goodCommEn, String goodCommTa,
                       String dirRespEn, String dirRespTa, String crewRespEn, String crewRespTa,
                       int imgResId) {
            this.nameEn = nameEn;
            this.nameTa = nameTa;
            this.descEn = descEn;
            this.descTa = descTa;
            this.badCommEn = badCommEn;
            this.badCommTa = badCommTa;
            this.goodCommEn = goodCommEn;
            this.goodCommTa = goodCommTa;
            this.dirRespEn = dirRespEn;
            this.dirRespTa = dirRespTa;
            this.crewRespEn = crewRespEn;
            this.crewRespTa = crewRespTa;
            this.imgResId = imgResId;
        }
    }
}

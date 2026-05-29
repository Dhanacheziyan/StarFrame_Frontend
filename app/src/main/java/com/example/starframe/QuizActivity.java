package com.example.starframe;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class QuizActivity extends AppCompatActivity {

    private VideoLesson lesson;
    private List<QuizQuestion> questions;
    private QuizAdapter adapter;
    private RecyclerView rvQuestions;
    private MaterialButton btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        lesson = getIntent().getParcelableExtra("video_lesson");

        // Load the questions based on the lesson title
        String quizTitle = (lesson != null) ? lesson.getTitle() : "Direction Fundamentals";
        questions = generateQuestions(quizTitle);

        rvQuestions = findViewById(R.id.rvQuizQuestions);
        btnSubmit = findViewById(R.id.btnSubmitQuiz);
        TextView tvTitle = findViewById(R.id.tvQuizTitle);

        tvTitle.setText(quizTitle + " Quiz");

        rvQuestions.setLayoutManager(new LinearLayoutManager(this));
        adapter = new QuizAdapter(questions);
        rvQuestions.setAdapter(adapter);

        btnSubmit.setOnClickListener(v -> {
            if (!adapter.isAllAnswered()) {
                Toast.makeText(this, "Please answer all 20 questions before submitting!", Toast.LENGTH_LONG).show();
                return;
            }
            calculateAndShowResult();
        });
    }

    private List<QuizQuestion> generateQuestions(String title) {
        List<QuizQuestion> list = new ArrayList<>();
        
        if (title.contains("Visual Storytelling")) {
            // ... (keeping existing Visual Storytelling questions)
            list.add(new QuizQuestion("What is the PRIMARY purpose of visual storytelling in cinema?", 
                Arrays.asList("Increasing internet speed", "Conveying emotions and story through visuals", "Selling advertisements", "Reducing production cost"), 1));

            list.add(new QuizQuestion("Which element MOST influences audience emotion visually?", 
                Arrays.asList("File size", "Lighting", "Battery level", "Subtitle language"), 1));

            list.add(new QuizQuestion("What does composition in cinematography refer to?", 
                Arrays.asList("Audio recording", "Arrangement of elements within the frame", "Costume stitching", "Internet connection"), 1));

            list.add(new QuizQuestion("Which framing technique places the subject off-center for balanced visuals?", 
                Arrays.asList("Dutch angle", "Rule of Thirds", "Zoom shot", "Handheld shot"), 1));

            list.add(new QuizQuestion("Warm colors in visual storytelling usually represent:", 
                Arrays.asList("Coldness and fear", "Energy, comfort, or passion", "Technical errors", "Silence only"), 1));

            list.add(new QuizQuestion("What does a close-up shot mainly emphasize?", 
                Arrays.asList("Landscape details", "Character emotions", "Background crowd", "Lighting equipment"), 1));

            list.add(new QuizQuestion("Low-key lighting is MOST commonly used to create:", 
                Arrays.asList("Comedy mood", "Tension and mystery", "Bright happiness", "Documentary realism only"), 1));

            list.add(new QuizQuestion("Which shot type is BEST for showing environment and location?", 
                Arrays.asList("Extreme close-up", "Establishing shot", "Insert shot", "POV shot"), 1));

            list.add(new QuizQuestion("In visual storytelling, shadows are often used to symbolize:", 
                Arrays.asList("Joy and celebration", "Mystery, danger, or emotional conflict", "Technical failure", "Internet interruption"), 1));

            list.add(new QuizQuestion("What is the purpose of color grading in storytelling?", 
                Arrays.asList("Increase audio quality", "Create visual tone and emotional atmosphere", "Improve battery performance", "Add subtitles automatically"), 1));

            list.add(new QuizQuestion("A Dutch angle is mainly used to create:", 
                Arrays.asList("Emotional stability", "Unease or psychological tension", "Romantic atmosphere only", "Natural realism"), 1));

            list.add(new QuizQuestion("Which visual element helps direct audience attention within a frame?", 
                Arrays.asList("Leading lines", "Wi-Fi signal", "Audio pitch", "File compression"), 0));

            list.add(new QuizQuestion("What does “visual metaphor” mean in filmmaking?", 
                Arrays.asList("Camera malfunction", "Using imagery to symbolize deeper meaning", "Audio distortion", "Random editing cuts"), 1));

            list.add(new QuizQuestion("Eye-level camera angles generally create:", 
                Arrays.asList("Balanced and natural perspective", "Fear and intimidation", "Extreme confusion", "Unrealistic visuals"), 0));

            list.add(new QuizQuestion("What is the emotional effect of handheld camera movement?", 
                Arrays.asList("Stability and calmness", "Realism and urgency", "Technical perfection only", "Slow pacing"), 1));

            list.add(new QuizQuestion("Which type of lighting creates strong contrast between light and shadow?", 
                Arrays.asList("Flat lighting", "High contrast lighting", "Natural sunlight only", "Ambient lighting"), 1));

            list.add(new QuizQuestion("Why are visual transitions important in storytelling?", 
                Arrays.asList("They increase storage space", "They maintain narrative flow and emotion", "They reduce acting quality", "They replace dialogue completely"), 1));

            list.add(new QuizQuestion("A silhouette shot is MOST effective for:", 
                Arrays.asList("Revealing detailed facial expressions", "Creating mystery or dramatic impact", "Showing technical equipment", "Bright comedy scenes"), 1));

            list.add(new QuizQuestion("Which cinematic technique emphasizes isolation of a character?", 
                Arrays.asList("Symmetrical framing", "Negative space", "Fast zoom", "Jump cut"), 1));

            list.add(new QuizQuestion("In visual storytelling, camera movement primarily helps to:", 
                Arrays.asList("Increase rendering speed", "Guide emotional and narrative experience", "Reduce scene length only", "Replace screenplay structure"), 1));

        } else if (title.contains("Blocking")) {
            // ... (keeping existing Blocking questions)
            list.add(new QuizQuestion("What does “blocking” mean in filmmaking?", 
                Arrays.asList("Editing scenes", "Planning actor movement within a scene", "Designing costumes", "Recording audio"), 1));

            list.add(new QuizQuestion("The PRIMARY purpose of blocking is to:", 
                Arrays.asList("Increase internet speed", "Enhance storytelling and visual composition", "Reduce camera quality", "Replace lighting setup"), 1));

            list.add(new QuizQuestion("“Staging” mainly refers to:", 
                Arrays.asList("Uploading videos", "Positioning actors and objects within the frame", "Editing subtitles", "Audio mastering"), 1));

            list.add(new QuizQuestion("Why is actor positioning important in a scene?", 
                Arrays.asList("It improves battery life", "It communicates relationships and emotions visually", "It increases render speed", "It replaces dialogue completely"), 1));

            list.add(new QuizQuestion("Which department works MOST closely with the director during blocking?", 
                Arrays.asList("Catering", "Cinematography", "Marketing", "Distribution"), 1));

            list.add(new QuizQuestion("Crossing the 180-degree line without motivation can cause:", 
                Arrays.asList("Better realism", "Audience spatial confusion", "Faster editing", "More lighting control"), 1));

            list.add(new QuizQuestion("A director uses blocking mainly to guide:", 
                Arrays.asList("Server performance", "Audience attention and scene dynamics", "Ticket pricing", "Sound export settings"), 1));

            list.add(new QuizQuestion("Which shot is MOST affected by actor blocking?", 
                Arrays.asList("Static landscape shot", "Dialogue interaction scene", "Credit title sequence", "Audio waveform scene"), 1));

            list.add(new QuizQuestion("What does “motivated movement” mean in blocking?", 
                Arrays.asList("Random actor movement", "Movement driven by emotion or story purpose", "Camera malfunction", "Fast editing cuts"), 1));

            list.add(new QuizQuestion("Why are rehearsals important before final blocking?", 
                Arrays.asList("To reduce lighting quality", "To test movement and scene flow", "To avoid actor interaction", "To replace cinematography"), 1));

            list.add(new QuizQuestion("Which blocking style creates tension between characters?", 
                Arrays.asList("Equal spacing only", "Distance and visual separation", "Center framing always", "Flat staging"), 1));

            list.add(new QuizQuestion("Foreground and background positioning mainly help create:", 
                Arrays.asList("Internet signal", "Visual depth and layered storytelling", "Faster rendering", "Audio synchronization"), 1));

            list.add(new QuizQuestion("What is the effect of symmetrical staging?", 
                Arrays.asList("Chaos and confusion", "Balance and control", "Technical failure", "Extreme movement"), 1));

            list.add(new QuizQuestion("A character standing higher than another often symbolizes:", 
                Arrays.asList("Weakness", "Power or dominance", "Comedy timing only", "Audio emphasis"), 1));

            list.add(new QuizQuestion("Why is camera movement coordinated with blocking?", 
                Arrays.asList("To create visual continuity and smooth storytelling", "To slow production", "To confuse actors", "To replace editing"), 0));

            list.add(new QuizQuestion("Which blocking technique can make a scene feel more natural?", 
                Arrays.asList("Robotic movement", "Organic and motivated movement", "Static posing only", "Random walking"), 1));

            list.add(new QuizQuestion("What is the PRIMARY goal of staging in emotional scenes?", 
                Arrays.asList("Improve Wi-Fi connection", "Visually support character emotion and tension", "Increase file size", "Reduce dialogue"), 1));

            list.add(new QuizQuestion("Blocking can influence audience perception by:", 
                Arrays.asList("Guiding focus and emotional interpretation", "Increasing theatre seating", "Reducing camera cost", "Replacing screenplay structure"), 0));

            list.add(new QuizQuestion("Which staging choice MOST strongly suggests isolation?", 
                Arrays.asList("Tight group framing", "A character separated with negative space", "Balanced composition", "Symmetrical blocking"), 1));

            list.add(new QuizQuestion("In filmmaking, effective blocking should ALWAYS support:", 
                Arrays.asList("Random visual experimentation only", "Storytelling and emotional clarity", "Faster internet connection", "Audio compression settings"), 1));

        } else if (title.contains("Script Analysis")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of script analysis?", 
                Arrays.asList("Selling movie tickets", "Understanding story structure, characters, and themes", "Editing sound effects", "Managing theatre seats"), 1));

            list.add(new QuizQuestion("A director analyzes a script mainly to:", 
                Arrays.asList("Check internet speed", "Visualize scenes and emotional flow", "Replace actors", "Design posters only"), 1));

            list.add(new QuizQuestion("Which element is MOST important in identifying a character’s motivation?", 
                Arrays.asList("Camera lens size", "Character goals and actions", "File format", "Lighting setup"), 1));

            list.add(new QuizQuestion("What does “subtext” mean in screenplay analysis?", 
                Arrays.asList("Subtitle language", "Hidden meaning beneath dialogue or actions", "Audio compression", "Background music only"), 1));

            list.add(new QuizQuestion("Which screenplay structure is MOST commonly used in films?", 
                Arrays.asList("Two-act structure", "Three-act structure", "Five-scene structure", "Random structure"), 1));

            list.add(new QuizQuestion("The “inciting incident” in a script refers to:", 
                Arrays.asList("Final climax scene", "Event that starts the main conflict", "Opening credits", "Audio synchronization"), 1));

            list.add(new QuizQuestion("Why is scene breakdown important in script analysis?", 
                Arrays.asList("To slow production", "To identify technical and creative requirements", "To replace cinematography", "To remove dialogue"), 1));

            list.add(new QuizQuestion("What does a screenplay theme represent?", 
                Arrays.asList("Camera angle", "Central message or idea of the story", "Editing software", "Theatre atmosphere"), 1));

            list.add(new QuizQuestion("A protagonist is BEST described as:", 
                Arrays.asList("Background character", "Main character driving the story", "Narrator only", "Editor of the film"), 1));

            list.add(new QuizQuestion("What is the function of conflict in a screenplay?", 
                Arrays.asList("Reduce audience interest", "Create tension and drive the narrative", "Replace visuals", "Improve battery life"), 1));

            list.add(new QuizQuestion("Which script element MOST influences pacing?", 
                Arrays.asList("Wi-Fi connection", "Scene length and dialogue rhythm", "Poster design", "Camera battery"), 1));

            list.add(new QuizQuestion("What is the climax of a screenplay?", 
                Arrays.asList("Beginning of the story", "Highest point of tension or emotional impact", "End credits", "Costume preparation scene"), 1));

            list.add(new QuizQuestion("Why do directors study character arcs?", 
                Arrays.asList("To calculate ticket sales", "To understand character transformation over time", "To improve sound quality", "To manage food catering"), 1));

            list.add(new QuizQuestion("A screenplay’s tone refers to:", 
                Arrays.asList("Speaker volume", "Emotional atmosphere and storytelling style", "File resolution", "Camera movement only"), 1));

            list.add(new QuizQuestion("Which screenplay element helps reveal character personality indirectly?", 
                Arrays.asList("Lighting cables", "Dialogue and behavior", "Camera battery", "Export settings"), 1));

            list.add(new QuizQuestion("What is dramatic irony?", 
                Arrays.asList("Random plot twist", "Audience knowing information characters do not", "Silent acting technique", "Editing transition style"), 1));

            list.add(new QuizQuestion("Why are visual descriptions important in scripts?", 
                Arrays.asList("To replace cinematography", "To help visualize scenes and mood", "To improve internet speed", "To reduce production cost only"), 1));

            list.add(new QuizQuestion("A scene objective refers to:", 
                Arrays.asList("Lighting placement", "What a character wants within a scene", "Editing timeline", "Camera exposure"), 1));

            list.add(new QuizQuestion("Which analysis technique identifies repeated symbols or ideas?", 
                Arrays.asList("Sound layering", "Motif analysis", "Render optimization", "Camera stabilization"), 1));

            list.add(new QuizQuestion("Effective script analysis helps directors to:", 
                Arrays.asList("Ignore emotional storytelling", "Create stronger cinematic interpretation", "Replace screenplay writers", "Reduce visual quality"), 1));

        } else if (title.contains("Vision")) {
            list.add(new QuizQuestion("What does a director’s “vision” primarily represent?", 
                Arrays.asList("Camera resolution", "Unique interpretation and presentation of the story", "Ticket sales strategy", "Audio recording quality"), 1));

            list.add(new QuizQuestion("A strong director’s vision helps to:", 
                Arrays.asList("Create inconsistent storytelling", "Maintain a unified cinematic experience", "Replace editing completely", "Reduce actor performances"), 1));

            list.add(new QuizQuestion("Which department is MOST influenced by the director’s vision?", 
                Arrays.asList("Catering", "Every creative department", "Theatre management", "Internet support"), 1));

            list.add(new QuizQuestion("What is the PRIMARY purpose of visual style in directing?", 
                Arrays.asList("Increase file size", "Support storytelling and emotional tone", "Improve Wi-Fi speed", "Replace screenplay dialogue"), 1));

            list.add(new QuizQuestion("A director communicates vision through:", 
                Arrays.asList("Random decisions", "Shot design, performance direction, and visual choices", "Ticket pricing", "Audio cables only"), 1));

            list.add(new QuizQuestion("Which element BEST reflects a director’s signature style?", 
                Arrays.asList("Battery level", "Consistent visual and storytelling techniques", "Internet connection", "Theatre location"), 1));

            list.add(new QuizQuestion("Color palettes in a director’s vision are mainly used to:", 
                Arrays.asList("Reduce render time", "Create emotional atmosphere and symbolism", "Improve microphone quality", "Replace lighting setups"), 1));

            list.add(new QuizQuestion("Why is mood important in directing?", 
                Arrays.asList("It controls ticket printing", "It shapes audience emotional experience", "It replaces cinematography", "It increases internet speed"), 1));

            list.add(new QuizQuestion("Which filmmaking tool MOST helps directors visually communicate their vision before shooting?", 
                Arrays.asList("Food menu", "Storyboard and mood board", "Theatre ticket", "Editing export file"), 1));

            list.add(new QuizQuestion("What is the danger of an unclear directorial vision?", 
                Arrays.asList("Better narrative flow", "Inconsistent tone and storytelling", "Faster production only", "More audience immersion"), 1));

            list.add(new QuizQuestion("Why do directors collaborate closely with cinematographers?", 
                Arrays.asList("To manage ticket sales", "To translate visual vision into camera language", "To replace actors", "To improve internet stability"), 1));

            list.add(new QuizQuestion("Which aspect of filmmaking MOST strongly reflects emotional tone visually?", 
                Arrays.asList("Lighting and composition", "Audio cables", "Server speed", "Rendering software"), 0));

            list.add(new QuizQuestion("A director’s vision affects actor performances by:", 
                Arrays.asList("Ignoring emotional depth", "Guiding character interpretation and behavior", "Reducing rehearsals completely", "Removing dialogue scenes"), 1));

            list.add(new QuizQuestion("What does “cinematic consistency” mean?", 
                Arrays.asList("Random visual changes", "Maintaining coherent style and tone throughout the film", "Using identical shots only", "Avoiding camera movement"), 1));

            list.add(new QuizQuestion("Why are references and inspirations useful for directors?", 
                Arrays.asList("To copy films completely", "To help communicate visual and emotional ideas", "To replace creativity", "To avoid story analysis"), 1));

            list.add(new QuizQuestion("A director’s vision should ALWAYS support:", 
                Arrays.asList("Narrative and emotional storytelling", "Technical confusion", "Random experimentation only", "Audio distortion"), 0));

            list.add(new QuizQuestion("Which camera approach can BEST create intimacy with characters?", 
                Arrays.asList("Distant wide shot only", "Close-up framing", "Random camera shaking", "Overexposed lighting"), 1));

            list.add(new QuizQuestion("What role does production design play in a director’s vision?", 
                Arrays.asList("None", "Supporting the visual world and atmosphere", "Replacing cinematography", "Managing audio equipment"), 1));

            list.add(new QuizQuestion("A director’s vision is MOST successful when:", 
                Arrays.asList("Departments work independently without coordination", "All creative elements support one unified idea", "Editing ignores the screenplay", "Actors improvise without guidance"), 1));

            list.add(new QuizQuestion("What separates visionary directors from ordinary directors?", 
                Arrays.asList("Bigger budgets only", "Strong personal storytelling identity and execution", "Faster internet access", "More expensive cameras only"), 1));

        } else if (title.contains("Crew")) {
            list.add(new QuizQuestion("What is the PRIMARY objective of crew communication in filmmaking?", 
                Arrays.asList("Increasing production budget", "Ensuring all departments execute a unified vision", "Reducing rehearsal time", "Replacing post-production"), 1));

            list.add(new QuizQuestion("A director’s communication style directly affects:", 
                Arrays.asList("Camera battery life", "Team morale and production efficiency", "Theatre seating arrangement", "Internet bandwidth"), 1));

            list.add(new QuizQuestion("Why must directors communicate differently with technical and creative departments?", 
                Arrays.asList("To create hierarchy conflicts", "Because each department interprets information differently", "To reduce collaboration", "To avoid rehearsals"), 1));

            list.add(new QuizQuestion("What is the MOST effective method for explaining visual tone to the crew?", 
                Arrays.asList("Random verbal descriptions", "Mood boards and visual references", "Ignoring preparation", "Sending text messages only"), 1));

            list.add(new QuizQuestion("Which communication mistake MOST commonly causes production delays?", 
                Arrays.asList("Overplanning", "Unclear instructions and assumptions", "Storyboarding", "Technical rehearsals"), 1));

            list.add(new QuizQuestion("A director’s communication with actors should primarily focus on:", 
                Arrays.asList("Technical camera settings only", "Emotional motivation and scene intention", "Editing software", "Lighting equipment placement"), 1));

            list.add(new QuizQuestion("During high-pressure situations, an effective director should:", 
                Arrays.asList("Panic publicly", "Remain calm and solution-oriented", "Ignore crew concerns", "Stop production immediately"), 1));

            list.add(new QuizQuestion("Why are production meetings important before filming?", 
                Arrays.asList("To discuss ticket pricing", "To synchronize departments and clarify workflow", "To replace rehearsals entirely", "To reduce cinematography planning"), 1));

            list.add(new QuizQuestion("What role does active listening play in directing?", 
                Arrays.asList("It slows production unnecessarily", "It helps understand creative feedback and technical concerns", "It replaces leadership", "It weakens authority"), 1));

            list.add(new QuizQuestion("A director communicates MOST closely with which person during scheduling and on-set management?", 
                Arrays.asList("Costume assistant", "Assistant Director (AD)", "Audience coordinator", "Theatre manager"), 1));

            list.add(new QuizQuestion("Why is body language important in directing communication?", 
                Arrays.asList("It replaces verbal instructions entirely", "It reinforces confidence and urgency on set", "It increases render speed", "It controls lighting automatically"), 1));

            list.add(new QuizQuestion("Effective communication between director and cinematographer ensures:", 
                Arrays.asList("Random visual experimentation", "Consistent visual storytelling and shot execution", "Reduced camera movement", "Minimal lighting usage"), 1));

            list.add(new QuizQuestion("What is the MAIN purpose of a call sheet?", 
                Arrays.asList("Audio mastering", "Providing schedule, scene details, and crew coordination", "Editing continuity", "Ticket management"), 1));

            list.add(new QuizQuestion("Why should directors avoid vague instructions?", 
                Arrays.asList("Vague communication improves creativity", "It creates confusion and inconsistent execution", "It speeds up filming automatically", "It replaces rehearsals"), 1));

            list.add(new QuizQuestion("Constructive feedback on set should be:", 
                Arrays.asList("Humiliating and aggressive", "Clear, respectful, and solution-focused", "Publicly insulting", "Completely avoided"), 1));

            list.add(new QuizQuestion("Communication breakdown between departments often leads to:", 
                Arrays.asList("Stronger continuity", "Technical mistakes and narrative inconsistency", "Faster production", "Better performances automatically"), 1));

            list.add(new QuizQuestion("Why do directors use rehearsals before shooting?", 
                Arrays.asList("To waste production time", "To refine communication, blocking, and performance", "To replace cinematography planning", "To avoid collaboration"), 1));

            list.add(new QuizQuestion("A collaborative directing environment usually results in:", 
                Arrays.asList("Lower creativity", "Better teamwork and stronger creative output", "Reduced emotional performances", "Technical confusion"), 1));

            list.add(new QuizQuestion("Which communication skill MOST helps directors solve on-set conflicts?", 
                Arrays.asList("Ignoring the problem", "Calm negotiation and clarity", "Emotional outbursts", "Silent observation only"), 1));

            list.add(new QuizQuestion("Successful directors understand that communication is:", 
                Arrays.asList("Only verbal instruction", "A combination of leadership, clarity, listening, and visual explanation", "Useful only during pre-production", "Less important than equipment"), 1));

        } else if (title.contains("Performances")) {
            list.add(new QuizQuestion("What is the PRIMARY goal of directing actor performances?", 
                Arrays.asList("Improving internet speed", "Achieving believable emotional expression", "Reducing lighting setup", "Managing ticket sales"), 1));

            list.add(new QuizQuestion("A director mainly guides actors to:", 
                Arrays.asList("Operate cameras", "Understand character emotions and motivations", "Edit scenes", "Design costumes"), 1));

            list.add(new QuizQuestion("What is the MOST important aspect of a strong performance?", 
                Arrays.asList("Expensive costumes", "Emotional authenticity", "Camera brand", "Fast dialogue delivery"), 1));

            list.add(new QuizQuestion("Why are rehearsals important in directing performances?", 
                Arrays.asList("To increase production delays", "To refine emotions, timing, and blocking", "To replace screenplay analysis", "To reduce collaboration"), 1));

            list.add(new QuizQuestion("A director helps actors understand:", 
                Arrays.asList("File compression settings", "Character objectives and emotional arcs", "Theatre lighting only", "Audio export formats"), 1));

            list.add(new QuizQuestion("What does “motivation” mean in acting direction?", 
                Arrays.asList("Actor salary", "The reason behind a character’s actions", "Camera movement speed", "Editing rhythm"), 1));

            list.add(new QuizQuestion("Which directing approach usually creates more natural performances?", 
                Arrays.asList("Robotic instructions", "Collaborative emotional guidance", "Ignoring actor input", "Silent direction only"), 1));

            list.add(new QuizQuestion("Why is subtext important in performances?", 
                Arrays.asList("It controls internet speed", "It reveals hidden emotion beneath dialogue", "It replaces visual storytelling", "It improves lighting quality"), 1));

            list.add(new QuizQuestion("A close-up shot is MOST useful for capturing:", 
                Arrays.asList("Large environments", "Detailed emotional expressions", "Action choreography only", "Background scenery"), 1));

            list.add(new QuizQuestion("What should directors avoid while directing actors?", 
                Arrays.asList("Clear communication", "Over-controlling every emotional detail unnaturally", "Emotional discussion", "Scene rehearsals"), 1));

            list.add(new QuizQuestion("Which factor MOST affects chemistry between actors?", 
                Arrays.asList("Camera resolution", "Interaction and emotional connection", "Audio cables", "Theatre seating"), 1));

            list.add(new QuizQuestion("Why do directors discuss backstory with actors?", 
                Arrays.asList("To reduce rehearsal time", "To deepen character understanding and emotional realism", "To replace dialogue", "To improve render speed"), 1));

            list.add(new QuizQuestion("What is emotional continuity in acting?", 
                Arrays.asList("Random emotional changes between shots", "Maintaining consistent emotional progression across scenes", "Camera stabilization", "Lighting synchronization"), 1));

            list.add(new QuizQuestion("A director’s tone while giving feedback should be:", 
                Arrays.asList("Humiliating and aggressive", "Respectful and constructive", "Emotionless always", "Completely silent"), 1));

            list.add(new QuizQuestion("Which acting technique encourages spontaneous realism?", 
                Arrays.asList("Mechanical repetition", "Improvisation", "Static posing", "Silent acting only"), 1));

            list.add(new QuizQuestion("Why do directors sometimes perform scenes for actors?", 
                Arrays.asList("To replace actors completely", "To demonstrate emotional rhythm or physical movement", "To reduce collaboration", "To speed up editing"), 1));

            list.add(new QuizQuestion("What is the benefit of giving actors emotional objectives instead of line readings?", 
                Arrays.asList("It creates robotic performances", "It encourages authentic interpretation", "It reduces creativity", "It weakens storytelling"), 1));

            list.add(new QuizQuestion("Which directing mistake can weaken performances?", 
                Arrays.asList("Providing emotional clarity", "Ignoring actor comfort and emotional preparation", "Conducting rehearsals", "Discussing character arcs"), 1));

            list.add(new QuizQuestion("The relationship between director and actor should ideally be based on:", 
                Arrays.asList("Fear and silence", "Trust and collaboration", "Isolation", "Technical arguments only"), 1));

            list.add(new QuizQuestion("A powerful performance usually makes the audience feel:", 
                Arrays.asList("Emotionally disconnected", "Emotionally immersed in the story", "Technically confused", "Visually distracted only"), 1));

        } else if (title.equals("Cinematography Collaboration")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of collaboration between the director and cinematographer?", 
                Arrays.asList("Managing theatre tickets", "Translating the story into visual language", "Editing subtitles", "Recording background music only"), 1));

            list.add(new QuizQuestion("A cinematographer is ALSO commonly known as:", 
                Arrays.asList("Production Designer", "Director of Photography (DOP)", "Sound Engineer", "Casting Director"), 1));

            list.add(new QuizQuestion("Which element is MOST discussed between the director and cinematographer before filming?", 
                Arrays.asList("Food menu", "Visual tone and shot design", "Internet speed", "Theatre seating arrangement"), 1));

            list.add(new QuizQuestion("Storyboards are mainly used to:", 
                Arrays.asList("Replace actors", "Plan framing, movement, and visual storytelling", "Improve audio quality", "Reduce lighting equipment"), 1));

            list.add(new QuizQuestion("What does framing primarily influence in a film?", 
                Arrays.asList("Battery performance", "Audience focus and emotional interpretation", "Ticket pricing", "Rendering speed"), 1));

            list.add(new QuizQuestion("Why is lighting collaboration important between the director and cinematographer?", 
                Arrays.asList("To increase internet signal", "To establish mood, tone, and atmosphere", "To reduce scene clarity", "To avoid rehearsals"), 1));

            list.add(new QuizQuestion("Which camera movement often creates an immersive cinematic experience?", 
                Arrays.asList("Static frame only", "Smooth tracking movement", "Random shaking", "Overexposed zooming"), 1));

            list.add(new QuizQuestion("Lens selection affects:", 
                Arrays.asList("File compression only", "Depth, perspective, and emotional feel", "Theatre ticket sales", "Audio synchronization"), 1));

            list.add(new QuizQuestion("Why do directors and cinematographers discuss color palettes?", 
                Arrays.asList("To reduce editing time only", "To create emotional consistency and visual identity", "To improve Wi-Fi speed", "To replace costume design"), 1));

            list.add(new QuizQuestion("What is the purpose of camera blocking rehearsals?", 
                Arrays.asList("To delay production", "To coordinate actor movement and camera positioning", "To remove dialogue scenes", "To avoid cinematography planning"), 1));

            list.add(new QuizQuestion("Which shot type is MOST effective for showing emotion?", 
                Arrays.asList("Wide establishing shot", "Close-up shot", "Extreme long shot", "Overhead drone shot only"), 1));

            list.add(new QuizQuestion("Collaboration failures between the director and cinematographer often lead to:", 
                Arrays.asList("Strong visual consistency", "Confusing visual storytelling", "Better pacing automatically", "Faster production only"), 1));

            list.add(new QuizQuestion("What does “visual continuity” mean in cinematography?", 
                Arrays.asList("Random lighting changes", "Maintaining consistent visual flow between shots", "Replacing editing", "Audio synchronization only"), 1));

            list.add(new QuizQuestion("Which cinematography technique creates psychological tension?", 
                Arrays.asList("Flat composition", "Dutch angle", "Static eye-level framing only", "Neutral lighting"), 1));

            list.add(new QuizQuestion("Camera movement should ALWAYS support:", 
                Arrays.asList("Random experimentation only", "Storytelling and emotional impact", "Internet connectivity", "Render optimization"), 1));

            list.add(new QuizQuestion("Why is pre-production planning important for cinematography collaboration?", 
                Arrays.asList("To waste production time", "To align visual goals before filming begins", "To avoid communication", "To replace lighting setup"), 1));

            list.add(new QuizQuestion("What is the role of composition in cinematography?", 
                Arrays.asList("Audio enhancement", "Organizing visual elements within the frame", "Ticket design", "Server management"), 1));

            list.add(new QuizQuestion("A cinematographer helps directors achieve vision through:", 
                Arrays.asList("Technical and artistic camera execution", "Replacing screenplay writing", "Managing theatre operations", "Sound mixing only"), 0));

            list.add(new QuizQuestion("Which lighting style is commonly used for suspense or thriller scenes?", 
                Arrays.asList("High-key lighting", "Low-key lighting", "Flat lighting", "Natural daylight only"), 1));

            list.add(new QuizQuestion("Successful cinematography collaboration results in:", 
                Arrays.asList("Emotionally disconnected visuals", "Strong visual storytelling and cinematic immersion", "Technical inconsistency", "Reduced audience engagement"), 1));

        } else if (title.contains("Post Production")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of post-production in filmmaking?", 
                Arrays.asList("Selling movie tickets", "Refining and assembling the final film", "Building shooting sets", "Managing theatre seating"), 1));

            list.add(new QuizQuestion("Which process is MOST central to post-production?", 
                Arrays.asList("Costume stitching", "Video editing", "Camera purchasing", "Actor auditions"), 1));

            list.add(new QuizQuestion("What does an editor mainly do during post-production?", 
                Arrays.asList("Operate lighting equipment", "Arrange shots to create narrative flow", "Design costumes", "Record dialogue on set"), 1));

            list.add(new QuizQuestion("Why is continuity important in editing?", 
                Arrays.asList("It improves internet speed", "It maintains smooth visual and narrative flow", "It increases render time", "It replaces cinematography"), 1));

            list.add(new QuizQuestion("Color grading is mainly used to:", 
                Arrays.asList("Improve battery life", "Enhance visual mood and cinematic tone", "Replace sound design", "Reduce scene length"), 1));

            list.add(new QuizQuestion("What is the purpose of sound design in post-production?", 
                Arrays.asList("Remove all background sound", "Enhance atmosphere, realism, and emotional impact", "Replace visuals completely", "Reduce dialogue clarity"), 1));

            list.add(new QuizQuestion("ADR (Automated Dialogue Replacement) is used to:", 
                Arrays.asList("Add subtitles automatically", "Re-record dialogue after filming", "Replace cinematography", "Increase scene brightness"), 1));

            list.add(new QuizQuestion("Which editing technique is commonly used to compress time?", 
                Arrays.asList("Long take", "Montage", "Static framing", "Freeze frame only"), 1));

            list.add(new QuizQuestion("Why is pacing important in post-production?", 
                Arrays.asList("It affects emotional engagement and storytelling rhythm", "It controls internet connection", "It replaces screenplay structure", "It reduces visual quality"), 0));

            list.add(new QuizQuestion("What is the purpose of visual effects (VFX)?", 
                Arrays.asList("Managing ticket sales", "Enhancing or creating visuals digitally", "Replacing actors completely", "Recording soundtracks only"), 1));

            list.add(new QuizQuestion("Which software is commonly used for professional video editing?", 
                Arrays.asList("Microsoft Paint", "Adobe Premiere Pro", "Calculator app", "Web browser only"), 1));

            list.add(new QuizQuestion("Why is background music important in post-production?", 
                Arrays.asList("It slows narrative progression", "It strengthens emotion and atmosphere", "It replaces dialogue entirely", "It improves lighting quality"), 1));

            list.add(new QuizQuestion("A rough cut refers to:", 
                Arrays.asList("Final mastered film", "Early edited version of the film", "Raw camera footage only", "Audio export file"), 1));

            list.add(new QuizQuestion("Which post-production process improves audio clarity and balance?", 
                Arrays.asList("Color correction", "Sound mixing", "Blocking", "Storyboarding"), 1));

            list.add(new QuizQuestion("Jump cuts are MOST commonly used to:", 
                Arrays.asList("Create seamless continuity only", "Create fast-paced or stylistic transitions", "Replace dialogue scenes", "Improve lighting consistency"), 1));

            list.add(new QuizQuestion("Why do directors closely supervise post-production?", 
                Arrays.asList("To maintain creative vision and storytelling consistency", "To replace editors completely", "To reduce collaboration", "To avoid audience feedback"), 0));

            list.add(new QuizQuestion("Which post-production element MOST strongly influences cinematic mood?", 
                Arrays.asList("Ticket pricing", "Editing rhythm, sound, and color tone", "Internet speed", "Camera battery level"), 1));

            list.add(new QuizQuestion("What is rendering in video editing?", 
                Arrays.asList("Shooting scenes again", "Processing edited footage into final video output", "Recording live dialogue", "Designing posters"), 1));

            list.add(new QuizQuestion("Why are transitions used in editing?", 
                Arrays.asList("To confuse viewers intentionally", "To smoothly connect scenes and maintain flow", "To replace storytelling", "To reduce visual quality"), 1));

            list.add(new QuizQuestion("Successful post-production ultimately ensures:", 
                Arrays.asList("A polished and emotionally engaging final film", "Random storytelling structure", "Reduced audience immersion", "Minimal visual consistency"), 0));

        } else if (title.contains("Introduction to Scriptwriting")) {
            list.add(new QuizQuestion("What is scriptwriting primarily used for in filmmaking?", 
                Arrays.asList("Editing audio tracks", "Creating the written blueprint of a film", "Designing movie posters", "Managing theatre operations"), 1));

            list.add(new QuizQuestion("A screenplay mainly contains:", 
                Arrays.asList("Camera equipment details only", "Story, dialogue, actions, and scene descriptions", "Ticket booking information", "Marketing strategies"), 1));

            list.add(new QuizQuestion("What is the PRIMARY goal of scriptwriting?", 
                Arrays.asList("Improving internet speed", "Telling a compelling visual story", "Replacing cinematography", "Controlling lighting systems"), 1));

            list.add(new QuizQuestion("Which format is commonly used for professional film scripts?", 
                Arrays.asList("Spreadsheet format", "Screenplay format", "Presentation slides", "Graphic design format"), 1));

            list.add(new QuizQuestion("What does “INT.” in a screenplay scene heading mean?", 
                Arrays.asList("International scene", "Interior location", "Internet connection", "Intro sequence only"), 1));

            list.add(new QuizQuestion("“EXT.” in scriptwriting refers to:", 
                Arrays.asList("Extra dialogue", "Exterior location", "Editing transition", "Emotional expression"), 1));

            list.add(new QuizQuestion("Which element is MOST important in a strong screenplay?", 
                Arrays.asList("Expensive production only", "Strong story and characters", "Camera brand", "Editing software"), 1));

            list.add(new QuizQuestion("Dialogue in scriptwriting is mainly used to:", 
                Arrays.asList("Fill empty pages", "Reveal character and advance the story", "Replace visuals completely", "Improve rendering speed"), 1));

            list.add(new QuizQuestion("What is a screenplay scene heading used for?", 
                Arrays.asList("Audio synchronization", "Showing location and time of a scene", "Camera stabilization", "Costume design"), 1));

            list.add(new QuizQuestion("Which screenplay structure is MOST widely used?", 
                Arrays.asList("One-act structure", "Three-act structure", "Five-layer structure", "Random narrative structure"), 1));

            list.add(new QuizQuestion("What is the “hook” in scriptwriting?", 
                Arrays.asList("Editing software shortcut", "Element that captures audience interest early", "Lighting technique", "Camera movement pattern"), 1));

            list.add(new QuizQuestion("Why is conflict important in storytelling?", 
                Arrays.asList("It reduces audience engagement", "It creates tension and narrative progression", "It replaces emotional scenes", "It slows pacing intentionally"), 1));

            list.add(new QuizQuestion("A protagonist is BEST described as:", 
                Arrays.asList("Background actor", "Main character of the story", "Film editor", "Narrator only"), 1));

            list.add(new QuizQuestion("What is visual storytelling in scriptwriting?", 
                Arrays.asList("Adding subtitles", "Conveying story through actions and imagery", "Recording sound effects", "Replacing cinematography"), 1));

            list.add(new QuizQuestion("Why do writers create character backstories?", 
                Arrays.asList("To reduce dialogue", "To make characters realistic and emotionally layered", "To increase render speed", "To avoid emotional scenes"), 1));

            list.add(new QuizQuestion("What is the climax of a screenplay?", 
                Arrays.asList("Beginning of the film", "Highest point of dramatic tension", "Opening credits", "Background montage"), 1));

            list.add(new QuizQuestion("Which screenplay element controls pacing MOST directly?", 
                Arrays.asList("Dialogue and scene structure", "Theatre seating", "Internet buffering", "Camera lens type"), 0));

            list.add(new QuizQuestion("Why is rewriting important in scriptwriting?", 
                Arrays.asList("It weakens creativity", "It improves structure, dialogue, and emotional impact", "It removes character depth", "It slows production only"), 1));

            list.add(new QuizQuestion("A screenplay theme refers to:", 
                Arrays.asList("Camera angle", "Central idea or message of the story", "Editing software choice", "Sound mixing process"), 1));

            list.add(new QuizQuestion("A successful screenplay should ultimately:", 
                Arrays.asList("Emotionally engage the audience", "Focus only on technical formatting", "Ignore character development", "Avoid visual storytelling"), 0));

        } else if (title.contains("Story Structure")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of story structure in screenwriting?", 
                Arrays.asList("Improving camera quality", "Organizing the narrative effectively", "Managing theatre seating", "Designing costumes"), 1));

            list.add(new QuizQuestion("The MOST commonly used screenplay structure is:", 
                Arrays.asList("One-act structure", "Three-act structure", "Circular structure only", "Random narrative structure"), 1));

            list.add(new QuizQuestion("Act One of a screenplay mainly focuses on:", 
                Arrays.asList("Final climax", "Setup of characters, world, and conflict", "Resolution only", "Editing transitions"), 1));

            list.add(new QuizQuestion("What is the “inciting incident”?", 
                Arrays.asList("Final emotional scene", "Event that triggers the main story conflict", "Background montage", "Camera movement technique"), 1));

            list.add(new QuizQuestion("The PRIMARY purpose of Act Two is to:", 
                Arrays.asList("Introduce credits", "Develop conflict and character challenges", "Resolve all storylines immediately", "Replace visual storytelling"), 1));

            list.add(new QuizQuestion("Act Three is mainly responsible for:", 
                Arrays.asList("Introducing side characters", "Delivering climax and resolution", "Explaining screenplay formatting", "Showing rehearsals only"), 1));

            list.add(new QuizQuestion("Which element drives the narrative forward throughout all three acts?", 
                Arrays.asList("Costume design", "Conflict", "Lighting setup", "Editing software"), 1));

            list.add(new QuizQuestion("A subplot is BEST described as:", 
                Arrays.asList("Camera positioning", "Secondary storyline supporting the main plot", "Background music track", "Editing transition sequence"), 1));

            list.add(new QuizQuestion("What is the “midpoint” in a screenplay?", 
                Arrays.asList("Opening scene", "Significant turning point in the middle of the story", "Final credits sequence", "Sound design cue"), 1));

            list.add(new QuizQuestion("Character arcs are important because they show:", 
                Arrays.asList("Lighting progression", "Emotional or psychological transformation", "Camera stabilization", "Audio enhancement"), 1));

            list.add(new QuizQuestion("What is the climax of a story?", 
                Arrays.asList("Initial setup scene", "Highest point of dramatic tension", "Character introduction only", "Dialogue rehearsal"), 1));

            list.add(new QuizQuestion("Why is pacing important in story structure?", 
                Arrays.asList("It controls internet speed", "It maintains audience engagement and narrative flow", "It replaces cinematography", "It removes emotional tension"), 1));

            list.add(new QuizQuestion("What is the purpose of rising action in Act Two?", 
                Arrays.asList("Reducing emotional stakes", "Increasing tension and complications", "Ending the narrative early", "Replacing the protagonist"), 1));

            list.add(new QuizQuestion("Which story element creates emotional investment for audiences?", 
                Arrays.asList("Random scene order", "Strong character goals and stakes", "Technical camera details only", "Flat dialogue"), 1));

            list.add(new QuizQuestion("Resolution in storytelling refers to:", 
                Arrays.asList("Camera resolution settings", "Conclusion of narrative conflicts", "Lighting continuity", "Editing workflow"), 1));

            list.add(new QuizQuestion("What is dramatic tension?", 
                Arrays.asList("Stable emotional balance", "Emotional suspense created by conflict or uncertainty", "Technical rendering process", "Audio distortion effect"), 1));

            list.add(new QuizQuestion("Why is setup important in Act One?", 
                Arrays.asList("To confuse viewers", "To establish story world and audience expectations", "To avoid emotional investment", "To reduce narrative clarity"), 1));

            list.add(new QuizQuestion("Which structure problem MOST weakens a screenplay?", 
                Arrays.asList("Strong emotional payoff", "Lack of clear conflict progression", "Character transformation", "Effective climax"), 1));

            list.add(new QuizQuestion("Foreshadowing is used to:", 
                Arrays.asList("Randomly interrupt scenes", "Hint at future events subtly", "Replace character development", "Reduce suspense intentionally"), 1));

            list.add(new QuizQuestion("A successful three-act structure ultimately provides:", 
                Arrays.asList("Clear emotional and narrative progression", "Random storytelling flow", "Minimal audience engagement", "Technical confusion"), 0));

        } else if (title.contains("Character Development")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of character development in storytelling?", 
                Arrays.asList("Improving lighting quality", "Making characters believable and emotionally engaging", "Increasing render speed", "Replacing visual storytelling"), 1));

            list.add(new QuizQuestion("A character arc refers to:", 
                Arrays.asList("Camera movement pattern", "Emotional or psychological transformation of a character", "Editing transition style", "Audio mixing process"), 1));

            list.add(new QuizQuestion("What motivates a strong protagonist?", 
                Arrays.asList("Random decisions", "Clear goals, desires, or needs", "Technical equipment only", "Background music"), 1));

            list.add(new QuizQuestion("Why are character flaws important?", 
                Arrays.asList("They weaken storytelling", "They make characters realistic and relatable", "They reduce emotional depth", "They replace conflict"), 1));

            list.add(new QuizQuestion("What is the PRIMARY function of backstory?", 
                Arrays.asList("Improving cinematography", "Explaining a character’s past and motivations", "Controlling pacing only", "Replacing dialogue"), 1));

            list.add(new QuizQuestion("A dynamic character is one who:", 
                Arrays.asList("Never changes emotionally", "Undergoes significant development during the story", "Remains emotionally flat", "Appears only briefly"), 1));

            list.add(new QuizQuestion("What is the purpose of internal conflict in character development?", 
                Arrays.asList("Reducing emotional engagement", "Creating emotional depth and psychological struggle", "Replacing external conflict", "Slowing pacing intentionally"), 1));

            list.add(new QuizQuestion("Which storytelling element BEST reveals character personality?", 
                Arrays.asList("Camera lens choice", "Actions and decisions", "File compression", "Lighting cables"), 1));

            list.add(new QuizQuestion("Why are relationships important in character development?", 
                Arrays.asList("They increase production costs", "They reveal emotional layers and growth", "They replace narrative structure", "They reduce screen time"), 1));

            list.add(new QuizQuestion("What is an antagonist?", 
                Arrays.asList("Main hero only", "Character or force opposing the protagonist", "Narrator of the story", "Film editor"), 1));

            list.add(new QuizQuestion("A flat character is BEST described as:", 
                Arrays.asList("A character with no emotional complexity or change", "A visually weak character only", "A technically poor actor", "A silent protagonist"), 0));

            list.add(new QuizQuestion("Why is consistency important in characterization?", 
                Arrays.asList("It weakens realism", "It maintains believable behavior and emotional logic", "It reduces audience connection", "It replaces pacing"), 1));

            list.add(new QuizQuestion("What is subtext in character interaction?", 
                Arrays.asList("Subtitle formatting", "Hidden meaning beneath spoken dialogue", "Camera direction notes", "Editing rhythm"), 1));

            list.add(new QuizQuestion("Which technique BEST creates audience empathy for a character?", 
                Arrays.asList("Emotional vulnerability and relatable struggles", "Technical dialogue only", "Random actions", "Constant exposition"), 0));

            list.add(new QuizQuestion("Character goals are important because they:", 
                Arrays.asList("Reduce emotional stakes", "Drive actions and narrative progression", "Replace screenplay structure", "Control camera movement"), 1));

            list.add(new QuizQuestion("What is the danger of poorly developed characters?", 
                Arrays.asList("Stronger audience immersion", "Emotional disconnection and weak storytelling", "Better pacing automatically", "Increased realism"), 1));

            list.add(new QuizQuestion("Supporting characters mainly exist to:", 
                Arrays.asList("Replace protagonists", "Support themes, conflict, and protagonist growth", "Fill empty scenes only", "Improve lighting setups"), 1));

            list.add(new QuizQuestion("Which type of conflict MOST directly shapes character transformation?", 
                Arrays.asList("Emotional and moral conflict", "Camera malfunction", "Technical editing issues", "Background noise"), 0));

            list.add(new QuizQuestion("Why do writers use contrasting characters?", 
                Arrays.asList("To confuse viewers", "To highlight personality traits and themes", "To replace dialogue scenes", "To reduce narrative clarity"), 1));

            list.add(new QuizQuestion("Successful character development ultimately helps audiences:", 
                Arrays.asList("Emotionally connect and invest in the story", "Ignore emotional storytelling", "Focus only on technical visuals", "Avoid narrative engagement"), 0));

        } else if (title.contains("Dialogues")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of dialogue in a screenplay?", 
                Arrays.asList("Filling silence only", "Revealing character and advancing the story", "Replacing visuals completely", "Controlling camera movement"), 1));

            list.add(new QuizQuestion("Powerful dialogue should primarily sound:", 
                Arrays.asList("Artificial and overly dramatic", "Natural and emotionally meaningful", "Robotic and technical", "Completely unrealistic"), 1));

            list.add(new QuizQuestion("What does “subtext” in dialogue mean?", 
                Arrays.asList("Subtitle formatting", "Hidden meaning beneath spoken words", "Editing instructions", "Camera angle notation"), 1));

            list.add(new QuizQuestion("Why is conflict important in dialogue scenes?", 
                Arrays.asList("It reduces audience engagement", "It creates tension and emotional interest", "It replaces character development", "It slows pacing intentionally"), 1));

            list.add(new QuizQuestion("Which dialogue mistake MOST weakens a scene?", 
                Arrays.asList("Emotional realism", "Exposition-heavy unnatural speech", "Character-specific voice", "Motivated conversation"), 1));

            list.add(new QuizQuestion("A character’s dialogue should reflect:", 
                Arrays.asList("Random vocabulary only", "Personality, background, and emotional state", "Camera lens settings", "Editing software knowledge"), 1));

            list.add(new QuizQuestion("Why are pauses important in dialogue writing?", 
                Arrays.asList("They improve internet speed", "They create rhythm, tension, and realism", "They replace visual storytelling", "They reduce emotional impact"), 1));

            list.add(new QuizQuestion("Which type of dialogue is MOST engaging?", 
                Arrays.asList("Direct exposition only", "Emotionally layered and purposeful dialogue", "Constant shouting", "Repetitive conversation"), 1));

            list.add(new QuizQuestion("What is the danger of overly realistic dialogue?", 
                Arrays.asList("Better pacing automatically", "It may become boring or unfocused", "Stronger cinematic rhythm", "Increased emotional depth always"), 1));

            list.add(new QuizQuestion("Dialogue pacing mainly affects:", 
                Arrays.asList("Camera battery performance", "Emotional flow and audience engagement", "Lighting consistency", "Theatre acoustics only"), 1));

            list.add(new QuizQuestion("Why should each major character have a unique voice?", 
                Arrays.asList("To confuse the audience", "To make personalities distinct and believable", "To reduce emotional realism", "To replace characterization"), 1));

            list.add(new QuizQuestion("What is exposition in dialogue?", 
                Arrays.asList("Hidden emotional meaning", "Information revealed through conversation", "Camera direction notes", "Visual symbolism only"), 1));

            list.add(new QuizQuestion("Which dialogue technique creates suspense?", 
                Arrays.asList("Revealing everything immediately", "Withholding information strategically", "Flat emotional tone", "Repeating identical lines"), 1));

            list.add(new QuizQuestion("Why is brevity often important in film dialogue?", 
                Arrays.asList("It weakens storytelling", "Visual storytelling works better with concise speech", "It removes emotional depth", "It replaces pacing entirely"), 1));

            list.add(new QuizQuestion("Emotional dialogue is MOST effective when:", 
                Arrays.asList("Characters explain every feeling directly", "Emotion is implied through actions and subtext", "Dialogue becomes extremely long", "Every line sounds poetic"), 1));

            list.add(new QuizQuestion("What is the PRIMARY role of silence in dialogue scenes?", 
                Arrays.asList("Technical failure", "Creating emotional emphasis and tension", "Replacing editing transitions", "Reducing visual storytelling"), 1));

            list.add(new QuizQuestion("Why do screenwriters avoid “on-the-nose” dialogue?", 
                Arrays.asList("It is too subtle", "It feels overly obvious and unnatural", "It improves emotional realism", "It strengthens subtext automatically"), 1));

            list.add(new QuizQuestion("Dialogue should ALWAYS support:", 
                Arrays.asList("Random pacing changes", "Character, conflict, and story progression", "Technical camera settings", "Editing workflow only"), 1));

            list.add(new QuizQuestion("Which dialogue style BEST fits high-tension scenes?", 
                Arrays.asList("Emotionless conversation", "Sharp, purposeful exchanges with emotional pressure", "Long exposition speeches only", "Completely silent interaction"), 1));

            list.add(new QuizQuestion("A memorable cinematic dialogue usually:", 
                Arrays.asList("Feels emotionally authentic and impactful", "Exists only for exposition", "Ignores character personality", "Repeats information constantly"), 0));

        } else if (title.contains("Scene Construction")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of scene construction in screenwriting?", 
                Arrays.asList("Improving camera quality", "Structuring scenes to advance story and emotion", "Designing movie posters", "Managing ticket sales"), 1));

            list.add(new QuizQuestion("Every strong scene should contain:", 
                Arrays.asList("Random dialogue only", "A clear objective, conflict, and outcome", "Background music only", "Technical instructions only"), 1));

            list.add(new QuizQuestion("What is a scene objective?", 
                Arrays.asList("Camera movement direction", "What a character wants within the scene", "Editing transition style", "Lighting arrangement"), 1));

            list.add(new QuizQuestion("Why is conflict important in scene construction?", 
                Arrays.asList("It weakens pacing", "It creates tension and engagement", "It replaces character development", "It slows storytelling intentionally"), 1));

            list.add(new QuizQuestion("A scene should ideally begin:", 
                Arrays.asList("Before anything important happens", "As close as possible to the dramatic action", "After the climax", "With random exposition only"), 1));

            list.add(new QuizQuestion("What is the PRIMARY role of scene transitions?", 
                Arrays.asList("Confusing the audience", "Maintaining narrative flow between scenes", "Replacing dialogue", "Increasing render speed"), 1));

            list.add(new QuizQuestion("Which scene construction mistake MOST weakens storytelling?", 
                Arrays.asList("Clear conflict", "Scenes without purpose or progression", "Emotional stakes", "Motivated character actions"), 1));

            list.add(new QuizQuestion("Why are emotional stakes important in scenes?", 
                Arrays.asList("They reduce audience involvement", "They increase emotional investment and tension", "They replace cinematography", "They improve audio quality"), 1));

            list.add(new QuizQuestion("A scene climax refers to:", 
                Arrays.asList("Opening shot only", "The peak emotional or dramatic moment within the scene", "Editing transition", "Camera lens selection"), 1));

            list.add(new QuizQuestion("What is the purpose of visual storytelling in scene construction?", 
                Arrays.asList("Replacing actors completely", "Conveying meaning through actions and imagery", "Reducing emotional depth", "Improving internet connection"), 1));

            list.add(new QuizQuestion("Why should scenes avoid unnecessary exposition?", 
                Arrays.asList("It strengthens realism automatically", "It slows pacing and weakens engagement", "It improves tension", "It replaces dialogue"), 1));

            list.add(new QuizQuestion("Which element MOST directly controls scene pacing?", 
                Arrays.asList("Dialogue rhythm and shot timing", "Costume color", "Ticket pricing", "Camera battery life"), 0));

            list.add(new QuizQuestion("A turning point in a scene usually:", 
                Arrays.asList("Maintains emotional stability", "Changes the emotional or narrative direction", "Repeats information only", "Removes character conflict"), 1));

            list.add(new QuizQuestion("Why is subtext important in scene construction?", 
                Arrays.asList("It explains every emotion directly", "It adds emotional depth beneath the dialogue", "It replaces visual storytelling", "It reduces audience interpretation"), 1));

            list.add(new QuizQuestion("What is the benefit of ending scenes late?", 
                Arrays.asList("It weakens pacing", "It keeps storytelling dynamic and avoids unnecessary moments", "It removes emotional payoff", "It reduces audience immersion"), 1));

            list.add(new QuizQuestion("Which scene element MOST strengthens audience immersion?", 
                Arrays.asList("Emotional realism and motivated character behavior", "Random camera movement", "Technical exposition only", "Flat dialogue"), 0));

            list.add(new QuizQuestion("Why are scene entrances and exits important?", 
                Arrays.asList("They control internet buffering", "They shape pacing and emotional rhythm", "They replace transitions", "They improve audio mixing"), 1));

            list.add(new QuizQuestion("A visually dynamic scene often includes:", 
                Arrays.asList("Static emotional energy only", "Movement, composition, and visual contrast", "Random continuity", "Minimal storytelling focus"), 1));

            list.add(new QuizQuestion("Which principle ensures that every scene contributes meaningfully to the screenplay?", 
                Arrays.asList("Narrative purpose", "Silent continuity", "Random pacing", "Flat characterization"), 0));

            list.add(new QuizQuestion("Effective scene construction ultimately creates:", 
                Arrays.asList("Emotional engagement and narrative momentum", "Audience confusion only", "Technical realism without story", "Minimal dramatic tension"), 0));

        } else if (title.contains("Screenplay Formatting")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of screenplay formatting?", 
                Arrays.asList("Improving internet speed", "Presenting scripts in an industry-standard readable format", "Replacing storytelling", "Controlling camera movement"), 1));

            list.add(new QuizQuestion("Which font is MOST commonly used in professional screenplays?", 
                Arrays.asList("Arial", "Courier 12 pt", "Times New Roman", "Calibri"), 1));

            list.add(new QuizQuestion("Why is Courier font traditionally used in screenwriting?", 
                Arrays.asList("It improves visual effects", "One page roughly equals one minute of screen time", "It reduces production cost", "It increases render speed"), 1));

            list.add(new QuizQuestion("A scene heading is ALSO known as:", 
                Arrays.asList("Action line", "Slugline", "Dialogue cue", "Transition line"), 1));

            list.add(new QuizQuestion("What does “INT.” in a slugline mean?", 
                Arrays.asList("International", "Interior location", "Intro sequence", "Internal conflict"), 1));

            list.add(new QuizQuestion("“EXT.” in screenplay formatting stands for:", 
                Arrays.asList("External conflict", "Exterior location", "Extra dialogue", "Editing transition"), 1));

            list.add(new QuizQuestion("A proper slugline usually contains:", 
                Arrays.asList("Character emotion only", "Location and time of day", "Camera settings", "Sound effects only"), 1));

            list.add(new QuizQuestion("Action lines in a screenplay describe:", 
                Arrays.asList("Camera battery details", "Visual actions happening on screen", "Ticket booking information", "Editing software shortcuts"), 1));

            list.add(new QuizQuestion("Dialogue is formatted:", 
                Arrays.asList("On the far left margin", "Centered beneath the character’s name", "Inside action paragraphs", "At the bottom of the page"), 1));

            list.add(new QuizQuestion("Parentheticals are mainly used to:", 
                Arrays.asList("Explain lighting setups", "Give brief performance direction within dialogue", "Replace action lines", "Control editing rhythm"), 1));

            list.add(new QuizQuestion("What is a transition in screenplay formatting?", 
                Arrays.asList("Character backstory", "Editing cue between scenes", "Dialogue interruption", "Camera movement only"), 1));

            list.add(new QuizQuestion("Why should screenplay formatting remain clean and simple?", 
                Arrays.asList("To confuse readers", "To improve readability and professional presentation", "To replace storytelling quality", "To reduce emotional impact"), 1));

            list.add(new QuizQuestion("Overusing camera directions in scripts is generally considered:", 
                Arrays.asList("Professional and necessary always", "Distracting and restrictive", "Emotionally engaging", "Helpful for every screenplay"), 1));

            list.add(new QuizQuestion("A montage sequence is used to:", 
                Arrays.asList("Show unrelated scenes randomly", "Compress time through multiple connected visuals", "Replace dialogue entirely", "Slow pacing intentionally"), 1));

            list.add(new QuizQuestion("What is the PRIMARY purpose of white space in screenplay formatting?", 
                Arrays.asList("Increasing file size", "Improving readability and pacing perception", "Replacing dialogue", "Controlling cinematography"), 1));

            list.add(new QuizQuestion("Why are screenplay pages standardized?", 
                Arrays.asList("To limit creativity", "To help estimate screen time and production planning", "To reduce emotional storytelling", "To improve sound design"), 1));

            list.add(new QuizQuestion("Which screenplay element introduces a speaking character?", 
                Arrays.asList("Slugline", "Character cue/name", "Transition line", "Fade out"), 1));

            list.add(new QuizQuestion("What formatting mistake MOST weakens professionalism?", 
                Arrays.asList("Clear scene headings", "Inconsistent spacing and structure", "Proper dialogue alignment", "Concise action lines"), 1));

            list.add(new QuizQuestion("“FADE OUT” in screenplay formatting usually indicates:", 
                Arrays.asList("Start of a scene", "End of the screenplay or sequence", "Character flashback", "Dialogue interruption"), 1));

            list.add(new QuizQuestion("Proper screenplay formatting ultimately helps:", 
                Arrays.asList("Readers visualize the film clearly and efficiently", "Replace storytelling quality", "Reduce narrative structure", "Ignore pacing completely"), 0));

        } else if (title.contains("Visual Writing Techniques")) {
            list.add(new QuizQuestion("What is the PRIMARY goal of visual writing in screenwriting?", 
                Arrays.asList("Improving audio quality", "Conveying story through imagery and action", "Replacing cinematography", "Controlling editing software"), 1));

            list.add(new QuizQuestion("Visual writing mainly helps audiences to:", 
                Arrays.asList("Read technical instructions", "Experience the story cinematically", "Ignore emotional storytelling", "Focus only on dialogue"), 1));

            list.add(new QuizQuestion("Which principle BEST defines “show, don’t tell”?", 
                Arrays.asList("Explaining every emotion directly", "Revealing meaning through actions and visuals", "Using long exposition speeches", "Avoiding visual storytelling"), 1));

            list.add(new QuizQuestion("Why are strong visual details important in screenwriting?", 
                Arrays.asList("They weaken pacing", "They help readers imagine scenes vividly", "They replace character development", "They reduce cinematic quality"), 1));

            list.add(new QuizQuestion("A visual metaphor in filmmaking is used to:", 
                Arrays.asList("Replace dialogue completely", "Symbolize deeper emotional or thematic meaning", "Improve render speed", "Reduce audience interpretation"), 1));

            list.add(new QuizQuestion("Which screenplay element MOST supports visual storytelling?", 
                Arrays.asList("Action lines", "Audio descriptions only", "Subtitle formatting", "Editing transitions"), 0));

            list.add(new QuizQuestion("Why should visual descriptions remain concise?", 
                Arrays.asList("To confuse readers", "To maintain readability and pacing", "To remove cinematic detail", "To reduce emotional depth"), 1));

            list.add(new QuizQuestion("Which technique MOST effectively creates cinematic imagery?", 
                Arrays.asList("Generic descriptions", "Specific and emotionally charged visuals", "Random exposition", "Flat dialogue"), 1));

            list.add(new QuizQuestion("Visual writing is strongest when it:", 
                Arrays.asList("Focus only on technical camera directions", "Supports emotion, mood, and character behavior", "Avoids symbolism completely", "Replaces screenplay structure"), 1));

            list.add(new QuizQuestion("Why is body language important in visual storytelling?", 
                Arrays.asList("It replaces cinematography", "It communicates emotion without dialogue", "It controls pacing automatically", "It reduces character depth"), 1));

            list.add(new QuizQuestion("What is the danger of overly descriptive action writing?", 
                Arrays.asList("Better pacing automatically", "Slower readability and weaker narrative flow", "Stronger emotional engagement", "Improved visual imagination"), 1));

            list.add(new QuizQuestion("Which visual technique can symbolize isolation?", 
                Arrays.asList("Tight group framing", "Negative space around a character", "Fast-paced montage", "Flat composition"), 1));

            list.add(new QuizQuestion("Why do screenwriters use symbolism in visuals?", 
                Arrays.asList("To reduce audience interpretation", "To add thematic depth and emotional meaning", "To replace story structure", "To improve technical quality"), 1));

            list.add(new QuizQuestion("Effective visual writing often focuses on:", 
                Arrays.asList("Technical camera settings only", "What audiences can see and emotionally feel", "Editing software instructions", "Internet buffering"), 1));

            list.add(new QuizQuestion("Which storytelling element MOST strengthens cinematic atmosphere?", 
                Arrays.asList("Emotionally meaningful imagery", "Flat exposition only", "Random visual details", "Long technical paragraphs"), 0));

            list.add(new QuizQuestion("Why are sensory details useful in visual writing?", 
                Arrays.asList("They weaken pacing", "They create immersion and realism", "They replace dialogue completely", "They remove emotional depth"), 1));

            list.add(new QuizQuestion("What is the PRIMARY role of visual contrast?", 
                Arrays.asList("Reducing visual interest", "Highlighting emotional or thematic differences", "Replacing pacing", "Controlling audio levels"), 1));

            list.add(new QuizQuestion("Which writing mistake MOST weakens visual storytelling?", 
                Arrays.asList("Specific imagery", "Over-explaining emotions instead of showing them visually", "Emotional symbolism", "Strong scene atmosphere"), 1));

            list.add(new QuizQuestion("Visual writing should ALWAYS support:", 
                Arrays.asList("Character, mood, and narrative progression", "Random pacing changes", "Technical editing instructions only", "Dialogue repetition"), 0));

            list.add(new QuizQuestion("Strong visual writing ultimately helps audiences:", 
                Arrays.asList("Feel emotionally immersed in the cinematic world", "Focus only on technical filmmaking", "Ignore emotional storytelling", "Experience weaker pacing"), 0));

        } else if (title.contains("Writing Plot Twists")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of a plot twist in storytelling?", 
                Arrays.asList("Slowing the narrative", "Surprising the audience while advancing the story", "Replacing character development", "Improving cinematography"), 1));

            list.add(new QuizQuestion("A successful plot twist should primarily feel:", 
                Arrays.asList("Completely random and unrelated", "Surprising yet believable in hindsight", "Technically complicated only", "Emotionally disconnected"), 1));

            list.add(new QuizQuestion("Foreshadowing in plot twists is used to:", 
                Arrays.asList("Reveal the twist immediately", "Plant subtle clues before the reveal", "Remove suspense completely", "Replace dialogue scenes"), 1));

            list.add(new QuizQuestion("Which storytelling mistake MOST weakens a plot twist?", 
                Arrays.asList("Proper setup", "Twists without narrative logic", "Emotional stakes", "Character-driven conflict"), 1));

            list.add(new QuizQuestion("A twist ending is MOST effective when it:", 
                Arrays.asList("Contradicts the entire story randomly", "Recontextualizes previous events meaningfully", "Ignores character motivation", "Exists only for shock value"), 1));

            list.add(new QuizQuestion("Why is audience expectation important in writing twists?", 
                Arrays.asList("It should always be ignored", "Twists work by manipulating expectations creatively", "It replaces suspense", "It weakens emotional drama"), 1));

            list.add(new QuizQuestion("Which element MOST strengthens emotional impact in a twist?", 
                Arrays.asList("Random visual effects", "Strong connection to character and conflict", "Flat pacing", "Technical exposition only"), 1));

            list.add(new QuizQuestion("A “red herring” in storytelling is:", 
                Arrays.asList("The final climax scene", "Misleading information used to distract the audience", "A visual metaphor", "A screenplay formatting technique"), 1));

            list.add(new QuizQuestion("Why should plot twists remain consistent with character behavior?", 
                Arrays.asList("To confuse audiences intentionally", "To maintain realism and narrative credibility", "To reduce emotional engagement", "To replace suspense entirely"), 1));

            list.add(new QuizQuestion("What is the danger of overusing twists?", 
                Arrays.asList("Stronger pacing automatically", "Audience fatigue and reduced emotional impact", "Better narrative clarity", "Increased realism naturally"), 1));

            list.add(new QuizQuestion("Which genre MOST frequently relies on plot twists?", 
                Arrays.asList("Slice-of-life comedy only", "Thriller and mystery films", "Silent documentaries only", "Experimental art films only"), 1));

            list.add(new QuizQuestion("Why is timing important for a plot twist?", 
                Arrays.asList("It controls lighting quality", "It affects surprise, pacing, and emotional payoff", "It replaces foreshadowing", "It improves rendering speed"), 1));

            list.add(new QuizQuestion("A character-based twist is strongest when it reveals:", 
                Arrays.asList("Random technical details", "Hidden motivations or emotional truth", "Camera settings", "Editing continuity"), 1));

            list.add(new QuizQuestion("Which technique MOST effectively hides a twist from audiences?", 
                Arrays.asList("Revealing clues too obviously", "Directing attention toward another narrative focus", "Removing foreshadowing entirely", "Flat storytelling"), 1));

            list.add(new QuizQuestion("Why should twists affect the story significantly?", 
                Arrays.asList("Minor twists are always stronger", "Meaningful consequences increase emotional impact", "Twists should exist only for surprise", "Emotional stakes weaken twists"), 1));

            list.add(new QuizQuestion("A reveal scene should ideally create:", 
                Arrays.asList("Emotional confusion only", "Shock, realization, and narrative clarity", "Random pacing changes", "Minimal audience reaction"), 1));

            list.add(new QuizQuestion("Which storytelling principle ensures twists feel earned?", 
                Arrays.asList("Narrative setup and payoff", "Random exposition", "Silent continuity", "Flat pacing"), 0));

            list.add(new QuizQuestion("What role does suspense play before a twist?", 
                Arrays.asList("Weakening audience curiosity", "Building anticipation and tension", "Replacing character arcs", "Slowing narrative progression only"), 1));

            list.add(new QuizQuestion("Why are psychological twists often powerful?", 
                Arrays.asList("They focus only on visuals", "They challenge audience perception and emotional assumptions", "They avoid emotional conflict", "They weaken realism"), 1));

            list.add(new QuizQuestion("A memorable plot twist ultimately makes audiences:", 
                Arrays.asList("Emotionally disconnected", "Reinterpret the story in a new way", "Ignore previous scenes", "Focus only on technical filmmaking"), 1));

        } else if (title.contains("Script Rewriting & Polishing")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of rewriting a screenplay?", 
                Arrays.asList("Increasing file size", "Improving story, dialogue, pacing, and emotional impact", "Replacing cinematography", "Reducing character depth"), 1));

            list.add(new QuizQuestion("Script polishing mainly focuses on:", 
                Arrays.asList("Camera equipment selection", "Refining clarity, flow, and professionalism", "Audio mastering only", "Theatre management"), 1));

            list.add(new QuizQuestion("Which screenplay element is MOST commonly improved during rewrites?", 
                Arrays.asList("Internet speed", "Character development and dialogue", "Lighting setup only", "Camera battery life"), 1));

            list.add(new QuizQuestion("Why is rewriting considered essential in filmmaking?", 
                Arrays.asList("First drafts are usually perfect", "Strong scripts evolve through revision and refinement", "It weakens creativity", "It removes emotional realism"), 1));

            list.add(new QuizQuestion("What is the MAIN goal of cutting unnecessary scenes?", 
                Arrays.asList("Reducing emotional engagement", "Improving pacing and narrative focus", "Replacing story structure", "Removing conflict"), 1));

            list.add(new QuizQuestion("Which issue MOST weakens screenplay pacing?", 
                Arrays.asList("Clear scene objectives", "Repetitive or unnecessary scenes", "Emotional conflict", "Strong visual storytelling"), 1));

            list.add(new QuizQuestion("Dialogue polishing mainly helps to:", 
                Arrays.asList("Make speech more robotic", "Improve realism, subtext, and emotional impact", "Remove character personality", "Replace visual storytelling"), 1));

            list.add(new QuizQuestion("Why is feedback important during rewriting?", 
                Arrays.asList("It slows the creative process", "It reveals weaknesses the writer may overlook", "It replaces the writer’s vision", "It removes originality automatically"), 1));

            list.add(new QuizQuestion("What is the danger of excessive exposition in scripts?", 
                Arrays.asList("Stronger suspense automatically", "Slower pacing and reduced engagement", "Better emotional realism", "Improved narrative flow"), 1));

            list.add(new QuizQuestion("A polished screenplay should feel:", 
                Arrays.asList("Emotionally inconsistent", "Focused, cinematic, and emotionally engaging", "Random and experimental only", "Technically complicated"), 1));

            list.add(new QuizQuestion("Why do writers remove weak dialogue during rewrites?", 
                Arrays.asList("To reduce emotional realism", "To strengthen character voice and pacing", "To replace character arcs", "To increase script length unnecessarily"), 1));

            list.add(new QuizQuestion("What is narrative clarity?", 
                Arrays.asList("Random storytelling structure", "Easy understanding of story progression and character motivation", "Visual effects quality", "Editing transition style"), 1));

            list.add(new QuizQuestion("Which screenplay principle helps keep scenes meaningful?", 
                Arrays.asList("Narrative economy", "Silent continuity", "Random sequencing", "Flat pacing"), 0));

            list.add(new QuizQuestion("Rewriting scene transitions mainly improves:", 
                Arrays.asList("Emotional and narrative flow", "Internet connectivity", "Camera movement only", "Audio synchronization"), 0));

            list.add(new QuizQuestion("What is the PRIMARY benefit of tightening action descriptions?", 
                Arrays.asList("Reduced readability", "Faster pacing and clearer visualization", "Weaker cinematic flow", "Increased exposition"), 1));

            list.add(new QuizQuestion("Why should screenwriters review character consistency during rewrites?", 
                Arrays.asList("To create random emotional behavior", "To maintain believable motivations and arcs", "To reduce realism intentionally", "To replace dialogue scenes"), 1));

            list.add(new QuizQuestion("Which rewriting mistake can weaken originality?", 
                Arrays.asList("Refining emotional beats", "Over-editing until the script loses personality", "Removing repetitive scenes", "Improving dialogue rhythm"), 1));

            list.add(new QuizQuestion("A strong rewrite usually strengthens:", 
                Arrays.asList("Stakes, pacing, and emotional payoff", "Technical confusion", "Random visual structure", "Flat characterization"), 0));

            list.add(new QuizQuestion("Why is reading a script aloud useful during polishing?", 
                Arrays.asList("It weakens pacing", "It reveals unnatural dialogue and rhythm problems", "It replaces feedback completely", "It reduces emotional depth"), 1));

            list.add(new QuizQuestion("Effective script rewriting ultimately helps to:", 
                Arrays.asList("Create a more cinematic, emotionally impactful screenplay", "Remove storytelling focus", "Ignore audience engagement", "Eliminate narrative tension"), 0));

        } else if (title.contains("Introduction to Cinematography")) {
            list.add(new QuizQuestion("What is the PRIMARY role of cinematography in filmmaking?", 
                Arrays.asList("Writing dialogue only", "Visually telling the story through camera and lighting", "Managing theatre tickets", "Recording background music"), 1));

            list.add(new QuizQuestion("A cinematographer is ALSO called:", 
                Arrays.asList("Art Director", "Director of Photography (DOP)", "Sound Designer", "Screenwriter"), 1));

            list.add(new QuizQuestion("Which element MOST strongly influences cinematic mood?", 
                Arrays.asList("Internet speed", "Lighting", "Ticket pricing", "Subtitle font"), 1));

            list.add(new QuizQuestion("Cinematography mainly helps audiences to:", 
                Arrays.asList("Focus only on dialogue", "Experience emotion visually", "Ignore character emotion", "Replace storytelling"), 1));

            list.add(new QuizQuestion("What is framing in cinematography?", 
                Arrays.asList("Editing scenes together", "Arranging visual elements within the camera shot", "Recording audio", "Managing actors only"), 1));

            list.add(new QuizQuestion("Why is camera movement important?", 
                Arrays.asList("It increases render speed", "It guides emotion and audience attention", "It replaces dialogue completely", "It controls internet buffering"), 1));

            list.add(new QuizQuestion("Which shot type BEST shows emotional detail?", 
                Arrays.asList("Extreme long shot", "Close-up shot", "Establishing shot", "Wide landscape shot"), 1));

            list.add(new QuizQuestion("What does composition primarily affect?", 
                Arrays.asList("Audio clarity", "Visual balance and storytelling", "File compression", "Battery performance"), 1));

            list.add(new QuizQuestion("Why is lighting direction important?", 
                Arrays.asList("It controls screenplay structure", "It shapes depth, mood, and realism", "It replaces editing", "It removes emotional tension"), 1));

            list.add(new QuizQuestion("A low-angle shot often makes a character appear:", 
                Arrays.asList("Weak and powerless", "Dominant or powerful", "Emotionally distant only", "Technically unrealistic"), 1));

            list.add(new QuizQuestion("Which cinematography element creates visual depth?", 
                Arrays.asList("Flat framing only", "Foreground, middle ground, and background layering", "Random camera movement", "Silent dialogue scenes"), 1));

            list.add(new QuizQuestion("Why do filmmakers use color palettes?", 
                Arrays.asList("To improve internet speed", "To create emotional tone and visual identity", "To replace story structure", "To reduce pacing"), 1));

            list.add(new QuizQuestion("Handheld camera movement usually creates:", 
                Arrays.asList("Stability and calmness only", "Realism and urgency", "Perfect symmetry", "Emotional distance"), 1));

            list.add(new QuizQuestion("What is the purpose of an establishing shot?", 
                Arrays.asList("Showing emotional close-up only", "Introducing location and atmosphere", "Replacing dialogue scenes", "Improving rendering quality"), 1));

            list.add(new QuizQuestion("Cinematography collaboration is MOST important between:", 
                Arrays.asList("Director and cinematographer", "Editor and audience", "Producer and theatre owner", "Sound engineer and costume designer"), 0));

            list.add(new QuizQuestion("Which lighting style is commonly used for suspense?", 
                Arrays.asList("High-key lighting", "Low-key lighting", "Flat lighting", "Natural daylight only"), 1));

            list.add(new QuizQuestion("Why is visual continuity important?", 
                Arrays.asList("It weakens immersion", "It maintains smooth storytelling flow", "It replaces pacing", "It removes emotional impact"), 1));

            list.add(new QuizQuestion("What does depth of field control?", 
                Arrays.asList("Audio layering", "Focus range within the image", "Screenplay formatting", "Camera battery performance"), 1));

            list.add(new QuizQuestion("Cinematography should ALWAYS support:", 
                Arrays.asList("Random experimentation only", "Storytelling and emotional immersion", "Technical complexity only", "Flat visual composition"), 1));

            list.add(new QuizQuestion("Successful cinematography ultimately helps audiences:", 
                Arrays.asList("Emotionally connect with the cinematic world", "Ignore visual storytelling", "Focus only on technical filmmaking", "Experience weaker immersion"), 0));

        } else if (title.contains("Camera Angles & Shot Types")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of camera angles in filmmaking?", 
                Arrays.asList("Improving internet speed", "Influencing audience emotion and perception", "Managing theatre lighting", "Replacing dialogue"), 1));

            list.add(new QuizQuestion("A low-angle shot usually makes a character appear:", 
                Arrays.asList("Weak and vulnerable", "Powerful and dominant", "Emotionally disconnected", "Technically unrealistic"), 1));

            list.add(new QuizQuestion("A high-angle shot often creates the feeling of:", 
                Arrays.asList("Strength and control", "Weakness or vulnerability", "Emotional superiority", "Cinematic balance only"), 1));

            list.add(new QuizQuestion("Which shot type is BEST for showing facial emotions?", 
                Arrays.asList("Wide shot", "Close-up shot", "Establishing shot", "Long shot"), 1));

            list.add(new QuizQuestion("What is the purpose of an establishing shot?", 
                Arrays.asList("Revealing emotional detail only", "Showing location and atmosphere", "Replacing character dialogue", "Improving pacing"), 1));

            list.add(new QuizQuestion("A Dutch angle is mainly used to create:", 
                Arrays.asList("Emotional stability", "Psychological tension or unease", "Romantic atmosphere only", "Technical realism"), 1));

            list.add(new QuizQuestion("What does a medium shot commonly focus on?", 
                Arrays.asList("Large environment only", "Character interaction and body language", "Technical camera setup", "Audio synchronization"), 1));

            list.add(new QuizQuestion("An extreme close-up is MOST effective for:", 
                Arrays.asList("Showing landscapes", "Highlighting tiny emotional or visual details", "Replacing dialogue scenes", "Creating visual distance"), 1));

            list.add(new QuizQuestion("Wide shots are primarily used to:", 
                Arrays.asList("Show environment and spatial relationships", "Reveal emotional tears only", "Replace cinematography", "Improve render speed"), 0));

            list.add(new QuizQuestion("What is the emotional effect of eye-level camera angles?", 
                Arrays.asList("Natural and balanced perspective", "Extreme intimidation only", "Psychological confusion", "Visual distortion"), 0));

            list.add(new QuizQuestion("A POV (Point of View) shot helps audiences:", 
                Arrays.asList("Observe from a detached perspective", "Experience events through a character’s eyes", "Focus only on background visuals", "Ignore emotional storytelling"), 1));

            list.add(new QuizQuestion("Which shot type is MOST commonly used for dialogue scenes?", 
                Arrays.asList("Medium shot", "Drone shot", "Overhead shot only", "Extreme long shot"), 0));

            list.add(new QuizQuestion("Why are shot variations important in filmmaking?", 
                Arrays.asList("To confuse viewers intentionally", "To maintain visual interest and emotional rhythm", "To replace pacing", "To avoid storytelling focus"), 1));

            list.add(new QuizQuestion("What does an over-the-shoulder shot mainly emphasize?", 
                Arrays.asList("Landscape environment", "Conversation and relationship dynamics", "Technical camera movement", "Lighting contrast only"), 1));

            list.add(new QuizQuestion("Which shot type BEST conveys isolation?", 
                Arrays.asList("Tight group framing", "Wide shot with negative space", "Medium close-up only", "Balanced composition"), 1));

            list.add(new QuizQuestion("A tracking shot usually creates:", 
                Arrays.asList("Static emotional energy", "Dynamic movement and immersion", "Flat storytelling", "Minimal audience engagement"), 1));

            list.add(new QuizQuestion("Why is shot composition important?", 
                Arrays.asList("It replaces narrative structure", "It guides audience focus and emotional interpretation", "It controls internet speed", "It reduces visual storytelling"), 1));

            list.add(new QuizQuestion("Which angle is MOST effective for creating intimidation?", 
                Arrays.asList("High-angle shot", "Low-angle shot", "Eye-level shot", "Neutral framing"), 1));

            list.add(new QuizQuestion("Camera angles should ALWAYS support:", 
                Arrays.asList("Random experimentation only", "Storytelling and emotional tone", "Technical complexity only", "Flat cinematic style"), 1));

            list.add(new QuizQuestion("Effective use of shot types ultimately helps audiences:", 
                Arrays.asList("Feel emotionally immersed in the story", "Focus only on technical filmmaking", "Ignore visual storytelling", "Experience weaker pacing"), 0));

        } else if (title.contains("Lighting Techniques")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of lighting in cinematography?", 
                Arrays.asList("Increasing internet speed", "Creating mood, depth, and visual storytelling", "Replacing dialogue", "Managing camera batteries"), 1));

            list.add(new QuizQuestion("High-key lighting is MOST commonly associated with:", 
                Arrays.asList("Horror and suspense", "Bright, cheerful, and low-contrast scenes", "Psychological tension only", "Emotional isolation"), 1));

            list.add(new QuizQuestion("Low-key lighting mainly creates:", 
                Arrays.asList("Happiness and warmth only", "Mystery, tension, and dramatic contrast", "Flat emotional tone", "Neutral visual atmosphere"), 1));

            list.add(new QuizQuestion("Which lighting setup is MOST commonly used in filmmaking?", 
                Arrays.asList("Two-point lighting", "Three-point lighting", "Natural lighting only", "Flash lighting"), 1));

            list.add(new QuizQuestion("In three-point lighting, the key light serves as:", 
                Arrays.asList("Background separation only", "Main source of illumination", "Shadow removal only", "Environmental lighting"), 1));

            list.add(new QuizQuestion("What is the purpose of a fill light?", 
                Arrays.asList("Increasing camera resolution", "Softening shadows created by the key light", "Replacing the key light", "Creating lens distortion"), 1));

            list.add(new QuizQuestion("A backlight is mainly used to:", 
                Arrays.asList("Flatten the image", "Separate the subject from the background", "Replace natural lighting", "Increase exposure only"), 1));

            list.add(new QuizQuestion("Which lighting style is MOST effective for thriller scenes?", 
                Arrays.asList("High-key lighting", "Low-key lighting", "Flat lighting", "Bright daylight only"), 1));

            list.add(new QuizQuestion("Natural lighting refers to:", 
                Arrays.asList("Artificial studio lights only", "Light from natural sources like the sun", "Digital color grading", "Camera flash usage"), 1));

            list.add(new QuizQuestion("What does lighting contrast primarily affect?", 
                Arrays.asList("Audio quality", "Visual mood and emotional intensity", "File compression", "Screenplay formatting"), 1));

            list.add(new QuizQuestion("Soft lighting usually creates:", 
                Arrays.asList("Harsh dramatic shadows", "Smooth and flattering visuals", "Extreme visual tension", "Technical distortion"), 1));

            list.add(new QuizQuestion("Hard lighting is MOST likely to produce:", 
                Arrays.asList("Gentle shadow transitions", "Sharp shadows and dramatic contrast", "Flat cinematic visuals", "Emotional neutrality"), 1));

            list.add(new QuizQuestion("Why is color temperature important in lighting?", 
                Arrays.asList("It controls internet buffering", "It affects emotional tone and realism", "It replaces cinematography", "It reduces pacing"), 1));

            list.add(new QuizQuestion("Warm lighting tones generally create feelings of:", 
                Arrays.asList("Coldness and fear", "Comfort, intimacy, or warmth", "Technical realism only", "Emotional detachment"), 1));

            list.add(new QuizQuestion("Cool lighting tones are often used to suggest:", 
                Arrays.asList("Warm nostalgia only", "Isolation, tension, or calmness", "Happiness and celebration", "Random visual energy"), 1));

            list.add(new QuizQuestion("Why do cinematographers use shadows creatively?", 
                Arrays.asList("To reduce emotional storytelling", "To add mystery, depth, and symbolism", "To replace dialogue", "To flatten visual composition"), 1));

            list.add(new QuizQuestion("Motivated lighting refers to:", 
                Arrays.asList("Random placement of lights", "Lighting that appears naturally sourced within the scene", "Overexposed visuals only", "Technical rehearsal lighting"), 1));

            list.add(new QuizQuestion("Which lighting mistake MOST weakens cinematic quality?", 
                Arrays.asList("Controlled contrast", "Flat and emotionless illumination", "Purposeful shadow design", "Consistent color tone"), 1));

            list.add(new QuizQuestion("Lighting should ALWAYS support:", 
                Arrays.asList("Storytelling and emotional atmosphere", "Random experimentation only", "Technical camera settings", "Editing workflow exclusively"), 0));

            list.add(new QuizQuestion("Effective lighting ultimately helps audiences:", 
                Arrays.asList("Emotionally connect with the scene visually", "Ignore emotional storytelling", "Focus only on technical filmmaking", "Experience weaker immersion"), 0));

        } else if (title.contains("Composition & Framing")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of composition in cinematography?", 
                Arrays.asList("Improving internet speed", "Arranging visual elements to support storytelling", "Replacing dialogue", "Managing production schedules"), 1));

            list.add(new QuizQuestion("Framing mainly helps to:", 
                Arrays.asList("Control audio quality", "Guide audience attention within the shot", "Replace emotional storytelling", "Increase render speed"), 1));

            list.add(new QuizQuestion("What does the “Rule of Thirds” suggest?", 
                Arrays.asList("Placing subjects directly in the center always", "Dividing the frame into sections for balanced composition", "Using only three characters per frame", "Reducing visual depth"), 1));

            list.add(new QuizQuestion("Center framing is MOST commonly used to create:", 
                Arrays.asList("Chaos and imbalance", "Symmetry and focus", "Random tension", "Emotional confusion"), 1));

            list.add(new QuizQuestion("Negative space in composition usually helps to:", 
                Arrays.asList("Reduce emotional impact", "Emphasize isolation or emotional focus", "Flatten the visual image", "Replace lighting design"), 1));

            list.add(new QuizQuestion("Which composition technique MOST effectively creates visual depth?", 
                Arrays.asList("Flat background framing", "Layering foreground, middle ground, and background", "Random object placement", "Symmetrical close-ups only"), 1));

            list.add(new QuizQuestion("Leading lines are primarily used to:", 
                Arrays.asList("Improve internet buffering", "Direct audience attention visually", "Replace camera movement", "Reduce emotional immersion"), 1));

            list.add(new QuizQuestion("Symmetrical framing often creates feelings of:", 
                Arrays.asList("Chaos and unpredictability", "Balance, order, or tension", "Emotional detachment only", "Random cinematic style"), 1));

            list.add(new QuizQuestion("What is the PRIMARY purpose of visual balance in composition?", 
                Arrays.asList("Weakening audience focus", "Creating pleasing and emotionally effective imagery", "Replacing screenplay structure", "Improving sound mixing"), 1));

            list.add(new QuizQuestion("Wide framing is MOST useful for:", 
                Arrays.asList("Showing emotional facial detail only", "Revealing environment and spatial relationships", "Replacing cinematography", "Reducing visual storytelling"), 1));

            list.add(new QuizQuestion("Tight framing around a character often creates:", 
                Arrays.asList("Emotional distance", "Intimacy or tension", "Flat visual energy", "Random pacing"), 1));

            list.add(new QuizQuestion("What is the effect of unbalanced composition?", 
                Arrays.asList("Calmness and harmony", "Unease or visual tension", "Emotional neutrality", "Technical realism only"), 1));

            list.add(new QuizQuestion("Why is headroom important in framing?", 
                Arrays.asList("It controls audio clarity", "It maintains natural visual balance around the subject", "It replaces camera movement", "It improves rendering quality"), 1));

            list.add(new QuizQuestion("Which framing technique BEST emphasizes loneliness?", 
                Arrays.asList("Tight group composition", "Small subject surrounded by empty space", "Symmetrical close-up", "Flat centered framing"), 1));

            list.add(new QuizQuestion("Composition should ALWAYS support:", 
                Arrays.asList("Random visual experimentation only", "Storytelling and emotional meaning", "Technical complexity alone", "Editing workflow only"), 1));

            list.add(new QuizQuestion("Foreground framing can help to:", 
                Arrays.asList("Reduce cinematic depth", "Add immersion and perspective", "Replace lighting design", "Weaken audience focus"), 1));

            list.add(new QuizQuestion("Why do filmmakers use visual contrast in framing?", 
                Arrays.asList("To confuse viewers intentionally", "To highlight emotional or thematic differences", "To reduce visual interest", "To replace pacing"), 1));

            list.add(new QuizQuestion("Which composition mistake MOST weakens cinematic visuals?", 
                Arrays.asList("Purposeful framing choices", "Distracting or cluttered composition", "Emotional visual balance", "Clear focal points"), 1));

            list.add(new QuizQuestion("Dynamic composition often includes:", 
                Arrays.asList("Static emotional energy only", "Movement, depth, and directional focus", "Flat symmetrical visuals only", "Minimal storytelling purpose"), 1));

            list.add(new QuizQuestion("Effective composition and framing ultimately help audiences:", 
                Arrays.asList("Emotionally connect with the visual story", "Ignore cinematic immersion", "Focus only on technical filmmaking", "Experience weaker storytelling clarity"), 0));

        } else if (title.contains("Camera Movement")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of camera movement in filmmaking?", 
                Arrays.asList("Improving internet speed", "Enhancing storytelling and emotional immersion", "Replacing dialogue", "Managing production schedules"), 1));

            list.add(new QuizQuestion("A tracking shot mainly follows:", 
                Arrays.asList("Background lighting only", "Character or subject movement", "Audio equipment", "Editing transitions"), 1));

            list.add(new QuizQuestion("Which camera movement creates a smooth cinematic glide?", 
                Arrays.asList("Handheld shot", "Dolly movement", "Random zooming", "Static framing"), 1));

            list.add(new QuizQuestion("Handheld camera movement is MOST commonly used to create:", 
                Arrays.asList("Perfect visual stability", "Realism, urgency, or tension", "Flat cinematic tone", "Emotional distance"), 1));

            list.add(new QuizQuestion("A pan shot involves:", 
                Arrays.asList("Moving the camera vertically", "Rotating the camera horizontally", "Zooming digitally only", "Shaking the camera intentionally"), 1));

            list.add(new QuizQuestion("A tilt shot refers to:", 
                Arrays.asList("Horizontal camera rotation", "Vertical camera movement", "Character blocking", "Lens replacement"), 1));

            list.add(new QuizQuestion("What is the PRIMARY purpose of a zoom shot?", 
                Arrays.asList("Physically moving the camera", "Changing focal length to magnify or widen the image", "Replacing tracking movement", "Reducing emotional impact"), 1));

            list.add(new QuizQuestion("A crane shot is MOST effective for:", 
                Arrays.asList("Tight emotional close-ups only", "Large-scale dramatic movement and perspective", "Static dialogue scenes", "Flat visual composition"), 1));

            list.add(new QuizQuestion("Why is motivated camera movement important?", 
                Arrays.asList("It weakens storytelling clarity", "It supports emotional and narrative purpose", "It replaces dialogue entirely", "It increases render speed"), 1));

            list.add(new QuizQuestion("What emotional effect can slow camera movement create?", 
                Arrays.asList("Chaos and confusion only", "Tension, intimacy, or dramatic focus", "Emotional detachment", "Random pacing"), 1));

            list.add(new QuizQuestion("Fast camera movement is MOST commonly associated with:", 
                Arrays.asList("Calm reflective scenes", "Action, urgency, and excitement", "Emotional stillness", "Technical realism only"), 1));

            list.add(new QuizQuestion("Which camera movement MOST immerses audiences into a character’s perspective?", 
                Arrays.asList("Static wide shot", "POV movement", "Flat composition", "Symmetrical framing only"), 1));

            list.add(new QuizQuestion("Why should camera movement avoid being random?", 
                Arrays.asList("Random movement improves storytelling automatically", "Unmotivated movement can distract audiences", "It replaces emotional tension", "It improves continuity naturally"), 1));

            list.add(new QuizQuestion("A steadicam shot is mainly valued for:", 
                Arrays.asList("Shaky movement only", "Smooth movement while following action dynamically", "Flat cinematic rhythm", "Reducing visual immersion"), 1));

            list.add(new QuizQuestion("Camera movement should ALWAYS support:", 
                Arrays.asList("Random experimentation only", "Narrative emotion and storytelling", "Technical complexity alone", "Editing workflow exclusively"), 1));

            list.add(new QuizQuestion("Circular camera movement around a character often creates:", 
                Arrays.asList("Emotional disconnection", "Dramatic intensity or psychological focus", "Flat pacing", "Static visual rhythm"), 1));

            list.add(new QuizQuestion("Why are long takes with movement powerful?", 
                Arrays.asList("They weaken immersion", "They create realism and uninterrupted tension", "They replace cinematography", "They reduce emotional engagement"), 1));

            list.add(new QuizQuestion("Which movement mistake MOST weakens cinematic quality?", 
                Arrays.asList("Motivated camera motion", "Excessive or distracting movement without purpose", "Controlled tracking shots", "Emotional framing choices"), 1));

            list.add(new QuizQuestion("Dynamic camera movement often helps to:", 
                Arrays.asList("Increase audience immersion and emotional energy", "Reduce storytelling clarity", "Flatten visual atmosphere", "Remove emotional stakes"), 0));

            list.add(new QuizQuestion("Effective camera movement ultimately helps audiences:", 
                Arrays.asList("Feel emotionally connected to the cinematic experience", "Ignore visual storytelling", "Focus only on technical filmmaking", "Experience weaker immersion"), 0));

        } else if (title.contains("Lens & Depth of Field")) {
            list.add(new QuizQuestion("What is the PRIMARY function of a camera lens in cinematography?", 
                Arrays.asList("Recording audio", "Controlling focus, perspective, and image capture", "Managing lighting equipment", "Editing scenes automatically"), 1));

            list.add(new QuizQuestion("Depth of field refers to:", 
                Arrays.asList("Camera battery performance", "The area of an image that appears sharp and in focus", "Audio clarity range", "Editing timeline structure"), 1));

            list.add(new QuizQuestion("A shallow depth of field usually results in:", 
                Arrays.asList("Everything in focus", "Blurred background with focused subject", "Flat cinematic visuals", "Reduced emotional emphasis"), 1));

            list.add(new QuizQuestion("Which lens type is MOST commonly used for wide environmental shots?", 
                Arrays.asList("Telephoto lens", "Wide-angle lens", "Macro lens", "Zoom lens only"), 1));

            list.add(new QuizQuestion("Telephoto lenses generally create:", 
                Arrays.asList("Expanded visual space", "Compressed background perspective", "Extreme visual distortion only", "Flat composition"), 1));

            list.add(new QuizQuestion("A wide-angle lens often makes space appear:", 
                Arrays.asList("Smaller and compressed", "Larger and more expansive", "Emotionally flat", "Technically unrealistic"), 1));

            list.add(new QuizQuestion("Which aperture setting creates a shallow depth of field?", 
                Arrays.asList("High f-stop number", "Low f-stop number", "Neutral ISO setting", "Fast shutter speed only"), 1));

            list.add(new QuizQuestion("Why is shallow depth of field often used in emotional scenes?", 
                Arrays.asList("To distract audience attention", "To isolate subjects and emphasize emotion", "To flatten cinematic visuals", "To reduce visual storytelling"), 1));

            list.add(new QuizQuestion("Deep depth of field allows:", 
                Arrays.asList("Only the foreground to stay focused", "Multiple layers of the image to remain sharp", "Blurred environmental details", "Reduced visual immersion"), 1));

            list.add(new QuizQuestion("What is the PRIMARY cinematic effect of lens choice?", 
                Arrays.asList("Controlling internet buffering", "Influencing visual perception and emotional tone", "Replacing screenplay structure", "Reducing pacing"), 1));

            list.add(new QuizQuestion("A macro lens is primarily used for:", 
                Arrays.asList("Large landscape shots", "Extreme close-up detail shots", "Wide environmental framing", "Action tracking sequences"), 1));

            list.add(new QuizQuestion("Which lens distortion is common with wide-angle lenses?", 
                Arrays.asList("Background compression", "Exaggerated perspective and edge distortion", "Reduced cinematic depth", "Flat emotional tone"), 1));

            list.add(new QuizQuestion("Rack focus is a technique that:", 
                Arrays.asList("Change camera movement speed", "Shifts focus between subjects within a shot", "Replaces editing transitions", "Reduces visual storytelling"), 1));

            list.add(new QuizQuestion("Why do cinematographers carefully choose focal length?", 
                Arrays.asList("To control emotional perspective and visual composition", "To replace lighting design", "To improve audio quality", "To reduce narrative tension"), 0));

            list.add(new QuizQuestion("Long focal length lenses are MOST effective for:", 
                Arrays.asList("Expanding space dramatically", "Isolating distant subjects and compressing space", "Flat visual composition only", "Increasing environmental distortion"), 1));

            list.add(new QuizQuestion("Which cinematography element MOST affects depth perception?", 
                Arrays.asList("Lens selection and framing", "Ticket pricing", "Audio mixing", "Internet connection"), 0));

            list.add(new QuizQuestion("Why is background blur emotionally effective?", 
                Arrays.asList("It removes storytelling focus", "It directs audience attention toward the subject", "It weakens cinematic immersion", "It replaces camera movement"), 1));

            list.add(new QuizQuestion("Which lens choice MOST naturally mimics human vision?", 
                Arrays.asList("Ultra-wide lens", "Standard lens (around 50mm)", "Extreme telephoto lens", "Macro lens only"), 1));

            list.add(new QuizQuestion("Lens and depth of field choices should ALWAYS support:", 
                Arrays.asList("Storytelling and emotional intent", "Random experimentation only", "Technical complexity alone", "Editing workflow exclusively"), 0));

            list.add(new QuizQuestion("Effective lens usage ultimately helps audiences:", 
                Arrays.asList("Emotionally connect with visual storytelling", "Ignore cinematic immersion", "Focus only on technical filmmaking", "Experience weaker emotional depth"), 0));

        } else if (title.contains("Color Theory & Color Grading")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of color theory in cinematography?", 
                Arrays.asList("Increasing internet speed", "Using colors to create emotional and visual meaning", "Replacing dialogue", "Managing production schedules"), 1));

            list.add(new QuizQuestion("Color grading mainly helps to:", 
                Arrays.asList("Improve audio clarity", "Enhance mood, tone, and visual consistency", "Replace cinematography", "Control screenplay pacing"), 1));

            list.add(new QuizQuestion("Warm colors such as red and orange usually represent:", 
                Arrays.asList("Coldness and detachment", "Energy, passion, or warmth", "Emotional neutrality", "Technical realism only"), 1));

            list.add(new QuizQuestion("Cool colors like blue and green often create feelings of:", 
                Arrays.asList("Celebration and excitement only", "Calmness, isolation, or tension", "Random visual energy", "Emotional warmth"), 1));

            list.add(new QuizQuestion("Which color is MOST commonly associated with danger or intensity?", 
                Arrays.asList("Blue", "Red", "Green", "White"), 1));

            list.add(new QuizQuestion("Color palettes in films are primarily used to:", 
                Arrays.asList("Reduce storytelling quality", "Establish visual identity and emotional tone", "Replace character development", "Improve rendering speed"), 1));

            list.add(new QuizQuestion("Saturation refers to:", 
                Arrays.asList("Camera movement speed", "Intensity or purity of a color", "Audio balance", "Lens distortion"), 1));

            list.add(new QuizQuestion("Desaturated colors often create:", 
                Arrays.asList("Bright cheerful energy", "Gritty, realistic, or emotionally muted atmosphere", "Hyperactive pacing", "Random visual excitement"), 1));

            list.add(new QuizQuestion("Why is color contrast important in cinematography?", 
                Arrays.asList("It weakens audience focus", "It creates visual separation and emotional emphasis", "It replaces lighting design", "It reduces cinematic depth"), 1));

            list.add(new QuizQuestion("Complementary colors are:", 
                Arrays.asList("Colors next to each other on the wheel", "Opposite colors on the color wheel", "Neutral grayscale tones", "Random cinematic shades"), 1));

            list.add(new QuizQuestion("Which color is MOST commonly associated with sadness or loneliness?", 
                Arrays.asList("Yellow", "Blue", "Orange", "Pink"), 1));

            list.add(new QuizQuestion("Color grading is usually performed during:", 
                Arrays.asList("Pre-production", "Post-production", "Scriptwriting", "Casting sessions"), 1));

            list.add(new QuizQuestion("Why do filmmakers use consistent color themes?", 
                Arrays.asList("To confuse audiences intentionally", "To maintain emotional and visual cohesion", "To replace cinematography", "To weaken narrative identity"), 1));

            list.add(new QuizQuestion("High saturation generally creates visuals that feel:", 
                Arrays.asList("Dull and lifeless", "Vibrant and energetic", "Emotionally flat", "Technically distorted"), 1));

            list.add(new QuizQuestion("Which cinematic element MOST strongly interacts with color grading?", 
                Arrays.asList("Lighting", "Ticket sales", "Audio compression", "Internet buffering"), 0));

            list.add(new QuizQuestion("Why are shadows important in color grading?", 
                Arrays.asList("They reduce emotional storytelling", "They shape mood, contrast, and depth", "They replace visual composition", "They improve render speed only"), 1));

            list.add(new QuizQuestion("Monochromatic color schemes mainly use:", 
                Arrays.asList("Completely unrelated colors", "Variations of a single color family", "Random cinematic tones", "Only black and white visuals"), 1));

            list.add(new QuizQuestion("Which grading style is MOST effective for thriller films?", 
                Arrays.asList("Bright warm saturation only", "Dark cool tones with strong contrast", "Flat neutral colors", "Pastel romantic tones"), 1));

            list.add(new QuizQuestion("Color choices should ALWAYS support:", 
                Arrays.asList("Storytelling and emotional atmosphere", "Random experimentation only", "Technical complexity alone", "Editing workflow exclusively"), 0));

            list.add(new QuizQuestion("Effective color grading ultimately helps audiences:", 
                Arrays.asList("Emotionally connect with the cinematic world", "Ignore visual storytelling", "Focus only on technical filmmaking", "Experience weaker immersion"), 0));

        } else if (title.contains("Visual Storytelling Through Cinematography")) {
            list.add(new QuizQuestion("What is the PRIMARY goal of visual storytelling in cinematography?", 
                Arrays.asList("Improving internet speed", "Communicating story and emotion through visuals", "Replacing screenplay structure", "Managing production schedules"), 1));

            list.add(new QuizQuestion("Visual storytelling is MOST effective when it:", 
                Arrays.asList("Explains everything through dialogue only", "Shows emotion and meaning through imagery", "Avoids symbolism completely", "Uses random camera movement"), 1));

            list.add(new QuizQuestion("Which cinematography element MOST strongly affects emotional tone?", 
                Arrays.asList("Internet buffering", "Lighting", "Ticket pricing", "Audio compression"), 1));

            list.add(new QuizQuestion("Why is framing important in visual storytelling?", 
                Arrays.asList("It controls audio levels", "It guides audience attention and emotional focus", "It replaces character development", "It reduces pacing"), 1));

            list.add(new QuizQuestion("A close-up shot is MOST commonly used to:", 
                Arrays.asList("Reveal landscapes only", "Emphasize emotion and psychological detail", "Replace dialogue scenes", "Flatten visual composition"), 1));

            list.add(new QuizQuestion("Color symbolism in cinematography helps to:", 
                Arrays.asList("Reduce emotional engagement", "Reinforce mood, theme, and character emotion", "Replace narrative structure", "Improve render speed"), 1));

            list.add(new QuizQuestion("What is the PRIMARY purpose of camera movement in visual storytelling?", 
                Arrays.asList("Random visual experimentation", "Enhancing emotional immersion and narrative flow", "Controlling screenplay pacing only", "Reducing cinematic depth"), 1));

            list.add(new QuizQuestion("Negative space in composition often symbolizes:", 
                Arrays.asList("Celebration and excitement", "Isolation or emotional emptiness", "Technical realism only", "Visual confusion"), 1));

            list.add(new QuizQuestion("Which lighting style is MOST effective for suspenseful storytelling?", 
                Arrays.asList("High-key lighting", "Low-key lighting", "Flat lighting", "Bright daylight only"), 1));

            list.add(new QuizQuestion("Why are visual metaphors powerful in filmmaking?", 
                Arrays.asList("They weaken emotional storytelling", "They communicate deeper meaning symbolically", "They replace cinematography", "They reduce audience interpretation"), 1));

            list.add(new QuizQuestion("A Dutch angle is MOST commonly used to create:", 
                Arrays.asList("Emotional stability", "Psychological tension or imbalance", "Flat cinematic tone", "Technical neutrality"), 1));

            list.add(new QuizQuestion("Why do filmmakers use depth of field creatively?", 
                Arrays.asList("To weaken audience focus", "To direct attention and emotional emphasis", "To replace framing", "To remove cinematic realism"), 1));

            list.add(new QuizQuestion("Which visual storytelling technique BEST creates immersion?", 
                Arrays.asList("Flat composition only", "Consistent cinematic atmosphere and perspective", "Random visual changes", "Technical exposition"), 1));

            list.add(new QuizQuestion("What role does shadow play in visual storytelling?", 
                Arrays.asList("No significant role", "Adding mystery, symbolism, and emotional depth", "Replacing dialogue completely", "Reducing cinematic realism"), 1));

            list.add(new QuizQuestion("Why is visual continuity important?", 
                Arrays.asList("It confuses viewers intentionally", "It maintains narrative flow and audience immersion", "It weakens pacing", "It replaces emotional storytelling"), 1));

            list.add(new QuizQuestion("Which cinematic principle BEST defines “show, don’t tell”?", 
                Arrays.asList("Explaining emotions directly through dialogue", "Conveying meaning through visuals and actions", "Avoiding symbolism", "Using exposition constantly"), 1));

            list.add(new QuizQuestion("Visual contrast in cinematography is mainly used to:", 
                Arrays.asList("Reduce visual interest", "Highlight emotional or thematic differences", "Replace character development", "Flatten cinematic imagery"), 1));

            list.add(new QuizQuestion("Why are reaction shots emotionally important?", 
                Arrays.asList("They weaken pacing", "They reveal emotional impact and audience perspective", "They replace cinematography", "They reduce visual storytelling"), 1));

            list.add(new QuizQuestion("Cinematography should ALWAYS support:", 
                Arrays.asList("Storytelling and emotional engagement", "Random technical experimentation only", "Flat cinematic visuals", "Editing workflow exclusively"), 0));

            list.add(new QuizQuestion("Effective visual storytelling ultimately helps audiences:", 
                Arrays.asList("Emotionally connect with the film world", "Ignore cinematic immersion", "Focus only on technical filmmaking", "Experience weaker narrative engagement"), 0));

        } else if (title.contains("Cinematic Lighting & Mood")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of cinematic lighting?", 
                Arrays.asList("Increasing render speed", "Creating emotional atmosphere and visual depth", "Replacing dialogue", "Managing production schedules"), 1));

            list.add(new QuizQuestion("Mood lighting in films mainly helps audiences to:", 
                Arrays.asList("Focus only on technical visuals", "Emotionally experience the scene", "Ignore storytelling", "Reduce immersion"), 1));

            list.add(new QuizQuestion("Low-key lighting is MOST commonly used to create:", 
                Arrays.asList("Bright cheerful tone", "Mystery, tension, and suspense", "Emotional neutrality", "Flat cinematic visuals"), 1));

            list.add(new QuizQuestion("High-key lighting usually creates:", 
                Arrays.asList("Psychological fear only", "Bright, soft, and uplifting atmosphere", "Extreme emotional darkness", "Random visual contrast"), 1));

            list.add(new QuizQuestion("Which lighting element MOST strongly affects emotional tone?", 
                Arrays.asList("Audio levels", "Shadow and contrast", "Internet speed", "Subtitle formatting"), 1));

            list.add(new QuizQuestion("Warm lighting tones often create feelings of:", 
                Arrays.asList("Isolation and coldness", "Comfort, intimacy, or nostalgia", "Emotional emptiness", "Technical realism only"), 1));

            list.add(new QuizQuestion("Cool lighting tones are commonly used to suggest:", 
                Arrays.asList("Warm happiness only", "Tension, sadness, or emotional distance", "Celebration and joy", "Flat storytelling"), 1));

            list.add(new QuizQuestion("Why are shadows important in cinematic mood creation?", 
                Arrays.asList("They reduce visual depth", "They add mystery, tension, and symbolism", "They replace framing", "They improve audio quality"), 1));

            list.add(new QuizQuestion("Soft lighting is MOST effective for:", 
                Arrays.asList("Harsh dramatic contrast", "Romantic or emotionally gentle scenes", "Intense horror visuals", "Random cinematic energy"), 1));

            list.add(new QuizQuestion("Hard lighting typically creates:", 
                Arrays.asList("Smooth emotional warmth", "Sharp shadows and dramatic intensity", "Flat visual composition", "Emotional neutrality"), 1));

            list.add(new QuizQuestion("Why is motivated lighting important?", 
                Arrays.asList("It weakens realism", "It makes lighting feel natural within the scene world", "It replaces cinematography", "It reduces audience immersion"), 1));

            list.add(new QuizQuestion("Which cinematic genre MOST commonly uses strong low-key lighting?", 
                Arrays.asList("Romantic comedy", "Thriller and noir", "Family drama only", "Documentary realism"), 1));

            list.add(new QuizQuestion("Color temperature in lighting mainly affects:", 
                Arrays.asList("Emotional atmosphere and realism", "Camera movement", "Audio clarity", "Screenplay formatting"), 0));

            list.add(new QuizQuestion("Why do cinematographers use practical lights within scenes?", 
                Arrays.asList("To weaken immersion", "To create believable and atmospheric lighting sources", "To replace key lighting", "To flatten visual contrast"), 1));

            list.add(new QuizQuestion("Cinematic lighting should ALWAYS support:", 
                Arrays.asList("Storytelling and emotional tone", "Random experimentation only", "Technical complexity alone", "Editing workflow exclusively"), 0));

            list.add(new QuizQuestion("Which lighting technique MOST effectively isolates a character emotionally?", 
                Arrays.asList("Even flat lighting", "Spotlight or focused directional lighting", "Bright environmental fill", "Neutral daylight exposure"), 1));

            list.add(new QuizQuestion("Why is contrast important in mood lighting?", 
                Arrays.asList("It reduces visual interest", "It shapes emotional intensity and visual focus", "It replaces composition", "It weakens cinematic realism"), 1));

            list.add(new QuizQuestion("Flickering or unstable lighting often creates feelings of:", 
                Arrays.asList("Emotional comfort", "Unease and tension", "Romantic warmth", "Flat cinematic rhythm"), 1));

            list.add(new QuizQuestion("Effective lighting transitions throughout a film help to:", 
                Arrays.asList("Reflect emotional and narrative progression", "Remove cinematic atmosphere", "Reduce visual storytelling", "Replace character development"), 0));

            list.add(new QuizQuestion("Successful cinematic lighting ultimately helps audiences:", 
                Arrays.asList("Emotionally immerse themselves in the story world", "Ignore emotional storytelling", "Focus only on technical filmmaking", "Experience weaker atmosphere"), 0));

        } else if (title.contains("Advanced Cinematography Techniques")) {
            list.add(new QuizQuestion("What is the PRIMARY goal of advanced cinematography techniques?", 
                Arrays.asList("Increasing internet speed", "Enhancing cinematic storytelling and emotional immersion", "Replacing screenplay structure", "Managing production budgets only"), 1));

            list.add(new QuizQuestion("Advanced cinematography mainly focuses on:", 
                Arrays.asList("Technical visuals without emotion", "Combining artistic and technical mastery", "Random camera experimentation", "Replacing editing completely"), 1));

            list.add(new QuizQuestion("What is the PRIMARY purpose of dynamic camera movement?", 
                Arrays.asList("Creating visual distraction", "Enhancing emotion, tension, and immersion", "Reducing storytelling clarity", "Replacing dialogue"), 1));

            list.add(new QuizQuestion("Long takes are MOST effective for:", 
                Arrays.asList("Weakening audience engagement", "Building realism, tension, and immersion", "Flattening cinematic rhythm", "Removing emotional focus"), 1));

            list.add(new QuizQuestion("Which advanced technique creates smooth floating camera movement?", 
                Arrays.asList("Handheld shake", "Steadicam operation", "Static framing", "Random zooming"), 1));

            list.add(new QuizQuestion("Why is visual continuity important in advanced cinematography?", 
                Arrays.asList("It weakens immersion", "It maintains consistent emotional and narrative flow", "It replaces editing rhythm", "It reduces cinematic atmosphere"), 1));

            list.add(new QuizQuestion("A rack focus technique is mainly used to:", 
                Arrays.asList("Shift audience attention between subjects", "Replace camera movement", "Flatten visual depth", "Reduce emotional storytelling"), 0));

            list.add(new QuizQuestion("Which cinematography element MOST strongly affects audience psychology?", 
                Arrays.asList("Lighting and composition", "Ticket pricing", "Audio compression", "Rendering software"), 0));

            list.add(new QuizQuestion("Why are silhouette shots powerful in advanced cinematography?", 
                Arrays.asList("They remove emotional meaning", "They create mystery and visual symbolism", "They reduce cinematic depth", "They replace character development"), 1));

            list.add(new QuizQuestion("Aerial or drone shots are MOST commonly used to:", 
                Arrays.asList("Show intimate emotional close-ups only", "Create scale and cinematic perspective", "Replace narrative structure", "Flatten visual storytelling"), 1));

            list.add(new QuizQuestion("What is the emotional effect of slow-motion cinematography?", 
                Arrays.asList("Reduced emotional focus", "Heightened dramatic emphasis and emotional intensity", "Flat pacing only", "Technical realism exclusively"), 1));

            list.add(new QuizQuestion("Which advanced lighting technique MOST enhances realism?", 
                Arrays.asList("Random lighting placement", "Motivated lighting sources within the scene", "Overexposed lighting only", "Flat illumination"), 1));

            list.add(new QuizQuestion("Why is camera blocking important in advanced cinematography?", 
                Arrays.asList("It controls internet speed", "It synchronizes actor movement with camera choreography", "It replaces editing", "It reduces emotional engagement"), 1));

            list.add(new QuizQuestion("Visual symbolism in cinematography helps to:", 
                Arrays.asList("Reduce thematic depth", "Communicate meaning beyond dialogue", "Replace screenplay structure entirely", "Weaken audience interpretation"), 1));

            list.add(new QuizQuestion("Which cinematography style MOST effectively creates realism and immediacy?", 
                Arrays.asList("Static studio framing", "Handheld cinematography", "Flat visual composition", "Neutral lighting only"), 1));

            list.add(new QuizQuestion("Why do advanced cinematographers carefully control color palettes?", 
                Arrays.asList("To confuse audiences intentionally", "To reinforce emotional tone and thematic meaning", "To reduce cinematic identity", "To replace visual storytelling"), 1));

            list.add(new QuizQuestion("Which advanced composition technique creates strong visual depth?", 
                Arrays.asList("Flat centered framing only", "Layered foreground, middle ground, and background", "Random visual clutter", "Overexposed symmetry"), 1));

            list.add(new QuizQuestion("Why is pacing important in cinematography?", 
                Arrays.asList("It shapes emotional rhythm and audience engagement", "It replaces editing completely", "It controls audio clarity", "It weakens narrative progression"), 0));

            list.add(new QuizQuestion("Advanced cinematography techniques should ALWAYS support:", 
                Arrays.asList("Storytelling and emotional immersion", "Random experimentation only", "Technical complexity alone", "Editing workflow exclusively"), 0));

            list.add(new QuizQuestion("Successful advanced cinematography ultimately helps audiences:", 
                Arrays.asList("Emotionally connect with the cinematic experience", "Ignore visual storytelling", "Focus only on technical filmmaking", "Experience weaker immersion"), 0));

        } else if (title.contains("The Role of a Film Director")) {
            list.add(new QuizQuestion("What is the PRIMARY responsibility of a film director?", 
                Arrays.asList("Managing ticket sales", "Translating the screenplay into visual storytelling", "Editing sound effects only", "Designing costumes"), 1));

            list.add(new QuizQuestion("A director’s vision mainly refers to:", 
                Arrays.asList("Camera brand preference", "Unique interpretation and presentation of the story", "Theatre management", "Audio mixing style"), 1));

            list.add(new QuizQuestion("Which department works MOST closely with the director for visual execution?", 
                Arrays.asList("Catering", "Cinematography", "Ticketing", "Security"), 1));

            list.add(new QuizQuestion("Why are rehearsals important for directors?", 
                Arrays.asList("To delay production", "To refine performance and scene flow", "To replace editing", "To reduce cinematography planning"), 1));

            list.add(new QuizQuestion("A director primarily guides actors to:", 
                Arrays.asList("Operate cameras", "Deliver emotionally authentic performances", "Edit scenes", "Handle production finance"), 1));

            list.add(new QuizQuestion("What is blocking in directing?", 
                Arrays.asList("Audio editing technique", "Planning actor movement and positioning", "Lighting setup", "Screenplay formatting"), 1));

            list.add(new QuizQuestion("Which quality is MOST important for a successful director?", 
                Arrays.asList("Silence", "Leadership and communication", "Random creativity", "Technical isolation"), 1));

            list.add(new QuizQuestion("Why is visual storytelling important for directors?", 
                Arrays.asList("It replaces cinematography", "It communicates emotion and meaning through visuals", "It reduces audience immersion", "It controls internet speed"), 1));

            list.add(new QuizQuestion("A director collaborates with editors mainly to:", 
                Arrays.asList("Manage theatre schedules", "Shape pacing and emotional flow", "Replace screenplay structure", "Control camera movement"), 1));

            list.add(new QuizQuestion("What is the PRIMARY purpose of storyboards?", 
                Arrays.asList("Sound mixing guidance", "Visual planning of scenes and shots", "Marketing promotion", "Editing transitions only"), 1));

            list.add(new QuizQuestion("Which directing style encourages actor improvisation and collaboration?", 
                Arrays.asList("Mechanical direction", "Collaborative directing", "Silent supervision", "Flat performance control"), 1));

            list.add(new QuizQuestion("Why is pacing important in directing?", 
                Arrays.asList("It controls internet buffering", "It shapes emotional engagement and story flow", "It replaces visual composition", "It reduces narrative tension"), 1));

            list.add(new QuizQuestion("A low-angle shot often makes a character appear:", 
                Arrays.asList("Weak and isolated", "Powerful and dominant", "Emotionally neutral", "Technically unrealistic"), 1));

            list.add(new QuizQuestion("What role does communication play in directing?", 
                Arrays.asList("Weakening teamwork", "Coordinating creative and technical departments", "Replacing cinematography", "Reducing emotional storytelling"), 1));

            list.add(new QuizQuestion("Why is emotional consistency important in directing performances?", 
                Arrays.asList("To create random reactions", "To maintain believable character arcs", "To reduce audience connection", "To replace scene tension"), 1));

            list.add(new QuizQuestion("Which filmmaking principle helps maintain screen direction consistency?", 
                Arrays.asList("Rule of Thirds", "180-Degree Rule", "Flat composition", "Random sequencing"), 1));

            list.add(new QuizQuestion("Why do directors collaborate closely with cinematographers?", 
                Arrays.asList("To improve internet speed", "To translate emotional vision into visual language", "To replace editing entirely", "To reduce production planning"), 1));

            list.add(new QuizQuestion("A strong director ensures that:", 
                Arrays.asList("Departments work independently without coordination", "All creative elements support one unified vision", "Emotional storytelling is minimized", "Technical visuals dominate the story"), 1));

            list.add(new QuizQuestion("Which directing mistake MOST weakens storytelling?", 
                Arrays.asList("Clear emotional vision", "Inconsistent tone and unclear direction", "Effective collaboration", "Strong pacing control"), 1));

            list.add(new QuizQuestion("Successful directing ultimately helps audiences:", 
                Arrays.asList("Emotionally immerse themselves in the story", "Focus only on technical filmmaking", "Ignore cinematic emotion", "Experience weaker engagement"), 0));

        } else if (title.contains("Pacing & Rhythm")) {
            list.add(new QuizQuestion("What does pacing in filmmaking primarily refer to?", 
                Arrays.asList("Camera battery speed", "Speed and flow of storytelling", "Internet buffering", "Subtitle timing only"), 1));

            list.add(new QuizQuestion("Rhythm in filmmaking is mainly created through:", 
                Arrays.asList("Editing and scene timing", "Costume color", "Audio cables", "Ticket pricing"), 0));

            list.add(new QuizQuestion("Fast pacing usually creates feelings of:", 
                Arrays.asList("Calmness and reflection", "Energy, urgency, and excitement", "Emotional detachment", "Technical realism only"), 1));

            list.add(new QuizQuestion("Slow pacing is MOST effective for:", 
                Arrays.asList("Building emotion and suspense", "Action montages only", "Flat storytelling", "Random transitions"), 0));

            list.add(new QuizQuestion("Which editing factor MOST affects pacing?", 
                Arrays.asList("Shot duration and cut frequency", "Lighting setup", "Costume design", "Camera battery"), 0));

            list.add(new QuizQuestion("Why is rhythm important in storytelling?", 
                Arrays.asList("It replaces cinematography", "It controls emotional engagement and flow", "It reduces audience immersion", "It weakens dramatic tension"), 1));

            list.add(new QuizQuestion("What happens when pacing feels inconsistent without purpose?", 
                Arrays.asList("Stronger audience immersion", "Audience confusion or disconnection", "Better emotional payoff", "Improved cinematic rhythm"), 1));

            list.add(new QuizQuestion("Which genre MOST commonly uses rapid pacing?", 
                Arrays.asList("Meditation films", "Action and thriller films", "Slow documentaries only", "Experimental art films only"), 1));

            list.add(new QuizQuestion("Long takes often help to:", 
                Arrays.asList("Increase narrative confusion", "Create realism and immersion", "Flatten emotional rhythm", "Replace visual storytelling"), 1));

            list.add(new QuizQuestion("What role does music play in pacing?", 
                Arrays.asList("No role at all", "Enhancing emotional timing and energy", "Replacing dialogue entirely", "Controlling cinematography"), 1));

            list.add(new QuizQuestion("A montage sequence is mainly used to:", 
                Arrays.asList("Slow narrative progression", "Compress time and accelerate storytelling", "Replace character development", "Remove emotional tension"), 1));

            list.add(new QuizQuestion("Which pacing technique BEST builds suspense?", 
                Arrays.asList("Constant fast cutting only", "Gradual escalation with controlled timing", "Random scene order", "Flat editing rhythm"), 1));

            list.add(new QuizQuestion("A “beat” in scene rhythm refers to:", 
                Arrays.asList("Camera malfunction", "Emotional or narrative emphasis moment", "Audio distortion", "Lighting transition only"), 1));

            list.add(new QuizQuestion("Why do filmmakers vary pacing throughout a film?", 
                Arrays.asList("To confuse audiences", "To maintain emotional dynamics and engagement", "To replace screenplay structure", "To reduce immersion"), 1));

            list.add(new QuizQuestion("Which filmmaking element MOST directly shapes rhythm?", 
                Arrays.asList("Editing timing", "Internet speed", "Ticket management", "Audio cables"), 0));

            list.add(new QuizQuestion("Fast cutting in action scenes mainly creates:", 
                Arrays.asList("Emotional stillness", "Urgency and adrenaline", "Flat cinematic atmosphere", "Reduced immersion"), 1));

            list.add(new QuizQuestion("What is the danger of pacing that is TOO slow?", 
                Arrays.asList("Increased action intensity", "Audience boredom or disengagement", "Better emotional payoff automatically", "Stronger narrative tension"), 1));

            list.add(new QuizQuestion("Rhythm in dialogue scenes heavily depends on:", 
                Arrays.asList("Lighting setup", "Timing, pauses, and delivery", "Camera battery life", "Editing software only"), 1));

            list.add(new QuizQuestion("Visual rhythm can be created through:", 
                Arrays.asList("Repeated movement and compositional patterns", "Ticket pricing changes", "Internet buffering", "Flat framing only"), 0));

            list.add(new QuizQuestion("Effective pacing and rhythm ultimately help audiences:", 
                Arrays.asList("Emotionally engage with the story flow", "Ignore cinematic immersion", "Focus only on technical filmmaking", "Experience weaker storytelling impact"), 0));

        } else if (title.contains("Introduction to Video Editing")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of video editing?", 
                Arrays.asList("Designing movie posters", "Arranging footage into a meaningful visual story", "Managing theatre tickets", "Recording audio only"), 1));

            list.add(new QuizQuestion("Video editing mainly helps filmmakers to:", 
                Arrays.asList("Replace cinematography completely", "Control pacing, emotion, and narrative flow", "Improve internet speed", "Avoid storytelling structure"), 1));

            list.add(new QuizQuestion("What is raw footage?", 
                Arrays.asList("Final rendered movie", "Unedited video captured by the camera", "Color-graded footage only", "Audio export file"), 1));

            list.add(new QuizQuestion("Which process involves removing unwanted parts of footage?", 
                Arrays.asList("Rendering", "Trimming", "Color grading", "Motion tracking"), 1));

            list.add(new QuizQuestion("What is a timeline in editing software?", 
                Arrays.asList("Camera movement plan", "Workspace where clips are arranged sequentially", "Lighting setup guide", "Storyboard sheet"), 1));

            list.add(new QuizQuestion("Why is pacing important in editing?", 
                Arrays.asList("It controls internet buffering", "It affects emotional rhythm and audience engagement", "It replaces screenplay structure", "It weakens cinematic immersion"), 1));

            list.add(new QuizQuestion("Which editing element MOST strongly shapes emotional impact?", 
                Arrays.asList("Shot order and timing", "Ticket pricing", "Audio cables", "Camera battery"), 0));

            list.add(new QuizQuestion("What is continuity editing?", 
                Arrays.asList("Random scene arrangement", "Smooth visual and narrative flow between shots", "Flat cinematic rhythm", "Replacing dialogue scenes"), 1));

            list.add(new QuizQuestion("Jump cuts are MOST commonly used to:", 
                Arrays.asList("Maintain seamless continuity only", "Create fast-paced or stylistic editing", "Replace cinematography", "Remove emotional tension"), 1));

            list.add(new QuizQuestion("Why do editors use transitions between scenes?", 
                Arrays.asList("To confuse audiences intentionally", "To smoothly connect story moments", "To reduce pacing", "To replace narrative structure"), 1));

            list.add(new QuizQuestion("Which editing technique is MOST effective for compressing time?", 
                Arrays.asList("Static long take", "Montage sequence", "Flat composition", "Continuous dialogue shot"), 1));

            list.add(new QuizQuestion("What is rendering in video editing?", 
                Arrays.asList("Recording new footage", "Processing edited content into final output", "Adjusting actor performance", "Creating lighting setups"), 1));

            list.add(new QuizQuestion("Why is organization important in editing projects?", 
                Arrays.asList("It weakens workflow", "It improves efficiency and editing clarity", "It replaces creativity", "It reduces cinematic quality"), 1));

            list.add(new QuizQuestion("Which editing principle BEST maintains audience immersion?", 
                Arrays.asList("Random shot sequencing", "Smooth continuity and emotional rhythm", "Flat pacing only", "Technical complexity alone"), 1));

            list.add(new QuizQuestion("Audio synchronization in editing ensures:", 
                Arrays.asList("Lighting consistency", "Dialogue matches visual action accurately", "Camera movement precision", "Color grading balance"), 1));

            list.add(new QuizQuestion("Why do editors remove unnecessary shots?", 
                Arrays.asList("To weaken narrative focus", "To improve pacing and storytelling clarity", "To reduce emotional engagement", "To replace cinematography"), 1));

            list.add(new QuizQuestion("Which editing mistake MOST weakens storytelling?", 
                Arrays.asList("Strong pacing control", "Confusing or inconsistent shot order", "Clear emotional progression", "Motivated scene transitions"), 1));

            list.add(new QuizQuestion("What is the PRIMARY role of an editor in filmmaking?", 
                Arrays.asList("Operating lighting equipment", "Shaping the final cinematic experience", "Designing costumes only", "Managing production finance"), 1));

            list.add(new QuizQuestion("Editing should ALWAYS support:", 
                Arrays.asList("Storytelling and emotional engagement", "Random experimentation only", "Technical complexity alone", "Flat cinematic rhythm"), 0));

            list.add(new QuizQuestion("Effective editing ultimately helps audiences:", 
                Arrays.asList("Emotionally connect with the film’s narrative flow", "Ignore cinematic immersion", "Focus only on technical filmmaking", "Experience weaker storytelling impact"), 0));

        } else if (title.contains("Editing Software Basics")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of video editing software?", 
                Arrays.asList("Recording live video only", "Organizing, editing, and exporting video projects", "Managing theatre tickets", "Replacing cinematography"), 1));

            list.add(new QuizQuestion("Which software is MOST commonly used for professional video editing?", 
                Arrays.asList("Microsoft Paint", "Adobe Premiere Pro", "Calculator App", "Chrome Browser"), 1));

            list.add(new QuizQuestion("A project file in editing software mainly stores:", 
                Arrays.asList("Final exported video only", "Editing information and timeline structure", "Camera battery data", "Audio cables"), 1));

            list.add(new QuizQuestion("What is the PRIMARY function of the timeline?", 
                Arrays.asList("Managing internet connection", "Arranging clips sequentially for editing", "Replacing screenplay structure", "Controlling camera movement"), 1));

            list.add(new QuizQuestion("Importing media in editing software means:", 
                Arrays.asList("Exporting the final movie", "Bringing video, audio, or images into the project", "Deleting footage permanently", "Rendering clips automatically"), 1));

            list.add(new QuizQuestion("The preview monitor is mainly used to:", 
                Arrays.asList("Record new footage", "Watch and review edited content", "Control lighting setup", "Replace sound design"), 1));

            list.add(new QuizQuestion("What is the purpose of trimming tools?", 
                Arrays.asList("Increasing file size", "Cutting unwanted portions of clips", "Improving internet speed", "Replacing transitions"), 1));

            list.add(new QuizQuestion("Why are keyboard shortcuts important in editing?", 
                Arrays.asList("They weaken workflow efficiency", "They speed up editing operations", "They replace storytelling", "They reduce cinematic quality"), 1));

            list.add(new QuizQuestion("What does “rendering” mean in editing software?", 
                Arrays.asList("Recording live audio", "Processing edited sequences into playable output", "Adjusting actor performance", "Replacing visual effects"), 1));

            list.add(new QuizQuestion("Audio tracks in editing software are mainly used for:", 
                Arrays.asList("Lighting control", "Managing dialogue, music, and sound effects", "Camera stabilization", "Color correction only"), 1));

            list.add(new QuizQuestion("Video tracks in editing software contain:", 
                Arrays.asList("Audio waveforms only", "Visual clips and footage layers", "Rendering data only", "Subtitle files exclusively"), 1));

            list.add(new QuizQuestion("Why is project organization important?", 
                Arrays.asList("It weakens editing speed", "It improves workflow and project management", "It replaces creativity", "It reduces pacing quality"), 1));

            list.add(new QuizQuestion("A sequence in editing software refers to:", 
                Arrays.asList("Lighting arrangement", "Editable timeline composition of clips", "Camera lens selection", "Storyboard sketches"), 1));

            list.add(new QuizQuestion("Which editing feature allows smooth switching between scenes?", 
                Arrays.asList("Transition effects", "Camera tracking", "Lens distortion", "Lighting masks"), 0));

            list.add(new QuizQuestion("Why do editors use bins or folders?", 
                Arrays.asList("To reduce cinematic quality", "To organize media assets efficiently", "To replace editing transitions", "To control camera exposure"), 1));

            list.add(new QuizQuestion("What is the PRIMARY role of playback controls?", 
                Arrays.asList("Adjusting color grading only", "Navigating and reviewing footage", "Replacing trimming tools", "Improving export quality automatically"), 1));

            list.add(new QuizQuestion("Which editing mistake MOST weakens workflow efficiency?", 
                Arrays.asList("Organized media management", "Poor file naming and clip organization", "Using keyboard shortcuts", "Structured timelines"), 1));

            list.add(new QuizQuestion("Why are autosave features important in editing software?", 
                Arrays.asList("They weaken creativity", "They protect projects from accidental data loss", "They replace rendering", "They reduce export quality"), 1));

            list.add(new QuizQuestion("Editing software should ALWAYS support:", 
                Arrays.asList("Storytelling efficiency and creative workflow", "Random experimentation only", "Technical complexity alone", "Flat editing structure"), 0));

            list.add(new QuizQuestion("Mastering editing software ultimately helps creators:", 
                Arrays.asList("Edit films more efficiently and creatively", "Ignore cinematic storytelling", "Focus only on technical complexity", "Reduce emotional impact"), 0));

        } else if (title.contains("Cutting & Trimming Techniques")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of cutting in video editing?", 
                Arrays.asList("Increasing file size", "Removing unnecessary footage and shaping storytelling", "Replacing cinematography", "Managing production schedules"), 1));

            list.add(new QuizQuestion("Trimming mainly involves:", 
                Arrays.asList("Adding visual effects only", "Adjusting the start or end points of clips", "Replacing audio tracks", "Changing camera movement"), 1));

            list.add(new QuizQuestion("Why is precise cutting important in editing?", 
                Arrays.asList("It weakens pacing", "It improves narrative flow and emotional timing", "It replaces screenplay structure", "It reduces cinematic immersion"), 1));

            list.add(new QuizQuestion("A jump cut is MOST commonly used to:", 
                Arrays.asList("Maintain seamless continuity only", "Create fast-paced or stylistic transitions", "Flatten emotional rhythm", "Remove audience immersion"), 1));

            list.add(new QuizQuestion("What is the PRIMARY role of pacing in cutting?", 
                Arrays.asList("Controlling internet buffering", "Shaping emotional rhythm and engagement", "Replacing cinematography", "Managing camera settings"), 1));

            list.add(new QuizQuestion("Why do editors remove pauses or dead space?", 
                Arrays.asList("To weaken realism", "To maintain viewer attention and flow", "To reduce emotional tension", "To replace dialogue scenes"), 1));

            list.add(new QuizQuestion("Match cuts are used to:", 
                Arrays.asList("Randomly change scenes", "Create visual or thematic connection between shots", "Replace continuity editing", "Flatten cinematic rhythm"), 1));

            list.add(new QuizQuestion("What is continuity cutting?", 
                Arrays.asList("Random clip arrangement", "Editing that maintains smooth visual storytelling", "Removing all transitions", "Technical rendering only"), 1));

            list.add(new QuizQuestion("Which cutting style MOST increases tension in action scenes?", 
                Arrays.asList("Slow static cuts only", "Rapid cutting and shorter shot duration", "Flat pacing", "Long dialogue pauses"), 1));

            list.add(new QuizQuestion("L-cuts and J-cuts mainly improve:", 
                Arrays.asList("Audio-visual transition flow", "Camera stabilization", "Lighting continuity", "Export quality"), 0));

            list.add(new QuizQuestion("Why is reaction cutting important?", 
                Arrays.asList("It weakens emotional immersion", "It emphasizes emotional impact and audience connection", "It replaces dialogue completely", "It reduces pacing quality"), 1));

            list.add(new QuizQuestion("What is the danger of excessive cutting?", 
                Arrays.asList("Better emotional pacing automatically", "Audience confusion and visual fatigue", "Stronger narrative immersion", "Improved continuity naturally"), 1));

            list.add(new QuizQuestion("Why are long takes sometimes preferred over frequent cuts?", 
                Arrays.asList("They weaken realism", "They create immersion and uninterrupted tension", "They replace storytelling structure", "They reduce emotional depth"), 1));

            list.add(new QuizQuestion("Which editing principle BEST supports smooth storytelling?", 
                Arrays.asList("Random sequencing", "Motivated and purposeful cuts", "Flat pacing only", "Technical complexity alone"), 1));

            list.add(new QuizQuestion("Cutting on action helps to:", 
                Arrays.asList("Disrupt visual continuity", "Make scene transitions feel smoother and more natural", "Replace camera movement", "Reduce audience immersion"), 1));

            list.add(new QuizQuestion("Why is rhythm important in trimming?", 
                Arrays.asList("It controls audio quality only", "It shapes emotional timing and cinematic flow", "It weakens visual storytelling", "It replaces transitions"), 1));

            list.add(new QuizQuestion("Which trimming mistake MOST weakens pacing?", 
                Arrays.asList("Removing unnecessary shots", "Keeping scenes too long without purpose", "Tight emotional editing", "Motivated transitions"), 1));

            list.add(new QuizQuestion("Editors should cut scenes based primarily on:", 
                Arrays.asList("Emotional and narrative impact", "Random timing choices", "Technical complexity alone", "Internet speed"), 0));

            list.add(new QuizQuestion("Effective trimming ultimately improves:", 
                Arrays.asList("Story clarity and audience engagement", "Visual confusion", "Flat cinematic rhythm", "Emotional disconnection"), 0));

            list.add(new QuizQuestion("Strong cutting and trimming techniques help audiences:", 
                Arrays.asList("Feel emotionally immersed in the narrative flow", "Ignore cinematic pacing", "Focus only on technical editing", "Experience weaker storytelling impact"), 0));

        } else if (title.contains("Transitions & Scene Flow")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of transitions in video editing?", 
                Arrays.asList("Increasing render speed", "Connecting scenes smoothly and maintaining narrative flow", "Replacing cinematography", "Managing audio levels only"), 1));

            list.add(new QuizQuestion("A cut transition is BEST described as:", 
                Arrays.asList("A complex visual effect", "An immediate switch from one shot to another", "A slow fade between scenes", "A color grading adjustment"), 1));

            list.add(new QuizQuestion("Dissolve transitions are MOST commonly used to show:", 
                Arrays.asList("Sudden action intensity", "Passage of time or emotional connection", "Camera malfunction", "Random pacing changes"), 1));

            list.add(new QuizQuestion("What is the PRIMARY role of scene flow?", 
                Arrays.asList("Controlling internet speed", "Maintaining emotional and narrative continuity", "Replacing screenplay structure", "Reducing cinematic immersion"), 1));

            list.add(new QuizQuestion("Fade-in transitions usually indicate:", 
                Arrays.asList("Ending of the story", "Beginning of a scene or sequence", "Technical interruption", "Random visual shift"), 1));

            list.add(new QuizQuestion("Fade-out transitions MOST commonly suggest:", 
                Arrays.asList("Emotional intensity only", "Closure, ending, or passage of time", "Character introduction", "Flat pacing"), 1));

            list.add(new QuizQuestion("Match cuts are used to:", 
                Arrays.asList("Randomly connect scenes", "Link scenes visually or thematically", "Replace dialogue scenes", "Reduce emotional impact"), 1));

            list.add(new QuizQuestion("Why are smooth transitions important?", 
                Arrays.asList("They weaken pacing", "They help audiences stay immersed in the story", "They replace cinematography", "They reduce visual continuity"), 1));

            list.add(new QuizQuestion("Which transition is MOST effective for dramatic scene changes?", 
                Arrays.asList("Hard cut only", "Fade or dissolve depending on emotional tone", "Random flash effects", "Flat transitions"), 1));

            list.add(new QuizQuestion("J-cuts and L-cuts mainly improve:", 
                Arrays.asList("Camera movement precision", "Audio continuity between scenes", "Lighting contrast", "Rendering speed"), 1));

            list.add(new QuizQuestion("Why should transitions avoid being overused?", 
                Arrays.asList("Overuse improves storytelling automatically", "Excessive transitions can distract audiences", "It replaces pacing", "It increases emotional realism"), 1));

            list.add(new QuizQuestion("Which transition style BEST fits fast-paced action scenes?", 
                Arrays.asList("Slow dissolve", "Quick hard cuts", "Long fade-outs", "Flat visual transitions"), 1));

            list.add(new QuizQuestion("What does scene flow primarily affect?", 
                Arrays.asList("Internet buffering", "Emotional rhythm and narrative clarity", "Audio compression", "Ticket pricing"), 1));

            list.add(new QuizQuestion("Invisible editing refers to:", 
                Arrays.asList("Removing all cuts completely", "Seamless editing that doesn’t distract the audience", "Random shot sequencing", "Flat cinematic rhythm"), 1));

            list.add(new QuizQuestion("Why is continuity important between scenes?", 
                Arrays.asList("It weakens immersion", "It maintains logical and emotional consistency", "It replaces visual storytelling", "It reduces pacing quality"), 1));

            list.add(new QuizQuestion("Montage transitions are MOST commonly used to:", 
                Arrays.asList("Slow storytelling intentionally", "Compress time and show progression", "Replace emotional drama", "Flatten visual energy"), 1));

            list.add(new QuizQuestion("Which transition mistake MOST weakens editing quality?", 
                Arrays.asList("Purposeful scene flow", "Distracting transitions without narrative purpose", "Motivated cuts", "Smooth continuity editing"), 1));

            list.add(new QuizQuestion("Scene transitions should ALWAYS support:", 
                Arrays.asList("Storytelling and emotional engagement", "Random experimentation only", "Technical complexity alone", "Flat cinematic structure"), 0));

            list.add(new QuizQuestion("Effective scene flow ultimately helps audiences:", 
                Arrays.asList("Understand emotional and narrative progression clearly", "Ignore cinematic immersion", "Focus only on editing techniques", "Experience weaker pacing"), 0));

            list.add(new QuizQuestion("Strong transitions and scene flow create:", 
                Arrays.asList("Smooth cinematic rhythm and immersive storytelling", "Visual confusion only", "Random pacing shifts", "Emotional disconnection"), 0));

        } else if (title.contains("Audio Editing & Sound Design")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of sound design in filmmaking?", 
                Arrays.asList("Improving internet speed", "Enhancing atmosphere, emotion, and realism", "Replacing cinematography", "Managing production schedules"), 1));

            list.add(new QuizQuestion("Audio editing mainly involves:", 
                Arrays.asList("Camera movement planning", "Organizing, trimming, and balancing sound elements", "Lighting setup only", "Storyboard design"), 1));

            list.add(new QuizQuestion("Dialogue editing is primarily used to:", 
                Arrays.asList("Replace visual storytelling", "Clean and synchronize spoken dialogue", "Reduce emotional impact", "Flatten cinematic atmosphere"), 1));

            list.add(new QuizQuestion("Foley sound refers to:", 
                Arrays.asList("Background music only", "Artificially created everyday sound effects", "Camera noise", "Lighting distortion"), 1));

            list.add(new QuizQuestion("What is the PRIMARY role of background music?", 
                Arrays.asList("Replacing dialogue completely", "Supporting emotional tone and pacing", "Managing audio hardware", "Reducing immersion"), 1));

            list.add(new QuizQuestion("Sound effects mainly help to:", 
                Arrays.asList("Weaken realism", "Enhance environmental immersion and impact", "Replace cinematography", "Reduce narrative clarity"), 1));

            list.add(new QuizQuestion("What is audio synchronization?", 
                Arrays.asList("Matching sound accurately with visuals", "Increasing export quality only", "Replacing editing transitions", "Adjusting lighting timing"), 0));

            list.add(new QuizQuestion("Which audio element MOST strongly influences emotional atmosphere?", 
                Arrays.asList("Internet buffering", "Music and ambient sound", "Ticket pricing", "Subtitle formatting"), 1));

            list.add(new QuizQuestion("Silence in sound design is often used to:", 
                Arrays.asList("Remove emotional engagement", "Build tension and emotional emphasis", "Replace pacing", "Flatten cinematic rhythm"), 1));

            list.add(new QuizQuestion("Ambient sound mainly creates:", 
                Arrays.asList("Technical realism only", "Environmental atmosphere and immersion", "Flat audio space", "Visual continuity"), 1));

            list.add(new QuizQuestion("What is ADR (Automated Dialogue Replacement)?", 
                Arrays.asList("Re-recording dialogue during post-production", "Camera stabilization technique", "Color grading adjustment", "Visual transition effect"), 0));

            list.add(new QuizQuestion("Why is audio balancing important?", 
                Arrays.asList("It weakens cinematic immersion", "It ensures clarity between dialogue, music, and effects", "It replaces storytelling", "It reduces pacing quality"), 1));

            list.add(new QuizQuestion("Sound bridges are mainly used to:", 
                Arrays.asList("Disconnect scenes emotionally", "Smoothly connect scenes through audio continuity", "Replace transitions completely", "Flatten cinematic atmosphere"), 1));

            list.add(new QuizQuestion("Which sound design technique MOST effectively creates suspense?", 
                Arrays.asList("Flat ambient tone", "Gradual sound buildup and silence contrast", "Constant loud music only", "Random sound placement"), 1));

            list.add(new QuizQuestion("Why are low-frequency sounds effective in thrillers?", 
                Arrays.asList("They reduce tension", "They create psychological unease and intensity", "They replace emotional storytelling", "They flatten cinematic depth"), 1));

            list.add(new QuizQuestion("Audio transitions should ALWAYS support:", 
                Arrays.asList("Storytelling and emotional continuity", "Random experimentation only", "Technical complexity alone", "Flat cinematic rhythm"), 0));

            list.add(new QuizQuestion("Which sound editing mistake MOST weakens immersion?", 
                Arrays.asList("Balanced sound mixing", "Poorly synchronized or inconsistent audio", "Emotional sound design", "Motivated ambient effects"), 1));

            list.add(new QuizQuestion("Why is dynamic range important in sound design?", 
                Arrays.asList("It weakens emotional impact", "It creates variation between quiet and loud moments", "It replaces cinematography", "It reduces narrative tension"), 1));

            list.add(new QuizQuestion("Effective sound design ultimately helps audiences:", 
                Arrays.asList("Emotionally connect with the cinematic world", "Ignore visual storytelling", "Focus only on technical audio", "Experience weaker immersion"), 0));

            list.add(new QuizQuestion("Strong audio editing and sound design create:", 
                Arrays.asList("Emotional depth, realism, and immersive storytelling", "Flat cinematic atmosphere", "Random emotional pacing", "Technical confusion only"), 0));

        } else if (title.contains("Color Correction & Color Grading")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of color correction in video editing?", 
                Arrays.asList("Adding visual effects only", "Fixing exposure, white balance, and color accuracy", "Replacing cinematography", "Managing audio levels"), 1));

            list.add(new QuizQuestion("Color grading mainly helps to:", 
                Arrays.asList("Improve internet speed", "Create cinematic mood and visual style", "Replace storytelling", "Reduce emotional immersion"), 1));

            list.add(new QuizQuestion("White balance correction is used to:", 
                Arrays.asList("Add motion blur", "Remove unnatural color temperature from footage", "Replace visual continuity", "Increase render speed"), 1));

            list.add(new QuizQuestion("Warm color tones generally create feelings of:", 
                Arrays.asList("Isolation and sadness", "Comfort, energy, or intimacy", "Emotional emptiness", "Flat cinematic mood"), 1));

            list.add(new QuizQuestion("Cool color tones are MOST commonly associated with:", 
                Arrays.asList("Warm nostalgia only", "Tension, calmness, or emotional distance", "Hyperactive energy", "Random visual atmosphere"), 1));

            list.add(new QuizQuestion("What is saturation in color grading?", 
                Arrays.asList("Audio intensity", "Intensity or richness of colors", "Camera movement speed", "Editing rhythm"), 1));

            list.add(new QuizQuestion("Desaturated colors often create:", 
                Arrays.asList("Vibrant cheerful visuals", "Realistic, gritty, or emotionally muted tone", "Random cinematic energy", "Technical realism only"), 1));

            list.add(new QuizQuestion("Why is contrast important in color grading?", 
                Arrays.asList("It weakens audience focus", "It shapes visual depth and emotional intensity", "It replaces lighting", "It reduces cinematic atmosphere"), 1));

            list.add(new QuizQuestion("LUT stands for:", 
                Arrays.asList("Lighting Utility Tool", "Look-Up Table", "Lens Update Technique", "Layer Utility Transition"), 1));

            list.add(new QuizQuestion("Color grading is usually performed during:", 
                Arrays.asList("Pre-production", "Post-production", "Casting sessions", "Storyboarding only"), 1));

            list.add(new QuizQuestion("Which color is MOST commonly associated with danger or intensity?", 
                Arrays.asList("Blue", "Red", "Green", "White"), 1));

            list.add(new QuizQuestion("Why do filmmakers use consistent color palettes?", 
                Arrays.asList("To confuse audiences intentionally", "To maintain visual and emotional cohesion", "To replace narrative structure", "To flatten cinematic rhythm"), 1));

            list.add(new QuizQuestion("High contrast grading is MOST effective for:", 
                Arrays.asList("Flat emotional tone", "Dramatic tension and visual intensity", "Random cinematic pacing", "Neutral realism only"), 1));

            list.add(new QuizQuestion("Shadows in color grading help to:", 
                Arrays.asList("Remove cinematic depth", "Add atmosphere, mystery, and visual contrast", "Replace framing techniques", "Reduce audience immersion"), 1));

            list.add(new QuizQuestion("Why is skin tone correction important?", 
                Arrays.asList("It weakens realism", "It maintains natural and believable character appearance", "It replaces visual storytelling", "It flattens emotional atmosphere"), 1));

            list.add(new QuizQuestion("Which grading style is MOST common in thriller films?", 
                Arrays.asList("Bright pastel colors only", "Dark cool tones with strong contrast", "Flat neutral grading", "Warm romantic saturation"), 1));

            list.add(new QuizQuestion("Color grading should ALWAYS support:", 
                Arrays.asList("Storytelling and emotional tone", "Random experimentation only", "Technical complexity alone", "Editing workflow exclusively"), 0));

            list.add(new QuizQuestion("Which color grading mistake MOST weakens cinematic quality?", 
                Arrays.asList("Controlled visual consistency", "Overprocessed unnatural color balance", "Motivated emotional color tone", "Balanced contrast control"), 1));

            list.add(new QuizQuestion("Effective color correction and grading ultimately help audiences:", 
                Arrays.asList("Emotionally immerse themselves in the cinematic world", "Ignore visual storytelling", "Focus only on technical editing", "Experience weaker emotional connection"), 0));

            list.add(new QuizQuestion("Strong color grading creates:", 
                Arrays.asList("Cinematic atmosphere and emotional identity", "Flat visual storytelling", "Random emotional pacing", "Technical confusion only"), 0));

        } else if (title.contains("Editing Rhythm & Pacing")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of pacing in editing?", 
                Arrays.asList("Increasing internet speed", "Controlling the speed and emotional flow of storytelling", "Replacing cinematography", "Managing production schedules"), 1));

            list.add(new QuizQuestion("Editing rhythm is mainly created through:", 
                Arrays.asList("Camera battery performance", "Shot timing, cuts, and scene duration", "Ticket pricing", "Audio cables only"), 1));

            list.add(new QuizQuestion("Fast-paced editing usually creates:", 
                Arrays.asList("Emotional stillness", "Energy, urgency, and excitement", "Flat cinematic atmosphere", "Narrative confusion only"), 1));

            list.add(new QuizQuestion("Slow pacing is MOST effective for:", 
                Arrays.asList("Building emotion, atmosphere, or suspense", "Action montages only", "Random scene transitions", "Technical realism only"), 0));

            list.add(new QuizQuestion("Which editing factor MOST directly affects pacing?", 
                Arrays.asList("Lighting setup", "Shot duration", "Costume design", "Internet buffering"), 1));

            list.add(new QuizQuestion("Why is rhythm important in editing?", 
                Arrays.asList("It weakens audience immersion", "It shapes emotional engagement and narrative flow", "It replaces screenplay structure", "It reduces cinematic atmosphere"), 1));

            list.add(new QuizQuestion("What is the effect of rapid cutting during action scenes?", 
                Arrays.asList("Emotional calmness", "Adrenaline and intensity", "Flat storytelling rhythm", "Reduced audience focus"), 1));

            list.add(new QuizQuestion("Long takes are often used to create:", 
                Arrays.asList("Narrative confusion", "Realism, immersion, and tension", "Random pacing shifts", "Flat cinematic visuals"), 1));

            list.add(new QuizQuestion("Why should editors avoid pacing that feels repetitive?", 
                Arrays.asList("Repetition improves immersion automatically", "It can make scenes feel boring or emotionally flat", "It replaces cinematic rhythm", "It reduces continuity"), 1));

            list.add(new QuizQuestion("Music heavily influences pacing by:", 
                Arrays.asList("Replacing editing transitions", "Controlling emotional timing and energy", "Flattening cinematic tension", "Weakening audience engagement"), 1));

            list.add(new QuizQuestion("A montage sequence mainly helps to:", 
                Arrays.asList("Slow down storytelling completely", "Compress time and accelerate narrative progression", "Remove emotional tension", "Replace dialogue scenes"), 1));

            list.add(new QuizQuestion("Which pacing technique BEST builds suspense?", 
                Arrays.asList("Constant fast cutting only", "Gradual escalation with controlled timing", "Random scene order", "Flat editing structure"), 1));

            list.add(new QuizQuestion("Why are pauses important in editing rhythm?", 
                Arrays.asList("They weaken emotional flow", "They create tension, emphasis, and realism", "They replace sound design", "They reduce cinematic immersion"), 1));

            list.add(new QuizQuestion("What is the PRIMARY danger of pacing that is TOO fast?", 
                Arrays.asList("Better immersion automatically", "Audience confusion and emotional overload", "Stronger narrative clarity", "Improved realism naturally"), 1));

            list.add(new QuizQuestion("Which editing principle MOST supports smooth rhythm?", 
                Arrays.asList("Random shot timing", "Motivated and emotionally purposeful cuts", "Flat visual sequencing", "Technical complexity alone"), 1));

            list.add(new QuizQuestion("Visual rhythm can also be created through:", 
                Arrays.asList("Repeated movement and composition patterns", "Ticket pricing changes", "Internet buffering", "Subtitle formatting only"), 0));

            list.add(new QuizQuestion("Why do editors vary pacing throughout a film?", 
                Arrays.asList("To confuse audiences intentionally", "To maintain emotional dynamics and engagement", "To replace cinematography", "To reduce tension"), 1));

            list.add(new QuizQuestion("Which pacing mistake MOST weakens storytelling?", 
                Arrays.asList("Emotional rhythm variation", "Scenes staying too long without narrative purpose", "Motivated editing transitions", "Strong cinematic flow"), 1));

            list.add(new QuizQuestion("Editing rhythm should ALWAYS support:", 
                Arrays.asList("Storytelling and emotional immersion", "Random experimentation only", "Technical complexity alone", "Flat cinematic pacing"), 0));

            list.add(new QuizQuestion("Effective pacing and rhythm ultimately help audiences:", 
                Arrays.asList("Emotionally engage with the cinematic journey", "Ignore narrative immersion", "Focus only on technical editing", "Experience weaker storytelling impact"), 0));

        } else if (title.contains("Cinematic Editing Techniques")) {
            list.add(new QuizQuestion("What is the PRIMARY goal of cinematic editing?", 
                Arrays.asList("Increasing internet speed", "Enhancing storytelling, emotion, and visual immersion", "Replacing cinematography", "Managing production schedules"), 1));

            list.add(new QuizQuestion("Cinematic editing mainly helps audiences to:", 
                Arrays.asList("Focus only on technical cuts", "Emotionally experience the story flow", "Ignore visual storytelling", "Reduce immersion"), 1));

            list.add(new QuizQuestion("Continuity editing is mainly used to:", 
                Arrays.asList("Create random scene order", "Maintain smooth and logical storytelling flow", "Replace sound design", "Flatten cinematic rhythm"), 1));

            list.add(new QuizQuestion("Montage editing is MOST effective for:", 
                Arrays.asList("Slowing the narrative completely", "Compress time and show progression", "Removing emotional engagement", "Replacing character development"), 1));

            list.add(new QuizQuestion("Jump cuts are MOST commonly used to create:", 
                Arrays.asList("Seamless realism only", "Stylized pacing or urgency", "Flat cinematic tone", "Emotional stillness"), 1));

            list.add(new QuizQuestion("Match cuts mainly connect scenes through:", 
                Arrays.asList("Random visual similarity", "Visual or thematic relationships", "Technical rendering only", "Audio distortion"), 1));

            list.add(new QuizQuestion("Why are reaction shots important in editing?", 
                Arrays.asList("They weaken immersion", "They emphasize emotional impact and audience connection", "They replace cinematography", "They reduce pacing quality"), 1));

            list.add(new QuizQuestion("What is cross-cutting primarily used for?", 
                Arrays.asList("Flattening visual rhythm", "Showing simultaneous actions in different locations", "Replacing dialogue scenes", "Reducing narrative tension"), 1));

            list.add(new QuizQuestion("Which editing technique BEST creates suspense?", 
                Arrays.asList("Random scene arrangement", "Gradual pacing and tension buildup", "Constant exposition only", "Flat cinematic structure"), 1));

            list.add(new QuizQuestion("Invisible editing refers to:", 
                Arrays.asList("Removing all cuts completely", "Seamless editing that doesn’t distract viewers", "Random transitions", "Experimental editing chaos"), 1));

            list.add(new QuizQuestion("Why is pacing important in cinematic editing?", 
                Arrays.asList("It controls internet buffering", "It shapes emotional rhythm and audience engagement", "It replaces visual storytelling", "It weakens narrative flow"), 1));

            list.add(new QuizQuestion("L-cuts and J-cuts mainly improve:", 
                Arrays.asList("Camera stabilization", "Audio and scene transition flow", "Lighting contrast", "Rendering speed"), 1));

            list.add(new QuizQuestion("Why are long takes sometimes preferred in cinematic editing?", 
                Arrays.asList("They weaken realism", "They create immersion and uninterrupted emotional tension", "They replace pacing", "They flatten visual storytelling"), 1));

            list.add(new QuizQuestion("Which editing style MOST effectively creates emotional realism?", 
                Arrays.asList("Random visual cuts", "Motivated and emotionally driven editing", "Flat sequencing", "Technical complexity alone"), 1));

            list.add(new QuizQuestion("Parallel editing mainly helps to:", 
                Arrays.asList("Remove narrative clarity", "Build tension by connecting simultaneous storylines", "Replace cinematography", "Reduce audience immersion"), 1));

            list.add(new QuizQuestion("Why do editors cut on action?", 
                Arrays.asList("To create visual confusion", "To make transitions feel smooth and natural", "To flatten pacing", "To weaken emotional continuity"), 1));

            list.add(new QuizQuestion("Which editing mistake MOST weakens cinematic immersion?", 
                Arrays.asList("Purposeful pacing", "Distracting cuts without emotional or narrative motivation", "Smooth scene flow", "Emotional continuity editing"), 1));

            list.add(new QuizQuestion("Cinematic editing techniques should ALWAYS support:", 
                Arrays.asList("Storytelling and emotional engagement", "Random experimentation only", "Technical complexity alone", "Flat visual rhythm"), 0));

            list.add(new QuizQuestion("Effective cinematic editing ultimately helps audiences:", 
                Arrays.asList("Emotionally immerse themselves in the film world", "Ignore narrative pacing", "Focus only on technical editing", "Experience weaker storytelling impact"), 0));

            list.add(new QuizQuestion("Strong cinematic editing creates:", 
                Arrays.asList("Emotional rhythm, immersion, and narrative clarity", "Random cinematic confusion", "Flat emotional pacing", "Technical overload only"), 0));

        } else if (title.contains("VFX & Motion Graphics Basics")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of VFX in filmmaking?", 
                Arrays.asList("Replacing storytelling completely", "Enhancing or creating visuals digitally", "Managing audio levels", "Increasing internet speed"), 1));

            list.add(new QuizQuestion("Motion graphics mainly involve:", 
                Arrays.asList("Live-action cinematography only", "Animated graphic elements and text", "Camera stabilization", "Lighting setup"), 1));

            list.add(new QuizQuestion("CGI stands for:", 
                Arrays.asList("Cinematic Graphic Integration", "Computer-Generated Imagery", "Camera Generated Illusion", "Creative Graphic Interface"), 1));

            list.add(new QuizQuestion("Green screen technology is primarily used for:", 
                Arrays.asList("Audio editing", "Replacing backgrounds digitally", "Camera movement tracking only", "Color grading"), 1));

            list.add(new QuizQuestion("What is compositing in VFX?", 
                Arrays.asList("Arranging audio tracks", "Combining multiple visual elements into one shot", "Trimming footage", "Rendering sound effects"), 1));

            list.add(new QuizQuestion("Motion tracking is mainly used to:", 
                Arrays.asList("Replace editing transitions", "Attach digital elements to moving objects", "Flatten visual composition", "Reduce cinematic realism"), 1));

            list.add(new QuizQuestion("Which software is MOST commonly used for motion graphics?", 
                Arrays.asList("Microsoft Word", "Adobe After Effects", "Calculator App", "Paint only"), 1));

            list.add(new QuizQuestion("Why are VFX important in modern filmmaking?", 
                Arrays.asList("They weaken immersion", "They create visuals impossible or expensive to shoot practically", "They replace storytelling quality", "They reduce cinematic realism"), 1));

            list.add(new QuizQuestion("What is the PRIMARY role of motion graphics in videos?", 
                Arrays.asList("Replacing actors completely", "Enhancing communication and visual presentation", "Flattening cinematic rhythm", "Removing emotional tone"), 1));

            list.add(new QuizQuestion("Keyframing in animation refers to:", 
                Arrays.asList("Audio synchronization only", "Defining important motion points over time", "Camera stabilization", "Storyboard creation"), 1));

            list.add(new QuizQuestion("Why is realism important in visual effects?", 
                Arrays.asList("Unrealistic VFX always improve immersion", "Believable effects help audiences stay immersed", "It replaces cinematography", "It weakens storytelling"), 1));

            list.add(new QuizQuestion("Particle effects are commonly used for:", 
                Arrays.asList("Dialogue editing", "Smoke, fire, sparks, or magical visuals", "Camera lens correction", "Flat transitions"), 1));

            list.add(new QuizQuestion("Motion blur in VFX mainly helps to:", 
                Arrays.asList("Reduce realism", "Create natural-looking movement", "Replace camera movement", "Flatten cinematic visuals"), 1));

            list.add(new QuizQuestion("Why are transitions important in motion graphics?", 
                Arrays.asList("They weaken visual flow", "They create smooth and engaging movement between elements", "They replace editing rhythm", "They reduce immersion"), 1));

            list.add(new QuizQuestion("Which VFX technique MOST effectively creates futuristic environments?", 
                Arrays.asList("Static audio design", "CGI environment creation", "Flat lighting", "Random editing cuts"), 1));

            list.add(new QuizQuestion("Motion graphics should ALWAYS support:", 
                Arrays.asList("Storytelling and visual communication", "Random experimentation only", "Technical complexity alone", "Flat cinematic pacing"), 0));

            list.add(new QuizQuestion("Which VFX mistake MOST weakens cinematic immersion?", 
                Arrays.asList("Realistic compositing", "Poorly integrated or unrealistic effects", "Motivated visual enhancement", "Emotional visual consistency"), 1));

            list.add(new QuizQuestion("Rendering in VFX refers to:", 
                Arrays.asList("Recording live-action footage", "Processing visual effects into final output", "Adjusting screenplay structure", "Replacing cinematography"), 1));

            list.add(new QuizQuestion("Effective VFX and motion graphics ultimately help audiences:", 
                Arrays.asList("Emotionally immerse themselves in the cinematic world", "Ignore visual storytelling", "Focus only on technical visuals", "Experience weaker engagement"), 0));

            list.add(new QuizQuestion("Strong VFX and motion graphics create:", 
                Arrays.asList("Spectacle, immersion, and enhanced storytelling", "Flat cinematic visuals", "Random emotional pacing", "Technical confusion only"), 0));

        } else if (title.contains("Exporting & Final Rendering")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of exporting in video editing?", 
                Arrays.asList("Recording new footage", "Creating the final playable video file", "Adjusting camera movement", "Replacing sound design"), 1));

            list.add(new QuizQuestion("Rendering mainly refers to:", 
                Arrays.asList("Shooting scenes again", "Processing edited footage into final output", "Organizing project files", "Managing internet speed"), 1));

            list.add(new QuizQuestion("Why is export quality important?", 
                Arrays.asList("It weakens cinematic visuals", "It affects video clarity and audience experience", "It replaces storytelling", "It reduces emotional immersion"), 1));

            list.add(new QuizQuestion("MP4 is BEST known as:", 
                Arrays.asList("Lighting setup format", "Common video file format", "Audio-only format", "Editing transition style"), 1));

            list.add(new QuizQuestion("Resolution in video exporting refers to:", 
                Arrays.asList("Audio balance only", "Number of pixels displayed in the video", "Editing rhythm", "Camera movement speed"), 1));

            list.add(new QuizQuestion("Which export setting MOST affects video sharpness?", 
                Arrays.asList("Bitrate and resolution", "Subtitle font", "Internet buffering", "Timeline color"), 0));

            list.add(new QuizQuestion("What is bitrate in video exporting?", 
                Arrays.asList("Camera lens speed", "Amount of data processed per second in video", "Audio synchronization tool", "Lighting intensity"), 1));

            list.add(new QuizQuestion("Higher bitrate generally results in:", 
                Arrays.asList("Lower video quality", "Better visual quality and larger file size", "Faster rendering only", "Reduced cinematic depth"), 1));

            list.add(new QuizQuestion("Why are export presets useful?", 
                Arrays.asList("They weaken workflow efficiency", "They simplify optimized export settings for platforms", "They replace editing skills", "They reduce cinematic quality"), 1));

            list.add(new QuizQuestion("What is the PRIMARY role of codecs in rendering?", 
                Arrays.asList("Managing camera movement", "Compressing and encoding video data", "Replacing transitions", "Controlling lighting contrast"), 1));

            list.add(new QuizQuestion("H.264 is MOST commonly used because it:", 
                Arrays.asList("Creates random video effects", "Balances quality and file size efficiently", "Replaces rendering completely", "Weakens export compatibility"), 1));

            list.add(new QuizQuestion("Why is frame rate important during export?", 
                Arrays.asList("It controls audio volume", "It affects smoothness of motion playback", "It replaces pacing", "It weakens cinematic immersion"), 1));

            list.add(new QuizQuestion("What is the danger of exporting with incorrect settings?", 
                Arrays.asList("Stronger visual quality automatically", "Reduced quality or playback compatibility issues", "Better narrative pacing", "Improved emotional immersion"), 1));

            list.add(new QuizQuestion("Why do editors preview videos before final export?", 
                Arrays.asList("To weaken workflow speed", "To identify visual or audio errors", "To replace rendering", "To reduce cinematic quality"), 1));

            list.add(new QuizQuestion("Audio export settings mainly affect:", 
                Arrays.asList("Camera lens distortion", "Sound clarity and synchronization", "Lighting consistency", "Visual pacing only"), 1));

            list.add(new QuizQuestion("Cloud rendering is mainly useful for:", 
                Arrays.asList("Flat cinematic workflow", "Faster rendering using online processing resources", "Replacing editing software", "Reducing export quality"), 1));

            list.add(new QuizQuestion("Which export mistake MOST weakens final video quality?", 
                Arrays.asList("Correct bitrate balance", "Excessive compression and low resolution", "Proper codec selection", "Optimized rendering settings"), 1));

            list.add(new QuizQuestion("Final rendering should ALWAYS support:", 
                Arrays.asList("Storytelling quality and professional presentation", "Random experimentation only", "Technical complexity alone", "Flat visual structure"), 0));

            list.add(new QuizQuestion("Effective exporting and rendering ultimately help creators:", 
                Arrays.asList("Deliver polished cinematic content professionally", "Ignore visual quality", "Focus only on technical complexity", "Experience weaker storytelling impact"), 0));

            list.add(new QuizQuestion("Strong export and rendering workflow creates:", 
                Arrays.asList("High-quality cinematic presentation and smooth playback", "Flat visual quality", "Random playback errors", "Technical confusion only"), 0));

        } else if (title.contains("Conflict")) {
            list.add(new QuizQuestion("What is the PRIMARY purpose of conflict in storytelling?", 
                Arrays.asList("Improving lighting quality", "Creating tension and driving the narrative forward", "Reducing emotional engagement", "Replacing cinematography"), 1));

            list.add(new QuizQuestion("Emotional drama mainly focuses on:", 
                Arrays.asList("Technical filmmaking only", "Human emotions, relationships, and struggles", "Camera lens settings", "Editing software shortcuts"), 1));

            list.add(new QuizQuestion("Which type of conflict occurs within a character’s mind?", 
                Arrays.asList("External conflict", "Internal conflict", "Environmental conflict", "Social conflict"), 1));

            list.add(new QuizQuestion("What is the MAIN effect of emotional stakes in a story?", 
                Arrays.asList("Weakening audience connection", "Increasing audience investment and tension", "Reducing pacing", "Eliminating character development"), 1));

            list.add(new QuizQuestion("A protagonist without meaningful conflict usually becomes:", 
                Arrays.asList("Emotionally compelling", "Uninteresting and flat", "More realistic automatically", "Technically stronger"), 1));

            list.add(new QuizQuestion("Which storytelling element MOST intensifies emotional drama?", 
                Arrays.asList("Random scene order", "Strong character relationships and consequences", "Flat dialogue", "Technical exposition"), 1));

            list.add(new QuizQuestion("Why is vulnerability important in emotional storytelling?", 
                Arrays.asList("It weakens realism", "It makes characters relatable and human", "It removes dramatic tension", "It slows pacing intentionally"), 1));

            list.add(new QuizQuestion("External conflict refers to:", 
                Arrays.asList("Emotional thoughts only", "Challenges from outside forces or characters", "Editing rhythm", "Camera movement patterns"), 1));

            list.add(new QuizQuestion("Which dialogue style BEST strengthens emotional drama?", 
                Arrays.asList("Emotionless exposition", "Emotionally layered dialogue with subtext", "Technical explanations only", "Constant shouting"), 1));

            list.add(new QuizQuestion("What role does silence play in emotional scenes?", 
                Arrays.asList("No role at all", "Creating tension and emotional depth", "Replacing cinematography", "Reducing realism"), 1));

            list.add(new QuizQuestion("Why are flawed characters often more compelling?", 
                Arrays.asList("They avoid emotional realism", "They feel human and relatable", "They remove narrative tension", "They reduce audience empathy"), 1));

            list.add(new QuizQuestion("A dramatic climax is BEST described as:", 
                Arrays.asList("The opening introduction", "The peak emotional or narrative confrontation", "A random transition scene", "Editing continuity"), 1));

            list.add(new QuizQuestion("What is the danger of weak emotional conflict?", 
                Arrays.asList("Stronger pacing automatically", "Reduced audience engagement", "Better narrative realism", "Increased tension naturally"), 1));

            list.add(new QuizQuestion("Why is character motivation important in emotional drama?", 
                Arrays.asList("It controls camera movement", "It explains why characters make emotional choices", "It replaces screenplay structure", "It reduces dramatic tension"), 1));

            list.add(new QuizQuestion("Which technique MOST effectively builds suspense in emotional scenes?", 
                Arrays.asList("Revealing everything immediately", "Gradual escalation of tension and uncertainty", "Flat pacing only", "Random visual transitions"), 1));

            list.add(new QuizQuestion("Emotional conflict between characters is strongest when:", 
                Arrays.asList("Stakes are meaningful and personal", "Dialogue is completely technical", "Characters have no emotional history", "Conflict is random and unexplained"), 0));

            list.add(new QuizQuestion("What is catharsis in dramatic storytelling?", 
                Arrays.asList("Technical editing process", "Emotional release experienced by the audience", "Lighting adjustment technique", "Camera stabilization"), 1));

            list.add(new QuizQuestion("Why do writers use emotional contrast in scenes?", 
                Arrays.asList("To weaken pacing", "To create stronger emotional impact and variation", "To remove tension", "To confuse viewers"), 1));

            list.add(new QuizQuestion("Which element MOST strengthens audience empathy?", 
                Arrays.asList("Emotional honesty and relatable struggles", "Technical exposition only", "Random emotional reactions", "Visual effects alone"), 0));

            list.add(new QuizQuestion("Effective emotional drama ultimately helps audiences:", 
                Arrays.asList("Feel emotionally disconnected", "Emotionally invest in characters and story", "Focus only on technical filmmaking", "Ignore narrative tension"), 1));

        } else {
            // Default to Direction Fundamentals
            list.add(new QuizQuestion("What is the MOST important responsibility of a film director?", 
                Arrays.asList("Managing theatre bookings", "Translating the script into visual storytelling", "Selling movie tickets", "Designing posters"), 1));

            list.add(new QuizQuestion("A director’s “vision” mainly refers to:", 
                Arrays.asList("Camera brand preference", "Personal interpretation and presentation of the story", "Actor salary planning", "Editing software choice"), 1));

            list.add(new QuizQuestion("During production, who primarily guides actor performances?", 
                Arrays.asList("Producer", "Editor", "Director", "Distributor"), 2));

            list.add(new QuizQuestion("Which document does a director study MOST before shooting?", 
                Arrays.asList("Restaurant menu", "Script/Screenplay", "Theatre agreement", "Marketing poster"), 1));

            list.add(new QuizQuestion("What is the purpose of a storyboard?", 
                Arrays.asList("Audio mixing", "Visual planning of scenes and shots", "Budget calculation", "Costume washing"), 1));

            list.add(new QuizQuestion("A director works MOST closely with which department for visual style?", 
                Arrays.asList("Catering", "Cinematography", "Transportation", "Ticketing"), 1));

            list.add(new QuizQuestion("What does “blocking” mean in directing?", 
                Arrays.asList("Removing scenes", "Planning actor movement in a scene", "Audio editing", "Camera repairing"), 1));

            list.add(new QuizQuestion("Why is communication important for a director?", 
                Arrays.asList("To confuse departments", "To coordinate all creative and technical teams", "To reduce shooting quality", "To avoid rehearsals"), 1));

            list.add(new QuizQuestion("Which shot commonly establishes location and atmosphere?", 
                Arrays.asList("Close-up", "Medium shot", "Establishing shot", "Dutch angle"), 2));

            list.add(new QuizQuestion("What is the director’s role during post-production?", 
                Arrays.asList("Ignore editing", "Supervise editing and storytelling flow", "Sell theatre snacks", "Design tickets"), 1));

            list.add(new QuizQuestion("Which quality is MOST essential for a successful director?", 
                Arrays.asList("Laziness", "Leadership", "Silence", "Fear"), 1));

            list.add(new QuizQuestion("What is “mise-en-scène”?", 
                Arrays.asList("Editing style only", "Everything placed within the frame", "Audio exporting", "Theatre lighting"), 1));

            list.add(new QuizQuestion("A director uses rehearsals mainly to:", 
                Arrays.asList("Test food quality", "Improve actor performance and scene flow", "Print posters", "Check Wi-Fi speed"), 1));

            list.add(new QuizQuestion("Which camera angle often creates tension or unease?", 
                Arrays.asList("Eye-level shot", "Dutch angle", "Wide shot", "Static shot"), 1));

            list.add(new QuizQuestion("What does pacing in direction affect MOST?", 
                Arrays.asList("Battery life", "Audience emotional engagement", "Ticket price", "Costume color"), 1));

            list.add(new QuizQuestion("A director collaborates with the editor to:", 
                Arrays.asList("Manage theatre cleaning", "Shape narrative rhythm and continuity", "Cook meals", "Sell advertisements"), 1));

            list.add(new QuizQuestion("Why are shot lists important?", 
                Arrays.asList("They delay production", "They organize filming efficiently", "They replace actors", "They create subtitles"), 1));

            list.add(new QuizQuestion("Which directing style allows actors more freedom to improvise?", 
                Arrays.asList("Strict mechanical direction", "Collaborative direction", "Silent direction", "Random direction"), 1));

            list.add(new QuizQuestion("What is the PRIMARY purpose of visual composition?", 
                Arrays.asList("Increase internet speed", "Guide audience attention and emotion", "Reduce editing time only", "Promote snacks"), 1));

            list.add(new QuizQuestion("A strong director ensures that:", 
                Arrays.asList("Scenes feel disconnected", "Every department supports one unified vision", "Actors work independently without guidance", "Editing ignores the script"), 1));
        }

        // Shuffle options for each question to randomize correct answer position
        List<QuizQuestion> shuffledList = new ArrayList<>();
        for (QuizQuestion q : list) {
            List<String> options = new ArrayList<>(q.getOptions());
            String correctAnswer = options.get(q.getCorrectAnswerIndex());
            
            Collections.shuffle(options);
            int newIndex = options.indexOf(correctAnswer);
            
            shuffledList.add(new QuizQuestion(q.getQuestion(), options, newIndex));
        }

        return shuffledList;
    }

    private void calculateAndShowResult() {
        int score = 0;
        Map<Integer, Integer> selections = adapter.getSelectedAnswers();
        
        for (int i = 0; i < questions.size(); i++) {
            if (selections.containsKey(i) && selections.get(i) == questions.get(i).getCorrectAnswerIndex()) {
                score++;
            }
        }

        Intent intent = new Intent(this, QuizResultActivity.class);
        intent.putExtra("score", score);
        intent.putExtra("total", questions.size());
        if (lesson != null) {
            intent.putExtra("lesson_id", lesson.getId());
        }
        intent.putExtra("category", getIntent().getStringExtra("category"));
        startActivity(intent);
        finish();
    }
}

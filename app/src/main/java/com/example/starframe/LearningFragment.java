package com.example.starframe;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LearningFragment extends Fragment {

    private String category;
    private List<VideoLesson> lessons;

    public static LearningFragment newInstance(String category) {
        LearningFragment fragment = new LearningFragment();
        Bundle args = new Bundle();
        args.putString("category", category);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            category = getArguments().getString("category");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_learning, container, false);
        
        RecyclerView rvVideos = view.findViewById(R.id.rvVideos);
        rvVideos.setLayoutManager(new LinearLayoutManager(getContext()));

        switch (category) {
            case "Direction":
                lessons = generateDirectionLessons();
                break;
            case "Script Writing":
                lessons = generateScriptWritingLessons();
                break;
            case "Editing":
                lessons = generateEditingLessons();
                break;
            default:
                lessons = generateCinematographyLessons();
                break;
        }

        VideoAdapter adapter = new VideoAdapter(lessons, category, video -> {
            LearningProgressManager.saveProgress(getContext(), category, video.getTitle(), video.getId(), 45);
            Intent intent;
            if ("Script Writing".equals(category)) {
                intent = new Intent(getContext(), ScreenplayDecoderActivity.class);
            } else if ("Cinematography".equals(category)) {
                intent = new Intent(getContext(), CinematographyMarkupActivity.class);
            } else if ("Editing".equals(category)) {
                intent = new Intent(getContext(), BeforeAfterSliderActivity.class);
            } else if ("Direction".equals(category)) {
                if (video.getId() == 101) {
                    intent = new Intent(getContext(), DirectorRoleActivity.class);
                } else if (video.getId() == 103) {
                    intent = new Intent(getContext(), DirectorBlockingActivity.class);
                } else {
                    intent = new Intent(getContext(), ShotIndexCardsActivity.class);
                }
            } else {
                intent = new Intent(getContext(), VideoPlayerActivity.class);
            }
            intent.putExtra("video_lesson", video);
            intent.putExtra("category", category);
            startActivity(intent);
        });
        rvVideos.setAdapter(adapter);

        return view;
    }

    // Logic replicated from VideoListActivity
    private List<VideoLesson> generateCinematographyLessons() {
        List<VideoLesson> lessons = new ArrayList<>();
        List<QuizQuestion> q = generateSampleQuestions("Cinematography", 25);
        String credits = "Credits to the original creator for this valuable content.";
        
        lessons.add(new VideoLesson(1, "Introduction to Cinematography", "8rAe8RuICYM", "r3YEOpuX5hw", credits, "", q));
        lessons.add(new VideoLesson(2, "Camera Angles & Shot Types", "wLfZL9PZI9k", "1n12ME8C0PY", credits, "", q));
        lessons.add(new VideoLesson(3, "Lighting Techniques", "r2nD_knsNrc", "7U3sKOLoDEQ", credits, "", q));
        lessons.add(new VideoLesson(4, "Composition & Framing", "hUmZldt0DTg", "LFXfzfm0QQ8", credits, "", q));
        lessons.add(new VideoLesson(5, "Camera Movement", "IiyBo-qLDeM", "HGHrAo6jdC4", credits, "", q));
        lessons.add(new VideoLesson(6, "Lens & Depth of Field", "ZGNUqNFfD8M", "5J5rRdSYVAw", credits, "", q));
        lessons.add(new VideoLesson(7, "Color Theory & Color Grading", "UbYjgJuvsDg", "9WwPHzImDt0", credits, "", q));
        lessons.add(new VideoLesson(8, "Visual Storytelling Through Cinematography", "iWQQgZh9EyE", "zdz9rOljoxc", credits, "", q));
        lessons.add(new VideoLesson(9, "Cinematic Lighting & Mood", "r2nD_knsNrc", "XjCP1fUT0xM", credits, "", q));
        lessons.add(new VideoLesson(10, "Advanced Cinematography Techniques", "wjCtuAw2V_A", "XUvTsXKtRZk", credits, "", q));
        
        return lessons;
    }

    private List<VideoLesson> generateDirectionLessons() {
        List<VideoLesson> lessons = new ArrayList<>();
        List<QuizQuestion> qGeneric = generateSampleQuestions("Direction", 25);
        String credits = "Credits to the original YouTuber for this valuable educational content.";
        lessons.add(new VideoLesson(101, "The Role of a Film Director", "kDzUx6t09tg", "1n12ME8C0PY", credits, "", qGeneric));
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
        String credits = "Credits to the original creator for this valuable educational content.";
        
        lessons.add(new VideoLesson(301, "Introduction to Video Editing", "y7Ci_H9bYEk", "3isbTXpKxpg", credits, "", q));
        lessons.add(new VideoLesson(302, "Editing Software Basics", "oUlpbue-Gw0", "8SqvJLjnrO0", credits, "", q));
        lessons.add(new VideoLesson(303, "Cutting & Trimming Techniques", "YtULPT1aBWM", "uze9Eu7gugA", credits, "", q));
        lessons.add(new VideoLesson(304, "Transitions & Scene Flow", "4I1o75jDTZY", "yo0PbbixkBY", credits, "", q));
        lessons.add(new VideoLesson(305, "Audio Editing & Sound Design", "I66_LmOTlSk", "CZh2B896cyM", credits, "", q));
        lessons.add(new VideoLesson(306, "Color Correction & Color Grading", "pAh83khT1no", "6cn001GB5x0", credits, "", q));
        lessons.add(new VideoLesson(307, "Editing Rhythm & Pacing", "DcA-Jfa2fdw", "XcURJM37WnM", credits, "", q));
        lessons.add(new VideoLesson(308, "Cinematic Editing Techniques", "FVR8zz8ci2k", "vI_6PF45A78", credits, "", q));
        lessons.add(new VideoLesson(309, "VFX & Motion Graphics Basics", "JSV9uMEosOo", "Yv3UTj-bKr0", credits, "", q));
        lessons.add(new VideoLesson(310, "Exporting & Final Rendering", "DHSw4yghUZs", "-J3FIbIt2oU", credits, "", q));
        
        return lessons;
    }

    private List<QuizQuestion> generateSampleQuestions(String category, int count) {
        List<QuizQuestion> questions = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            questions.add(new QuizQuestion(category + " Professional Quiz Q" + i, Arrays.asList("A", "B", "C", "D"), 0));
        }
        return questions;
    }
}

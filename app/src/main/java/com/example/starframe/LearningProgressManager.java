package com.example.starframe;

import android.content.Context;
import android.content.SharedPreferences;

public class LearningProgressManager {
    private static final String PREF_NAME = "StarFrameLearningProgress";
    private static final String KEY_LAST_CATEGORY = "last_category";
    private static final String KEY_LAST_LESSON_TITLE = "last_lesson_title";
    private static final String KEY_PROGRESS = "last_progress";
    private static final String KEY_LESSON_ID = "last_lesson_id";

    public static void saveProgress(Context context, String category, String lessonTitle, int lessonId, int progress) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(KEY_LAST_CATEGORY, category);
        editor.putString(KEY_LAST_LESSON_TITLE, lessonTitle);
        editor.putInt(KEY_LESSON_ID, lessonId);
        editor.putInt(KEY_PROGRESS, progress);
        editor.apply();
    }

    public static String getLastCategory(Context context) {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .getString(KEY_LAST_CATEGORY, "Cinematography");
    }

    public static String getLastLessonTitle(Context context) {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .getString(KEY_LAST_LESSON_TITLE, "Introduction to Cinema");
    }

    public static int getLastProgress(Context context) {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .getInt(KEY_PROGRESS, 0);
    }

    public static int getLastLessonId(Context context) {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .getInt(KEY_LESSON_ID, 1);
    }
}

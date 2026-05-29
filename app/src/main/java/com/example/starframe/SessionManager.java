package com.example.starframe;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.List;

public class SessionManager {
    private static final String PREF_NAME = "StarFramePrefs";
    private static final String KEY_IS_SUBSCRIBED = "isSubscribed";
    private static final String KEY_USER_NAME = "userName";
    private SharedPreferences pref;
    private SharedPreferences.Editor editor;
    private Context _context;

    public SessionManager(Context context) {
        this._context = context;
        pref = _context.getSharedPreferences(PREF_NAME, 0);
        editor = pref.edit();
    }

    public void setUserName(String name) {
        editor.putString(KEY_USER_NAME, name);
        editor.apply();
    }

    public String getUserName() {
        return pref.getString(KEY_USER_NAME, "Arun Prasath"); // Default from your image
    }

    public void setSubscriptionStatus(boolean isSubscribed) {
        editor.putBoolean(KEY_IS_SUBSCRIBED, isSubscribed);
        editor.apply();
    }

    public boolean isSubscribed() {
        return pref.getBoolean(KEY_IS_SUBSCRIBED, false);
    }

    public void markLessonCompleted(int lessonId) {
        editor.putBoolean("lesson_" + lessonId, true);
        editor.apply();
    }

    public boolean isLessonCompleted(int lessonId) {
        return pref.getBoolean("lesson_" + lessonId, false);
    }

    public int getCompletedLessonsCount(String category, List<VideoLesson> allLessons) {
        int count = 0;
        for (VideoLesson lesson : allLessons) {
            if (isLessonCompleted(lesson.getId())) {
                count++;
            }
        }
        return count;
    }
    
    public void clear() {
        editor.clear();
        editor.apply();
    }
}

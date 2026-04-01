package com.example.starframe;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    private static final String PREF_NAME = "StarFramePrefs";
    private static final String KEY_IS_SUBSCRIBED = "isSubscribed";
    private SharedPreferences pref;
    private SharedPreferences.Editor editor;
    private Context _context;

    public SessionManager(Context context) {
        this._context = context;
        pref = _context.getSharedPreferences(PREF_NAME, 0);
        editor = pref.edit();
    }

    public void setSubscriptionStatus(boolean isSubscribed) {
        editor.putBoolean(KEY_IS_SUBSCRIBED, isSubscribed);
        editor.commit();
    }

    public boolean isSubscribed() {
        return pref.getBoolean(KEY_IS_SUBSCRIBED, false);
    }
    
    public void clear() {
        editor.clear();
        editor.commit();
    }
}

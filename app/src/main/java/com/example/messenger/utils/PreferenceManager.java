package com.example.messenger.utils;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.messenger.models.User;

public class PreferenceManager {
    private static final String PREF_NAME = "MessengerPrefs";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    private static final String KEY_USER_ID = "userId";
    private static final String KEY_USER_EMAIL = "userEmail";
    private static final String KEY_USER_NAME = "userName";
    private static final String KEY_REMEMBER_ME = "rememberMe";
    private static final String KEY_FIRST_TIME = "firstTime";
    
    private SharedPreferences preferences;
    private SharedPreferences.Editor editor;
    
    public PreferenceManager(Context context) {
        preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = preferences.edit();
    }
    
    // Save user login session
    public void saveUserSession(User user, boolean rememberMe) {
        editor.putBoolean(KEY_IS_LOGGED_IN, true);
        editor.putInt(KEY_USER_ID, user.getId());
        editor.putString(KEY_USER_EMAIL, user.getEmail());
        editor.putString(KEY_USER_NAME, user.getFullName());
        editor.putBoolean(KEY_REMEMBER_ME, rememberMe);
        editor.commit();
    }
    
    // Check if user is logged in
    public boolean isLoggedIn() {
        return preferences.getBoolean(KEY_IS_LOGGED_IN, false);
    }
    
    // Check remember me status
    public boolean isRememberMeEnabled() {
        return preferences.getBoolean(KEY_REMEMBER_ME, false);
    }
    
    // Get logged in user details
    public User getLoggedInUser() {
        if (isLoggedIn()) {
            User user = new User();
            user.setId(preferences.getInt(KEY_USER_ID, -1));
            user.setEmail(preferences.getString(KEY_USER_EMAIL, ""));
            user.setFullName(preferences.getString(KEY_USER_NAME, ""));
            return user;
        }
        return null;
    }
    
    // Clear user session (logout)
    public void clearUserSession() {
        editor.putBoolean(KEY_IS_LOGGED_IN, false);
        editor.putInt(KEY_USER_ID, -1);
        editor.putString(KEY_USER_EMAIL, "");
        editor.putString(KEY_USER_NAME, "");
        editor.putBoolean(KEY_REMEMBER_ME, false);
        editor.commit();
    }
    
    // Onboarding management
    public void setFirstTimeLaunch(boolean isFirstTime) {
        editor.putBoolean(KEY_FIRST_TIME, isFirstTime);
        editor.commit();
    }
    
    public boolean isFirstTimeLaunch() {
        return preferences.getBoolean(KEY_FIRST_TIME, true);
    }
}

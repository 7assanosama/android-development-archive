package com.the7otech.theplatform.code;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;

public class PrefMange {
    Context context;
    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;

    //SharedPreferences name
    private static final String PREF_NAME = "platformSettings";
    //keys
    private static final String LANGUAGE = "lang";
    private static final String DARK_MODE = "darkMode";

    @SuppressLint("CommitPrefEdits")
    public PrefMange(Context context) {
        this.context = context;
        // int 0 is for making the prefernce file private
        int MODE_PRIVATE = 0;
        sharedPreferences = context.getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }

    public void setLanguage(String value) {
        editor.putString(LANGUAGE, value);
        editor.commit();
    }

    public String getLanguage() {
        return sharedPreferences.getString(LANGUAGE, "en");
    }

    public void setDarkMode(String value) {
        editor.putString(DARK_MODE, value);
        editor.commit();
    }

    public String getDarkMode() {
        return sharedPreferences.getString(DARK_MODE, "default");
    }
}

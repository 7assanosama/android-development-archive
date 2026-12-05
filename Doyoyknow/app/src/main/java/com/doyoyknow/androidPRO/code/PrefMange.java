package com.doyoyknow.androidPRO.code;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;

public class PrefMange {
    Context context;
    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;

    //SharedPreferences name
    private static final String PREF_NAME = "doYouKnowSettings";
    //keys
    private static final String FIRST_OPEN = "firstOpen";
    private static final String LANG = "lang";

    @SuppressLint("CommitPrefEdits")
    public PrefMange(Context context) {
        this.context = context;
        // int 0 is for making the prefernce file private
        int MODE_PRIVATE = 0;
        sharedPreferences = context.getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }

    public void setFirstOpen(boolean value) {
        editor.putBoolean(FIRST_OPEN, value);
        editor.commit();
    }

    public boolean getFirstOpen() {
        return sharedPreferences.getBoolean(FIRST_OPEN, true);
    }

    public void setLang(String value) {
        editor.putString(LANG, value);
        editor.commit();
    }

    public String getLang() {
        return sharedPreferences.getString(LANG, "defaultLang");
    }
}

package com.hodan_lil_motaqueen.android.mangers;

import android.content.SharedPreferences;
import android.annotation.SuppressLint;
import android.content.Context;

public class SharedPreferencesManger {
    Context context;
    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;

    public static final String prefName = "hodan_lil_motaqueen_shared_preferences";
    //keys
    public static final String lang = "lang";
    public static final String showWelcomeScreen = "showWelcomeScreen";

    public SharedPreferencesManger(Context context) {
        this.context = context;
        // int 0 is for making the sharedPreferences file private
        int MODE_PRIVATE = 0;
        sharedPreferences = context.getSharedPreferences(prefName, MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }

    public void setLang(String value) {
        editor.putString(lang, value);
        editor.commit();
    }
    public String getLang() {
        return sharedPreferences.getString(lang, "ar");
    }

    public void setShowWelcomeScreen(String value) {
        editor.putString(showWelcomeScreen, value);
        editor.commit();
    }
    public String getShowWelcomeScreen() {
        return sharedPreferences.getString(showWelcomeScreen, "yes");
    }
}

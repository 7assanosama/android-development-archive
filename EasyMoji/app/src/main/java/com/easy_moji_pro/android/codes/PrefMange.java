package com.easy_moji_pro.android.codes;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;

public class PrefMange {
    Context context;
    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;

    //SharedPreferences name
    private static final String PREF_NAME = "easyMojiSettings";
    //keys
    private static final String FLOATING_BUTTON_SIZE = "fbs";
    private static final String FLOATING_BUTTON_RADIUS = "fbr";
    private static final String FLOATING_BUTTON_TRANSPARENCY = "fbt";
    private static final String FLOATING_BUTTON_BACKGROUND_COLOR = "fbbc";
    private static final String FLOATING_BUTTON_ICON_COLOR = "fbic";
    private static final String FLOATING_WINDOW_SIZE = "fws";
    private static final String FLOATING_WINDOW_RADIUS = "fwr";
    private static final String FLOATING_WINDOW_ELEV = "fwe";
    private static final String FLOATING_WINDOW_TRANSPARENCY = "fwt";
    private static final String FLOATING_WINDOW_BACKGROUND_COLOR = "fwbc";

    @SuppressLint("CommitPrefEdits")
    public PrefMange(Context context) {
        this.context = context;
        // int 0 is for making the prefernce file private
        int MODE_PRIVATE = 0;
        sharedPreferences = context.getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }

    public void setFloatingButtonSize(int value) {
        editor.putInt(FLOATING_BUTTON_SIZE, value);
        editor.commit();
    }

    public int getFloatingButtonSize() {
        return sharedPreferences.getInt(FLOATING_BUTTON_SIZE, 38);
    }

    public void setFloatingButtonRadius(int value) {
        editor.putInt(FLOATING_BUTTON_RADIUS, value);
        editor.commit();
    }

    public int getFloatingButtonRadius() {
        return sharedPreferences.getInt(FLOATING_BUTTON_RADIUS, 45);
    }

    public void setFloatingButtonTransparency(float value) {
        editor.putFloat(FLOATING_BUTTON_TRANSPARENCY, value);
        editor.commit();
    }

    public float getFloatingButtonTransparency() {
        return sharedPreferences.getFloat(FLOATING_BUTTON_TRANSPARENCY, 1);
    }

    public void setFloatingButtonBackgroundColor(String value) {
        editor.putString(FLOATING_BUTTON_BACKGROUND_COLOR, value);
        editor.commit();
    }

    public String getFloatingButtonBackgroundColor() {
        return sharedPreferences.getString(FLOATING_BUTTON_BACKGROUND_COLOR, "#ffffff");
    }

    public void setFloatingButtonIconColor(String value) {
        editor.putString(FLOATING_BUTTON_ICON_COLOR, value);
        editor.commit();
    }

    public String getFloatingButtonIconColor() {
        return sharedPreferences.getString(FLOATING_BUTTON_ICON_COLOR, "#000000");
    }

    public void setFloatingWindowSize(int value) {
        editor.putInt(FLOATING_WINDOW_SIZE, value);
        editor.commit();
    }

    public int getFloatingWindowSize() {
        return sharedPreferences.getInt(FLOATING_WINDOW_SIZE, 48);
    }

    public void setFloatingWindowRadius(int value) {
        editor.putInt(FLOATING_WINDOW_RADIUS, value);
        editor.commit();
    }

    public int getFloatingWindowRadius() {
        return sharedPreferences.getInt(FLOATING_WINDOW_RADIUS, 8);
    }

    public void setFloatingWindowElev(int value) {
        editor.putInt(FLOATING_WINDOW_ELEV, value);
        editor.commit();
    }

    public int getFloatingWindowElev() {
        return sharedPreferences.getInt(FLOATING_WINDOW_ELEV, 12);
    }

    public void setFloatingWindowTransparency(float value) {
        editor.putFloat(FLOATING_WINDOW_TRANSPARENCY, value);
        editor.commit();
    }

    public float getFloatingWindowTransparency() {
        return sharedPreferences.getFloat(FLOATING_WINDOW_TRANSPARENCY, 1);
    }

    public void setFloatingWindowBackgroundColor(String value) {
        editor.putString(FLOATING_WINDOW_BACKGROUND_COLOR, value);
        editor.commit();
    }

    public String getFloatingWindowBackgroundColor() {
        return sharedPreferences.getString(FLOATING_WINDOW_BACKGROUND_COLOR, "#000000");
    }
}

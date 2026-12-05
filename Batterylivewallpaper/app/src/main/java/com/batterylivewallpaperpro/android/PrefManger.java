package com.batterylivewallpaperpro.android;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;

public class PrefManger {
    Context context;
    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;

    //SharedPreferences name
    private static final String PREF_NAME = "batteryPercentageWallpaperSettings";
    //keys
    private static final String WALL_TYPE = "WT";
    private static final String BIO = "BIO";
    private static final String BATTERY_FONT_SIZE = "BFS";
    private static final String BIO_FONT_SIZE = "BIOFS";
    private static final String BATTERY_TEXT_STYLE = "BTS";
    private static final String BIO_TEXT_STYLE = "BIOTS";
    private static final String BACK_COLOR = "BC";
    private static final String BATTERY_TEXT_COLOR = "BTC";
    private static final String BATTERY_TEXT_MARGIN_TOP = "BTMT";
    private static final String BIO_TEXT_COLOR = "BIOTC";
    private static final String BIO_TEXT_MARGIN_TOP = "BIOTMT";
    private static final String FIRST_COLOR = "STC";
    private static final String BATTERY_FULL_DIALOG = "BFD";
    private static final String BATTERY_LOW_DIALOG = "BLD";
    private static final String BATTERY_OK_DIALOG = "BOD";
    private static final String OVERVIEW_DIALOG = "OD";
    private static final String POWER_CONNECTED_DIALOG = "PCD";
    private static final String POWER_DISCONNECTED_DIALOG = "PDD";
    private static final String BATTERY_ICON_MARGIN_TOP = "BIMT";
    private static final String BATTERY_ICON_SIZE = "BIS";


    @SuppressLint("CommitPrefEdits")
    public PrefManger(Context context) {
        this.context = context;
        // int 0 is for making the prefernce file private
        int MODE_PRIVATE = 0;
        sharedPreferences = context.getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }

    public void setWallType(String value) {
        editor.putString(WALL_TYPE, value);
        editor.commit();
    }

    public void setBio(String value) {
        editor.putString(BIO, value);
        editor.commit();
    }

    public void setBatteryFontSize(String value) {
        editor.putString(BATTERY_FONT_SIZE, value);
        editor.commit();
    }

    public void setBioFontSize(String value) {
        editor.putString(BIO_FONT_SIZE, value);
        editor.commit();
    }

    public void setBatteryTextStyle(String value) {
        editor.putString(BATTERY_TEXT_STYLE, value);
        editor.commit();
    }

    public void setBioTextStyle(String value) {
        editor.putString(BIO_TEXT_STYLE, value);
        editor.commit();
    }

    public void setBackColor(int value) {
        editor.putInt(BACK_COLOR, value);
        editor.commit();
    }

    public void setBatteryTextColor(int value) {
        editor.putInt(BATTERY_TEXT_COLOR, value);
        editor.commit();
    }

    public void setBioTextColor(int value) {
        editor.putInt(BIO_TEXT_COLOR, value);
        editor.commit();
    }

    public void setBatteryTextMarginTop(int value) {
        editor.putInt(BATTERY_TEXT_MARGIN_TOP, value);
        editor.commit();
    }

    public void setBioTextMarginTop(int value) {
        editor.putInt(BIO_TEXT_MARGIN_TOP, value);
        editor.commit();
    }

    public void setFirstColor(int value) {
        editor.putInt(FIRST_COLOR, value);
        editor.commit();
    }

    public void setBatteryFullDialog(boolean value) {
        editor.putBoolean(BATTERY_FULL_DIALOG, value);
        editor.commit();
    }

    public void setBatteryLowDialog(boolean value) {
        editor.putBoolean(BATTERY_LOW_DIALOG, value);
        editor.commit();
    }

    public void setBatteryOkDialog(boolean value) {
        editor.putBoolean(BATTERY_OK_DIALOG, value);
        editor.commit();
    }

    public void setOverviewDialog(boolean value) {
        editor.putBoolean(OVERVIEW_DIALOG, value);
        editor.commit();
    }

    public void setPowerConnectedDialog(boolean value) {
        editor.putBoolean(POWER_CONNECTED_DIALOG, value);
        editor.commit();
    }

    public void setPowerDisconnectedDialog(boolean value) {
        editor.putBoolean(POWER_DISCONNECTED_DIALOG, value);
        editor.commit();
    }

    public void setBatteryIconMarginTop(int value) {
        editor.putInt(BATTERY_ICON_MARGIN_TOP, value);
        editor.commit();
    }

    public void setBatteryIconSize(int value) {
        editor.putInt(BATTERY_ICON_SIZE, value);
        editor.commit();
    }

    public String getWallType() {
        return sharedPreferences.getString(WALL_TYPE, "gradientColor");
    }

    public String getBio() {
        return sharedPreferences.getString(BIO, "Battery percentage wallpaper");
    }

    public String getBatteryFontSize() {
        return sharedPreferences.getString(BATTERY_FONT_SIZE, "64");
    }

    public String getBioFontSize() {
        return sharedPreferences.getString(BIO_FONT_SIZE, "12");
    }

    public String getBatteryTextStyle() {
        return sharedPreferences.getString(BATTERY_TEXT_STYLE, "bold");
    }

    public String getBioTextStyle() {
        return sharedPreferences.getString(BIO_TEXT_STYLE, "normal");
    }

    public int getBackColor() {
        return sharedPreferences.getInt(BACK_COLOR, Color.BLACK);
    }

    public int getBatteryTextColor() {
        return sharedPreferences.getInt(BATTERY_TEXT_COLOR, Color.WHITE);
    }

    public int getBatteryTextMarginTop() {
        return sharedPreferences.getInt(BATTERY_TEXT_MARGIN_TOP, 50);
    }

    public int getBioTextColor() {
        return sharedPreferences.getInt(BIO_TEXT_COLOR, Color.WHITE);
    }

    public int getBioTextMarginTop() {
        return sharedPreferences.getInt(BIO_TEXT_MARGIN_TOP, 60);
    }

    public int getFirstColor() {
        return sharedPreferences.getInt(FIRST_COLOR, Color.parseColor("#00C853"));
    }

    public boolean getBatteryFullDialog() {
        return sharedPreferences.getBoolean(BATTERY_FULL_DIALOG, true);
    }

    public boolean getBatteryLowDialog() {
        return sharedPreferences.getBoolean(BATTERY_LOW_DIALOG, true);
    }

    public boolean getBatteryOkDialog() {
        return sharedPreferences.getBoolean(BATTERY_OK_DIALOG, true);
    }

    public boolean getOverviewDialog() {
        return sharedPreferences.getBoolean(OVERVIEW_DIALOG, true);
    }

    public boolean getPowerConnectedDialog() {
        return sharedPreferences.getBoolean(POWER_CONNECTED_DIALOG, true);
    }

    public boolean getPowerDisconnectedDialog() {
        return sharedPreferences.getBoolean(POWER_DISCONNECTED_DIALOG, true);
    }

    public int getBatteryIconMarginTop() {
        return sharedPreferences.getInt(BATTERY_ICON_MARGIN_TOP, 30);
    }

    public int getBatteryIconSize() {
        return sharedPreferences.getInt(BATTERY_ICON_SIZE, 25);
    }

}

package com.batterylivewallpaperpro.android;

import android.annotation.SuppressLint;
import android.app.WallpaperManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.os.BatteryManager;
import android.os.Build;
import android.util.Log;

public class BatteryReceiver extends BroadcastReceiver {
    Context context;
    PrefManger prefManger;
    WallpaperManager myWallpaperManager;
    ServiceInterface serviceInterface;

    public BatteryReceiver() {
    }

    public BatteryReceiver(ServiceInterface serviceInterface) {
        this.serviceInterface = serviceInterface;
    }

    int batteryPercentage = 0;

    @Override
    public void onReceive(Context context, Intent intent) {
        this.context = context;
        prefManger = new PrefManger(context);

        myWallpaperManager = WallpaperManager.getInstance(context);
        new SetWall().execute();

        // other func
        if (intent.getAction().equals(Intent.ACTION_BATTERY_OKAY) && prefManger.getBatteryOkDialog())
            batteryOk();
        if (intent.getAction().equals(Intent.ACTION_BATTERY_LOW) && prefManger.getBatteryLowDialog())
            batteryLow();
        if (intent.getAction().equals(Intent.ACTION_SCREEN_ON) && prefManger.getOverviewDialog())
            screenOn();
        if (intent.getAction().equals(Intent.ACTION_POWER_CONNECTED) && prefManger.getPowerConnectedDialog())
            PowerConnected();
        if (intent.getAction().equals(Intent.ACTION_POWER_DISCONNECTED) && prefManger.getPowerDisconnectedDialog() && getBatteryPercentage() != 100)
            PowerDisConnected();
    }

    int getBatteryPercentage() {
        BatteryManager bm = (BatteryManager) context.getSystemService(Context.BATTERY_SERVICE);
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
            return bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY);
        } else {
            IntentFilter intentFilter = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
            Intent batteryStatus = context.registerReceiver(null, intentFilter);
            int level = batteryStatus != null ? batteryStatus.getIntExtra(BatteryManager.EXTRA_LEVEL, -1) : 0;
            int s = batteryStatus != null ? batteryStatus.getIntExtra(BatteryManager.EXTRA_SCALE, -1) : 0;
            double batteryPct = level / s;
            return (int) (batteryPct * 100);
        }
    }

    void batteryFull() {
        if (serviceInterface != null) serviceInterface.showBatteryFull();
    }

    void batteryOk() {
        if (serviceInterface != null) serviceInterface.showBatteryOk();
    }

    void batteryLow() {
        if (serviceInterface != null) serviceInterface.showBatteryLow();
    }

    void screenOn() {
        if (serviceInterface != null) serviceInterface.showScreenOn();
    }

    void PowerConnected() {
        if (serviceInterface != null) serviceInterface.showPowerConnected();
    }

    void PowerDisConnected() {
        if (serviceInterface != null) serviceInterface.showPowerDisConnected();
    }

    @SuppressLint("StaticFieldLeak")
    public final class SetWall extends AsyncTask<Void, Void, Void> {
        Bitmap b;

        @SuppressWarnings("IntegerDivisionInFloatingPointContext")
        @Override
        protected Void doInBackground(Void... voids) {
            try {
                if (batteryPercentage != getBatteryPercentage()) {
                    batteryPercentage = getBatteryPercentage();
                    b = new Functions(context, batteryPercentage).getWallBitmap();
                    if (batteryPercentage == 100 && prefManger.getBatteryOkDialog()) {
                        batteryFull();
                    }
                }
            } catch (Exception ignored) {
                Log.d("osos", "doInBackground: " + ignored.getMessage());
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            try {
                if (b != null) if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N)
                    myWallpaperManager.setBitmap(b, null, true, WallpaperManager.FLAG_SYSTEM);
                else myWallpaperManager.setBitmap(b);
            } catch (Exception ignored) {
                Log.d("osos", "doInBackground: " + ignored.getMessage());
            }
        }
    }
}
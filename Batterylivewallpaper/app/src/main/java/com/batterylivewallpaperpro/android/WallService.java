package com.batterylivewallpaperpro.android;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.PixelFormat;
import android.os.BatteryManager;
import android.os.Build;
import android.os.IBinder;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;

public class WallService extends Service implements ServiceInterface {
    public static final String CHANNEL_ID = "ForegroundServiceChannel";

    PrefManger pref;
    WindowManager mWindowManager;
    View mFloatingView;
    BatteryReceiver receiver;
    int LAYOUT_TYPE;

    public WallService() {
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @SuppressLint("ClickableViewAccessibility")
    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        try {
            pref = new PrefManger(this);

            createNotificationChannel();

            PendingIntent pendingIntent;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                pendingIntent = PendingIntent.getActivity(this, 0, new Intent(this, getClass()).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP), PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_MUTABLE);
            } else {
                pendingIntent = PendingIntent.getActivity(this, 0, new Intent(this, getClass()).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP), PendingIntent.FLAG_UPDATE_CURRENT);
            }

            Notification notification = new NotificationCompat.Builder(this, CHANNEL_ID).setContentTitle(getString(R.string.app_name)).setContentText(getString(R.string.notif_desc)).setSmallIcon(R.mipmap.ic_launcher).setContentIntent(pendingIntent).build();

            startForeground(1, notification);

            mFloatingView = LayoutInflater.from(this).inflate(R.layout.floating_window, null);

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
                LAYOUT_TYPE = WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY;
            else LAYOUT_TYPE = WindowManager.LayoutParams.TYPE_TOAST;

            final WindowManager.LayoutParams params = new WindowManager.LayoutParams(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT, LAYOUT_TYPE, WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE, PixelFormat.TRANSLUCENT);
            params.gravity = Gravity.CENTER;
            params.x = 0;
            params.y = 0;

            //getting windows services and adding the floating view to it
            mWindowManager = (WindowManager) getSystemService(WINDOW_SERVICE);
            mWindowManager.addView(mFloatingView, params);


            receiver = new BatteryReceiver(this);
            registerReceiver(receiver, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
            registerReceiver(receiver, new IntentFilter(Intent.ACTION_BATTERY_OKAY));
            registerReceiver(receiver, new IntentFilter(Intent.ACTION_BATTERY_LOW));
            registerReceiver(receiver, new IntentFilter(Intent.ACTION_SCREEN_ON));
            registerReceiver(receiver, new IntentFilter(Intent.ACTION_POWER_CONNECTED));
            registerReceiver(receiver, new IntentFilter(Intent.ACTION_POWER_DISCONNECTED));
        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
        }
        return START_STICKY;
    }

    @Override
    public void onCreate() {
        super.onCreate();
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel serviceChannel = new NotificationChannel(CHANNEL_ID, "Foreground Service Channel", NotificationManager.IMPORTANCE_DEFAULT);
            NotificationManager manager = getSystemService(NotificationManager.class);
            manager.createNotificationChannel(serviceChannel);
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (mFloatingView != null) mWindowManager.removeView(mFloatingView);
        unregisterReceiver(receiver);
    }

    @Override
    public void showBatteryFull() {
        hideAll();
        LinearLayout layout = mFloatingView.findViewById(R.id.batteryFull);
        layout.setVisibility(View.VISIBLE);
        layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mFloatingView.setVisibility(View.GONE);
            }
        });
    }

    @Override
    public void showBatteryOk() {
        hideAll();
        LinearLayout layout = mFloatingView.findViewById(R.id.batteryOk);
        layout.setVisibility(View.VISIBLE);
        layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mFloatingView.setVisibility(View.GONE);
            }
        });
    }

    @Override
    public void showBatteryLow() {
        hideAll();
        LinearLayout layout = mFloatingView.findViewById(R.id.batteryLow);
        layout.setVisibility(View.VISIBLE);
        layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mFloatingView.setVisibility(View.GONE);
            }
        });
    }

    @Override
    public void showScreenOn() {
        hideAll();
        int perc, health;
        float temp, voltage;
        BatteryManager bm = (BatteryManager) getSystemService(Context.BATTERY_SERVICE);
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
            perc = bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY);
        } else {
            IntentFilter intentFilter = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
            Intent batteryStatus = registerReceiver(null, intentFilter);
            int level = batteryStatus != null ? batteryStatus.getIntExtra(BatteryManager.EXTRA_LEVEL, -1) : 0;
            int s = batteryStatus != null ? batteryStatus.getIntExtra(BatteryManager.EXTRA_SCALE, -1) : 0;
            double batteryPct = level / s;
            perc = (int) (batteryPct * 100);
        }
        IntentFilter intentFilter = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
        Intent batteryStatus = registerReceiver(null, intentFilter);
        if (batteryStatus != null) {
            temp = batteryStatus.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, 0);
            voltage = batteryStatus.getIntExtra(BatteryManager.EXTRA_VOLTAGE, 0);
            health = batteryStatus.getIntExtra(BatteryManager.EXTRA_HEALTH, BatteryManager.BATTERY_HEALTH_UNKNOWN);
        } else {
            temp = 0;
            voltage = 0;
            health = BatteryManager.BATTERY_HEALTH_UNKNOWN;
        }
        TextView percTv, tempTv, voltageTv, healthTv;
        percTv = mFloatingView.findViewById(R.id.perc);
        tempTv = mFloatingView.findViewById(R.id.temp);
        voltageTv = mFloatingView.findViewById(R.id.voltage);
        healthTv = mFloatingView.findViewById(R.id.health);
        percTv.setText(perc + "%");
        tempTv.setText((temp / 10) + Character.toString((char) 176) + "C");
        voltageTv.setText((voltage / 1000) + getString(R.string.volt));
        switch (health) {
            case BatteryManager.BATTERY_HEALTH_GOOD:
                healthTv.setText(R.string.battery_good);
                break;
            case BatteryManager.BATTERY_HEALTH_DEAD:
                healthTv.setText(R.string.battery_dead);
                break;
            case BatteryManager.BATTERY_HEALTH_COLD:
                healthTv.setText(R.string.battery_cold);
                break;
            case BatteryManager.BATTERY_HEALTH_OVER_VOLTAGE:
                healthTv.setText(R.string.batteryovervoltage);
                break;
            case BatteryManager.BATTERY_HEALTH_OVERHEAT:
                healthTv.setText(R.string.batteryoverheat);
                break;
            default:
                healthTv.setText(R.string.battery_health_unknown);
                break;
        }
        LinearLayout layout = mFloatingView.findViewById(R.id.screenOn);
        layout.setVisibility(View.VISIBLE);
        layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mFloatingView.setVisibility(View.GONE);
            }
        });
    }

    @Override
    public void showPowerConnected() {
        hideAll();
        LinearLayout layout = mFloatingView.findViewById(R.id.batteryCharging);
        layout.setVisibility(View.VISIBLE);
        layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mFloatingView.setVisibility(View.GONE);
            }
        });
    }

    @Override
    public void showPowerDisConnected() {
        hideAll();
        LinearLayout layout = mFloatingView.findViewById(R.id.batteryDischarging);
        layout.setVisibility(View.VISIBLE);
        layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mFloatingView.setVisibility(View.GONE);
            }
        });
    }

    void hideAll() {
        mFloatingView.findViewById(R.id.batteryFull).setVisibility(View.GONE);
        mFloatingView.findViewById(R.id.batteryOk).setVisibility(View.GONE);
        mFloatingView.findViewById(R.id.batteryLow).setVisibility(View.GONE);
        mFloatingView.findViewById(R.id.screenOn).setVisibility(View.GONE);
        mFloatingView.findViewById(R.id.batteryCharging).setVisibility(View.GONE);
        mFloatingView.findViewById(R.id.batteryDischarging).setVisibility(View.GONE);
        mFloatingView.setVisibility(View.VISIBLE);
    }
}
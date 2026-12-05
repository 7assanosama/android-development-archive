package com.os.autoclicks;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.os.Build;
import android.os.IBinder;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;

import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;

import java.io.File;
import java.io.FileWriter;

public class FloatingService extends Service {
    public static final String CHANNEL_ID = "ForegroundServiceChannel";

    private WindowManager mWindowManager;
    private View mFloatingView;
    private View scope_window;
    private int LAYOUT_TYPE;

    private int xDelta;
    private int yDelta;

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @SuppressLint("ClickableViewAccessibility")
    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {

        createNotificationChannel();

        PendingIntent pendingIntent;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            pendingIntent = PendingIntent.getActivity(this, 0, new Intent(this, getClass()).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP), PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_MUTABLE);
        } else {
            pendingIntent = PendingIntent.getActivity(this, 0, new Intent(this, getClass()).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP), PendingIntent.FLAG_UPDATE_CURRENT);
        }

        Notification notification = new NotificationCompat.Builder(this, CHANNEL_ID).setContentTitle(getString(R.string.app_name)).setContentText("الخدمه تعمل").setSmallIcon(R.drawable.ic_icon).setContentIntent(pendingIntent).build();

        startForeground(1, notification);

        // View
        mFloatingView = LayoutInflater.from(this).inflate(R.layout.floating_window, null);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
            LAYOUT_TYPE = WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY;
        else LAYOUT_TYPE = WindowManager.LayoutParams.TYPE_TOAST;

        WindowManager.LayoutParams params = new WindowManager.LayoutParams(WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT, LAYOUT_TYPE, WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE, PixelFormat.TRANSLUCENT);
        params.gravity = Gravity.START;
        params.x = 0;
        params.y = 0;

        //getting windows services and adding the floating view to it
        mWindowManager = (WindowManager) getSystemService(WINDOW_SERVICE);
        mWindowManager.addView(mFloatingView, params);

        mFloatingView.findViewById(R.id.showScope).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mFloatingView.setVisibility(View.GONE);
                // View
                scope_window = LayoutInflater.from(FloatingService.this).inflate(R.layout.scope_window, null);
                WindowManager.LayoutParams params2 = new WindowManager.LayoutParams(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.MATCH_PARENT, LAYOUT_TYPE, WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE, PixelFormat.TRANSLUCENT);
                params2.gravity = Gravity.START;
                params2.x = 0;
                params2.y = 0;
                //getting windows services and adding the floating view to it
                mWindowManager = (WindowManager) getSystemService(WINDOW_SERVICE);
                mWindowManager.addView(scope_window, params2);
                scope_window.findViewById(R.id.s1).setOnTouchListener(onTouchListener());
                scope_window.findViewById(R.id.s2).setOnTouchListener(onTouchListener());
                scope_window.findViewById(R.id.s3).setOnTouchListener(onTouchListener());
                scope_window.findViewById(R.id.s4).setOnTouchListener(onTouchListener());
                scope_window.findViewById(R.id.s5).setOnTouchListener(onTouchListener());
                scope_window.findViewById(R.id.s6).setOnTouchListener(onTouchListener());
                scope_window.findViewById(R.id.s7).setOnTouchListener(onTouchListener());
                scope_window.findViewById(R.id.s8).setOnTouchListener(onTouchListener());
                scope_window.findViewById(R.id.s9).setOnTouchListener(onTouchListener());
                scope_window.findViewById(R.id.s10).setOnTouchListener(onTouchListener());
                scope_window.findViewById(R.id.done).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        try {
                            try {
                                if (!getFilesDir().exists()) {
                                    getFilesDir().mkdirs();
                                }
                                File f = new File(getFilesDir(), "pos.txt");
                                FileWriter writer = new FileWriter(f);
                                int titleBarHeight = getStatusBarHeight();
                                for (int i = 1; i < 11; i++) {
                                    float centerXOfImageOnScreen, centerYOfImageOnScreen;
                                    switch (i) {
                                        case 1:
                                            centerXOfImageOnScreen = scope_window.findViewById(R.id.s1).getX() + scope_window.findViewById(R.id.s1).getWidth() / 2;
                                            centerYOfImageOnScreen = scope_window.findViewById(R.id.s1).getY() + scope_window.findViewById(R.id.s1).getHeight() / 2 + titleBarHeight;
                                            writer.append("(" + centerXOfImageOnScreen + "," + centerYOfImageOnScreen + ")");
                                            break;
                                        case 2:
                                            centerXOfImageOnScreen = scope_window.findViewById(R.id.s2).getX() + scope_window.findViewById(R.id.s2).getWidth() / 2;
                                            centerYOfImageOnScreen = scope_window.findViewById(R.id.s2).getY() + scope_window.findViewById(R.id.s2).getHeight() / 2 + titleBarHeight;
                                            writer.append("\n(" + centerXOfImageOnScreen + "," + centerYOfImageOnScreen + ")");
                                            break;
                                        case 3:
                                            centerXOfImageOnScreen = scope_window.findViewById(R.id.s3).getX() + scope_window.findViewById(R.id.s3).getWidth() / 2;
                                            centerYOfImageOnScreen = scope_window.findViewById(R.id.s3).getY() + scope_window.findViewById(R.id.s3).getHeight() / 2 + titleBarHeight;
                                            writer.append("\n(" + centerXOfImageOnScreen + "," + centerYOfImageOnScreen + ")");
                                            break;
                                        case 4:
                                            centerXOfImageOnScreen = scope_window.findViewById(R.id.s4).getX() + scope_window.findViewById(R.id.s4).getWidth() / 2;
                                            centerYOfImageOnScreen = scope_window.findViewById(R.id.s4).getY() + scope_window.findViewById(R.id.s4).getHeight() / 2 + titleBarHeight;
                                            writer.append("\n(" + centerXOfImageOnScreen + "," + centerYOfImageOnScreen + ")");
                                            break;
                                        case 5:
                                            centerXOfImageOnScreen = scope_window.findViewById(R.id.s5).getX() + scope_window.findViewById(R.id.s5).getWidth() / 2;
                                            centerYOfImageOnScreen = scope_window.findViewById(R.id.s5).getY() + scope_window.findViewById(R.id.s5).getHeight() / 2 + titleBarHeight;
                                            writer.append("\n(" + centerXOfImageOnScreen + "," + centerYOfImageOnScreen + ")");
                                            break;
                                        case 6:
                                            centerXOfImageOnScreen = scope_window.findViewById(R.id.s6).getX() + scope_window.findViewById(R.id.s6).getWidth() / 2;
                                            centerYOfImageOnScreen = scope_window.findViewById(R.id.s6).getY() + scope_window.findViewById(R.id.s6).getHeight() / 2 + titleBarHeight;
                                            writer.append("\n(" + centerXOfImageOnScreen + "," + centerYOfImageOnScreen + ")");
                                            break;
                                        case 7:
                                            centerXOfImageOnScreen = scope_window.findViewById(R.id.s7).getX() + scope_window.findViewById(R.id.s7).getWidth() / 2;
                                            centerYOfImageOnScreen = scope_window.findViewById(R.id.s7).getY() + scope_window.findViewById(R.id.s7).getHeight() / 2 + titleBarHeight;
                                            writer.append("\n(" + centerXOfImageOnScreen + "," + centerYOfImageOnScreen + ")");
                                            break;
                                        case 8:
                                            centerXOfImageOnScreen = scope_window.findViewById(R.id.s8).getX() + scope_window.findViewById(R.id.s8).getWidth() / 2;
                                            centerYOfImageOnScreen = scope_window.findViewById(R.id.s8).getY() + scope_window.findViewById(R.id.s8).getHeight() / 2 + titleBarHeight;
                                            writer.append("\n(" + centerXOfImageOnScreen + "," + centerYOfImageOnScreen + ")");
                                            break;
                                        case 9:
                                            centerXOfImageOnScreen = scope_window.findViewById(R.id.s9).getX() + scope_window.findViewById(R.id.s9).getWidth() / 2;
                                            centerYOfImageOnScreen = scope_window.findViewById(R.id.s9).getY() + scope_window.findViewById(R.id.s9).getHeight() / 2 + titleBarHeight;
                                            writer.append("\n(" + centerXOfImageOnScreen + "," + centerYOfImageOnScreen + ")");
                                            break;
                                        case 10:
                                            centerXOfImageOnScreen = scope_window.findViewById(R.id.s10).getX() + scope_window.findViewById(R.id.s10).getWidth() / 2;
                                            centerYOfImageOnScreen = scope_window.findViewById(R.id.s10).getY() + scope_window.findViewById(R.id.s10).getHeight() / 2 + titleBarHeight;
                                            writer.append("\n(" + centerXOfImageOnScreen + "," + centerYOfImageOnScreen + ")");
                                            break;
                                    }
                                }
                                writer.flush();
                                writer.close();
                            } catch (Exception ignored) {
                            }
                            mWindowManager.removeView(scope_window);
                            mFloatingView.setVisibility(View.VISIBLE);
                        } catch (Throwable e) {
                            // Several error may come out with file handling or DOM
                            e.printStackTrace();
                        }
                    }
                });
            }
        });
        mFloatingView.findViewById(R.id.settings).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent dialogIntent = new Intent(getApplicationContext(), SplashActivity.class);
                dialogIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(dialogIntent);
            }
        });
        mFloatingView.findViewById(R.id.move).setOnTouchListener(new View.OnTouchListener() {
            private int initialX;
            private int initialY;
            private float initialTouchX;
            private float initialTouchY;

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        initialX = params.x;
                        initialY = params.y;
                        initialTouchX = event.getRawX();
                        initialTouchY = event.getRawY();
                        return true;
                    case MotionEvent.ACTION_MOVE:
                        params.x = initialX + (int) (event.getRawX() - initialTouchX);
                        params.y = initialY + (int) (event.getRawY() - initialTouchY);
                        mWindowManager.updateViewLayout(mFloatingView, params);
                        return true;
                }
                return false;
            }
        });

        return START_STICKY;
    }

    public int getStatusBarHeight() {
        int result = 0;
        int resourceId = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (resourceId > 0) {
            result = getResources().getDimensionPixelSize(resourceId);
        }
        return result;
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
    }

    View.OnTouchListener onTouchListener() {
        return new View.OnTouchListener() {

            @SuppressLint("ClickableViewAccessibility")
            @Override
            public boolean onTouch(View view, MotionEvent event) {

                final int x = (int) event.getRawX();
                final int y = (int) event.getRawY();

                switch (event.getAction() & MotionEvent.ACTION_MASK) {

                    case MotionEvent.ACTION_DOWN:
                        RelativeLayout.LayoutParams lParams = (RelativeLayout.LayoutParams) view.getLayoutParams();

                        xDelta = x - lParams.leftMargin;
                        yDelta = y - lParams.topMargin;
                        break;

                    case MotionEvent.ACTION_MOVE:
                        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
                        layoutParams.leftMargin = x - xDelta;
                        layoutParams.topMargin = y - yDelta;
                        layoutParams.rightMargin = 0;
                        layoutParams.bottomMargin = 0;
                        view.setLayoutParams(layoutParams);
                        break;
                }

                scope_window.invalidate();
                return true;
            }
        };
    }
}
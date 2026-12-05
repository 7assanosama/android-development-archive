package com.batterylivewallpaperpro.android;

import android.app.ActivityManager;
import android.app.Dialog;
import android.app.WallpaperManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.switchmaterial.SwitchMaterial;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final int CODE_DRAW_OVER_OTHER_APP_PERMISSION = 2084;
    PrefManger prefManger;
    CardView customize, checkBattery, settings, getPng;
    SwitchMaterial setWall;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (!verifyInstallerId(this)) {
            Dialog dialog = new Dialog(this, R.style.WideDialog);
            dialog.setContentView(R.layout.not_instaled_from_google);
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
            dialog.setCancelable(false);
            dialog.findViewById(R.id.store).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    final String appPackageName = getPackageName();
                    try {
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=" + appPackageName)));
                    } catch (android.content.ActivityNotFoundException e) {
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=" + appPackageName)));
                    }
                }
            });
            dialog.show();
        }

        DrawerLayout drawerLayout = findViewById(R.id.drawer_layout);
        findViewById(R.id.drawer).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                drawerLayout.openDrawer(GravityCompat.START);
            }
        });

        prefManger = new PrefManger(this);

        setWall = findViewById(R.id.setWall);
        setWall.setChecked(isMyServiceRunning(WallService.class));
        setWall.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && !Settings.canDrawOverlays(MainActivity.this)) {
                        Intent intent = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:" + getPackageName()));
                        startActivityForResult(intent, CODE_DRAW_OVER_OTHER_APP_PERMISSION);
                    } else {
                        ContextCompat.startForegroundService(MainActivity.this, new Intent(MainActivity.this, WallService.class));
                    }
                } else {
                    WallpaperManager myWallpaperManager = WallpaperManager.getInstance(getApplicationContext());
                    try {
                        myWallpaperManager.setBitmap(Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888));
                    } catch (IOException ignored) {
                    }
                    if (isMyServiceRunning(WallService.class))
                        stopService(new Intent(MainActivity.this, WallService.class));
                    Toast.makeText(MainActivity.this, getString(R.string.done), Toast.LENGTH_SHORT).show();
                }
            }
        });

        {
            int perc;
            float temp, voltage;
            BatteryManager bm = (BatteryManager) getSystemService(Context.BATTERY_SERVICE);
            perc = bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY);
            IntentFilter intentFilter = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
            Intent batteryStatus = registerReceiver(null, intentFilter);
            if (batteryStatus != null) {
                temp = batteryStatus.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, 0);
                voltage = batteryStatus.getIntExtra(BatteryManager.EXTRA_VOLTAGE, 0);
            } else {
                temp = 0;
                voltage = 0;
            }
            TextView percTv, tempTv, voltageTv;
            percTv = findViewById(R.id.mperc);
            tempTv = findViewById(R.id.mtemp);
            voltageTv = findViewById(R.id.mvoltage);
            percTv.setText(perc + "%");
            tempTv.setText((temp / 10) + Character.toString((char) 176) + "C");
            voltageTv.setText((voltage / 1000) + getString(R.string.volt));
        }

        customize = findViewById(R.id.customizeWall);
        customize.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, CustomizeActivity.class));
            }
        });

        checkBattery = findViewById(R.id.checkBattery);
        checkBattery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Dialog dialog = new Dialog(MainActivity.this, R.style.WideDialog);
                dialog.setContentView(R.layout.check_battery);
                dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
                ImageView iv = dialog.findViewById(R.id.batteryHealthIcon);
                TextView tv = dialog.findViewById(R.id.batteryHealthText);
                IntentFilter intentFilter = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
                Intent batteryStatus = registerReceiver(null, intentFilter);
                int health;
                if (batteryStatus != null) {
                    health = batteryStatus.getIntExtra(BatteryManager.EXTRA_HEALTH, BatteryManager.BATTERY_HEALTH_UNKNOWN);
                } else {
                    health = BatteryManager.BATTERY_HEALTH_UNKNOWN;
                }
                switch (health) {
                    case BatteryManager.BATTERY_HEALTH_GOOD:
                        iv.setImageResource(R.drawable.ic_battery_good);
                        tv.setText(R.string.battery_good);
                        break;
                    case BatteryManager.BATTERY_HEALTH_DEAD:
                        iv.setImageResource(R.drawable.ic_battery_alert);
                        tv.setText(R.string.battery_dead);
                        break;
                    case BatteryManager.BATTERY_HEALTH_COLD:
                        iv.setImageResource(R.drawable.ic_battery_cold);
                        tv.setText(R.string.battery_cold);
                        break;
                    case BatteryManager.BATTERY_HEALTH_OVER_VOLTAGE:
                        iv.setImageResource(R.drawable.ic_battery_alert);
                        tv.setText(R.string.batteryovervoltage);
                        break;
                    case BatteryManager.BATTERY_HEALTH_OVERHEAT:
                        iv.setImageResource(R.drawable.ic_battery_overheat);
                        tv.setText(R.string.batteryoverheat);
                        break;
                    default:
                        iv.setImageResource(R.drawable.ic_battery_unknown);
                        tv.setText(R.string.battery_health_unknown);
                        break;
                }
                dialog.show();
            }
        });

        settings = findViewById(R.id.settings);
        settings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Dialog dialog = new Dialog(MainActivity.this, R.style.WideDialog);
                dialog.setContentView(R.layout.settings_dialog);
                dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
                SwitchMaterial batteryFullS = dialog.findViewById(R.id.batFullS), batLowS = dialog.findViewById(R.id.batLowS), batOkS = dialog.findViewById(R.id.batOkS), batOverS = dialog.findViewById(R.id.batOverS), powerConnectedS = dialog.findViewById(R.id.powerConnectedS), powerDisconnectedS = dialog.findViewById(R.id.powerDisconnectedS);
                batteryFullS.setChecked(prefManger.getBatteryFullDialog());
                batteryFullS.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                        prefManger.setBatteryFullDialog(isChecked);
                    }
                });
                batLowS.setChecked(prefManger.getBatteryLowDialog());
                batLowS.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                        prefManger.setBatteryLowDialog(isChecked);
                    }
                });
                batOkS.setChecked(prefManger.getBatteryOkDialog());
                batOkS.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                        prefManger.setBatteryOkDialog(isChecked);
                    }
                });
                batOverS.setChecked(prefManger.getOverviewDialog());
                batOverS.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                        prefManger.setOverviewDialog(isChecked);
                    }
                });
                powerConnectedS.setChecked(prefManger.getPowerConnectedDialog());
                powerConnectedS.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                        prefManger.setPowerConnectedDialog(isChecked);
                    }
                });
                powerDisconnectedS.setChecked(prefManger.getPowerDisconnectedDialog());
                powerDisconnectedS.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                        prefManger.setPowerDisconnectedDialog(isChecked);
                    }
                });
                dialog.show();
            }
        });

        getPng = findViewById(R.id.getPng);
        getPng.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Dialog dialog = new Dialog(MainActivity.this, R.style.WideDialog);
                dialog.setContentView(R.layout.get_png_dialog);
                dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
                dialog.findViewById(R.id.stickpng).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.stickpng.com")));
                    }
                });
                dialog.findViewById(R.id.pngtree).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.pngtree.com")));
                    }
                });
                dialog.findViewById(R.id.pngimg).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.pngimg.com")));
                    }
                });
                dialog.show();
            }
        });
    }

    boolean verifyInstallerId(Context context) {
        // A list with valid installers package name
        List<String> validInstallers = new ArrayList<>(Arrays.asList("com.android.vending", "com.google.android.feedback"));

        // The package name of the app that has installed your app
        final String installer = context.getPackageManager().getInstallerPackageName(context.getPackageName());

        // true if your app has been downloaded from Play Store
        return installer != null && validInstallers.contains(installer);
    }

    private boolean isMyServiceRunning(Class<?> serviceClass) {
        ActivityManager manager = (ActivityManager) getSystemService(Context.ACTIVITY_SERVICE);
        for (ActivityManager.RunningServiceInfo service : manager.getRunningServices(Integer.MAX_VALUE)) {
            if (serviceClass.getName().equals(service.service.getClassName())) {
                return true;
            }
        }
        return false;
    }

    public void rate() {
        final String appPackageName = getPackageName();
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=" + appPackageName)));
        } catch (android.content.ActivityNotFoundException e) {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=" + appPackageName)));
        }
    }

    public void myApps() {
        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/dev?id=8448260368742725932")));
    }

    public void shareApp() {
        final String appPackageName = getPackageName();
        try {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, "https://play.google.com/store/apps/details?id=" + appPackageName);
            startActivity(Intent.createChooser(shareIntent, getString(R.string.chose_any_app)));
        } catch (Exception ignored) {
        }
    }

    public void support() {
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.facebook.com/groups/7assanosama")));
        } catch (Exception e) {
            Toast.makeText(MainActivity.this, e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.rateApp) {
            rate();
        } else if (id == R.id.shareApp) {
            shareApp();
        } else if (id == R.id.support) {
            support();
        } else if (id == R.id.web) {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://elqaiser.blogspot.com")));
        } else if (id == R.id.moreApps) {
            myApps();
        }
        return super.onOptionsItemSelected(item);
    }
}

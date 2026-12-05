package com.easy_moji_pro.android;

import android.app.ActivityManager;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.easy_moji_pro.android.Activityes.JapanesEmojiActivity;
import com.easy_moji_pro.android.Activityes.JapaneseEmojiToPNGActivity;
import com.easy_moji_pro.android.Activityes.SettingsActivity;
import com.easy_moji_pro.android.Activityes.StickersActivity;
import com.easy_moji_pro.android.Activityes.TextEmojiActivity;
import com.easy_moji_pro.android.Activityes.TextFormsActivity;
import com.easy_moji_pro.android.Activityes.TextSymbolsActivity;
import com.easy_moji_pro.android.Activityes.ZaghrafaActivity;
import com.easy_moji_pro.android.Service.FloatingService;
import com.google.android.material.switchmaterial.SwitchMaterial;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private static final int CODE_DRAW_OVER_OTHER_APP_PERMISSION = 2084;

    Button textEmoji, japanesEmoji, textSymbols, textForms;
    CardView zaghrafa, japaneseEmojiToPNG, stickers;

    SwitchMaterial floating;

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

        //findViewById && OnClickListener
        {
            floating = findViewById(R.id.floating);
            textEmoji = findViewById(R.id.textEmoji);
            japanesEmoji = findViewById(R.id.japanesEmoji);
            stickers = findViewById(R.id.stickers);
            textSymbols = findViewById(R.id.textSymbols);
            textForms = findViewById(R.id.textForms);
            zaghrafa = findViewById(R.id.zaghrafa);
            japaneseEmojiToPNG = findViewById(R.id.japaneseEmojiToPNG);

            floating.setChecked(isMyServiceRunning(FloatingService.class));
            floating.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    if (isChecked)
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && !Settings.canDrawOverlays(MainActivity.this)) {
                            Intent intent = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:" + getPackageName()));
                            startActivityForResult(intent, CODE_DRAW_OVER_OTHER_APP_PERMISSION);
                        } else initializeView();
                    else if (isMyServiceRunning(FloatingService.class))
                        stopService(new Intent(MainActivity.this, FloatingService.class));
                }
            });
            //Buttons
            textEmoji.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MainActivity.this, TextEmojiActivity.class);
                    startActivity(intent);
                }
            });
            japanesEmoji.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MainActivity.this, JapanesEmojiActivity.class);
                    startActivity(intent);
                }
            });
            textSymbols.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MainActivity.this, TextSymbolsActivity.class);
                    startActivity(intent);
                }
            });
            textForms.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MainActivity.this, TextFormsActivity.class);
                    startActivity(intent);
                }
            });
            zaghrafa.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MainActivity.this, ZaghrafaActivity.class);
                    startActivity(intent);
                }
            });
            japaneseEmojiToPNG.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MainActivity.this, JapaneseEmojiToPNGActivity.class);
                    startActivity(intent);
                }
            });
            stickers.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MainActivity.this, StickersActivity.class);
                    startActivity(intent);
                }
            });
        }
    }

    boolean verifyInstallerId(Context context) {
        // A list with valid installers package name
        List<String> validInstallers = new ArrayList<>(Arrays.asList("com.android.vending", "com.google.android.feedback"));

        // The package name of the app that has installed your app
        final String installer = context.getPackageManager().getInstallerPackageName(context.getPackageName());

        // true if your app has been downloaded from Play Store
        return installer != null && validInstallers.contains(installer);
    }

    private void initializeView() {
        try {
            ContextCompat.startForegroundService(this, new Intent(this, FloatingService.class));
            Toast.makeText(this, getString(R.string.floating_button_enabled), Toast.LENGTH_LONG).show();
        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
        }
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
    public void onBackPressed() {
        Dialog dialog = new Dialog(this, R.style.WideDialog);
        dialog.setContentView(R.layout.exit_dialog);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
        dialog.findViewById(R.id.exit).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        dialog.findViewById(R.id.cancel).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.appSetting) {
            startActivity(new Intent(MainActivity.this, SettingsActivity.class));
        } else if (id == R.id.rateApp) {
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

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == CODE_DRAW_OVER_OTHER_APP_PERMISSION) {
            if (resultCode == RESULT_OK) {
                initializeView();
            } else { //Permission is not available
                Toast.makeText(this, "Draw over other app permission not available.", Toast.LENGTH_SHORT).show();
            }
        } else {
            super.onActivityResult(requestCode, resultCode, data);
        }
    }
}

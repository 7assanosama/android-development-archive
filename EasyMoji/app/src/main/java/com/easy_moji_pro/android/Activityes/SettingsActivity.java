package com.easy_moji_pro.android.Activityes;

import android.app.ActivityManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;

import com.easy_moji_pro.android.R;
import com.easy_moji_pro.android.Service.FloatingService;
import com.easy_moji_pro.android.codes.PrefMange;
import com.google.android.material.slider.Slider;
import com.skydoves.colorpickerview.ColorEnvelope;
import com.skydoves.colorpickerview.ColorPickerDialog;
import com.skydoves.colorpickerview.flag.BubbleFlag;
import com.skydoves.colorpickerview.flag.FlagMode;
import com.skydoves.colorpickerview.listeners.ColorEnvelopeListener;

public class SettingsActivity extends AppCompatActivity {

    PrefMange pref;

    CardView previewCard, previewCard2;
    ImageView previewLogo, i1, i2, i3, i4, i5;
    Slider sizeSlider, borderSlider, transparencySlider, sizeSlider2, borderSlider2, elevSlider2, transparencySlider2;
    Button backgroundColor, iconColor, backgroundColor2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        pref = new PrefMange(this);

        // findViewById
        {
            previewCard = findViewById(R.id.previewCard);
            previewCard2 = findViewById(R.id.previewCard2);
            previewLogo = findViewById(R.id.previewLogo);
            sizeSlider = findViewById(R.id.sizeSlider);
            borderSlider = findViewById(R.id.borderSlider);
            transparencySlider = findViewById(R.id.transparencySlider);
            sizeSlider2 = findViewById(R.id.sizeSlider2);
            borderSlider2 = findViewById(R.id.borderSlider2);
            elevSlider2 = findViewById(R.id.elevSlider2);
            transparencySlider2 = findViewById(R.id.transparencySlider2);
            backgroundColor = findViewById(R.id.backgroundColor);
            backgroundColor2 = findViewById(R.id.backgroundColor2);
            iconColor = findViewById(R.id.iconColor);

            i1 = findViewById(R.id.pi1);
            i2 = findViewById(R.id.pi2);
            i3 = findViewById(R.id.pi3);
            i4 = findViewById(R.id.pi4);
            i5 = findViewById(R.id.pi5);
        }

        //setup card
        try {
            // card1
            {
                previewLogo.getLayoutParams().width = dpToPx((int) pref.getFloatingButtonSize(), SettingsActivity.this);
                previewLogo.getLayoutParams().height = dpToPx((int) pref.getFloatingButtonSize(), SettingsActivity.this);
                previewCard.setRadius((float) pref.getFloatingButtonRadius());
                previewCard.setAlpha(pref.getFloatingButtonTransparency());
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                    previewCard.getBackground().setTint(Color.parseColor(pref.getFloatingButtonBackgroundColor()));
                } else {
                    previewCard.setCardBackgroundColor(Color.parseColor(pref.getFloatingButtonBackgroundColor()));
                }
                previewLogo.setColorFilter(Color.parseColor(pref.getFloatingButtonIconColor()));
            }
            // card2
            {
                i1.getLayoutParams().width = dpToPx((int) pref.getFloatingWindowSize(), SettingsActivity.this);
                i1.getLayoutParams().height = dpToPx((int) pref.getFloatingWindowSize(), SettingsActivity.this);
                i2.getLayoutParams().width = dpToPx((int) pref.getFloatingWindowSize(), SettingsActivity.this);
                i2.getLayoutParams().height = dpToPx((int) pref.getFloatingWindowSize(), SettingsActivity.this);
                i3.getLayoutParams().width = dpToPx((int) pref.getFloatingWindowSize(), SettingsActivity.this);
                i3.getLayoutParams().height = dpToPx((int) pref.getFloatingWindowSize(), SettingsActivity.this);
                i4.getLayoutParams().width = dpToPx((int) pref.getFloatingWindowSize(), SettingsActivity.this);
                i4.getLayoutParams().height = dpToPx((int) pref.getFloatingWindowSize(), SettingsActivity.this);
                i5.getLayoutParams().width = dpToPx((int) pref.getFloatingWindowSize(), SettingsActivity.this);
                i5.getLayoutParams().height = dpToPx((int) pref.getFloatingWindowSize(), SettingsActivity.this);
                previewCard2.setRadius((float) pref.getFloatingWindowRadius());
                previewCard2.setCardElevation((float) pref.getFloatingWindowElev());
                previewCard2.setAlpha(pref.getFloatingWindowTransparency());
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                    previewCard2.getBackground().setTint(Color.parseColor(pref.getFloatingWindowBackgroundColor()));
                } else {
                    previewCard2.setCardBackgroundColor(Color.parseColor(pref.getFloatingWindowBackgroundColor()));
                }
            }
        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
        }

        // events
        {
            sizeSlider.addOnChangeListener(new Slider.OnChangeListener() {
                @Override
                public void onValueChange(@NonNull Slider slider, float value, boolean fromUser) {
                    previewLogo.getLayoutParams().width = dpToPx((int) value, SettingsActivity.this);
                    previewLogo.getLayoutParams().height = dpToPx((int) value, SettingsActivity.this);
                    previewLogo.requestLayout();
                }
            });
            borderSlider.addOnChangeListener(new Slider.OnChangeListener() {
                @Override
                public void onValueChange(@NonNull Slider slider, float value, boolean fromUser) {
                    previewCard.setRadius(value);
                }
            });
            transparencySlider.addOnChangeListener(new Slider.OnChangeListener() {
                @Override
                public void onValueChange(@NonNull Slider slider, float value, boolean fromUser) {
                    previewCard.setAlpha(value);
                }
            });
            backgroundColor.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    BubbleFlag bubbleFlag = new BubbleFlag(SettingsActivity.this);
                    bubbleFlag.setFlagMode(FlagMode.FADE);
                    ColorPickerDialog.Builder pickerDialog = new ColorPickerDialog.Builder(SettingsActivity.this)
                            .setTitle("Pick Color")
                            .setPositiveButton(getString(R.string.confirm),
                                    new ColorEnvelopeListener() {
                                        @Override
                                        public void onColorSelected(ColorEnvelope envelope, boolean fromUser) {
                                            pref.setFloatingButtonBackgroundColor("#" + envelope.getHexCode());
                                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                                                previewCard.getBackground().setTint(Color.parseColor("#" + envelope.getHexCode()));
                                            } else {
                                                previewCard.setCardBackgroundColor(Color.parseColor("#" + envelope.getHexCode()));
                                            }
                                        }
                                    })
                            .setNegativeButton(getString(R.string.cancel),
                                    new DialogInterface.OnClickListener() {
                                        @Override
                                        public void onClick(DialogInterface dialogInterface, int i) {
                                            dialogInterface.dismiss();
                                        }
                                    })
                            .setBottomSpace(12);// set a bottom space between the last slidebar and buttons.
                    pickerDialog.getColorPickerView().setFlagView(bubbleFlag);
                    pickerDialog.show();
                }
            });
            iconColor.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    BubbleFlag bubbleFlag = new BubbleFlag(SettingsActivity.this);
                    bubbleFlag.setFlagMode(FlagMode.FADE);
                    ColorPickerDialog.Builder pickerDialog = new ColorPickerDialog.Builder(SettingsActivity.this)
                            .setTitle("Pick Color")
                            .setPositiveButton(getString(R.string.confirm),
                                    new ColorEnvelopeListener() {
                                        @Override
                                        public void onColorSelected(ColorEnvelope envelope, boolean fromUser) {
                                            pref.setFloatingButtonIconColor("#" + envelope.getHexCode());
                                            previewLogo.setColorFilter(Color.parseColor("#" + envelope.getHexCode()));
                                        }
                                    })
                            .setNegativeButton(getString(R.string.cancel),
                                    new DialogInterface.OnClickListener() {
                                        @Override
                                        public void onClick(DialogInterface dialogInterface, int i) {
                                            dialogInterface.dismiss();
                                        }
                                    })
                            .setBottomSpace(12);// set a bottom space between the last slidebar and buttons.
                    pickerDialog.getColorPickerView().setFlagView(bubbleFlag);
                    pickerDialog.show();
                }
            });


            sizeSlider2.addOnChangeListener(new Slider.OnChangeListener() {
                @Override
                public void onValueChange(@NonNull Slider slider, float value, boolean fromUser) {
                    i1.getLayoutParams().width = dpToPx((int) value, SettingsActivity.this);
                    i1.getLayoutParams().height = dpToPx((int) value, SettingsActivity.this);
                    i1.requestLayout();

                    i2.getLayoutParams().width = dpToPx((int) value, SettingsActivity.this);
                    i2.getLayoutParams().height = dpToPx((int) value, SettingsActivity.this);
                    i2.requestLayout();

                    i3.getLayoutParams().width = dpToPx((int) value, SettingsActivity.this);
                    i3.getLayoutParams().height = dpToPx((int) value, SettingsActivity.this);
                    i3.requestLayout();

                    i4.getLayoutParams().width = dpToPx((int) value, SettingsActivity.this);
                    i4.getLayoutParams().height = dpToPx((int) value, SettingsActivity.this);
                    i4.requestLayout();

                    i5.getLayoutParams().width = dpToPx((int) value, SettingsActivity.this);
                    i5.getLayoutParams().height = dpToPx((int) value, SettingsActivity.this);
                    i5.requestLayout();
                }
            });
            borderSlider2.addOnChangeListener(new Slider.OnChangeListener() {
                @Override
                public void onValueChange(@NonNull Slider slider, float value, boolean fromUser) {
                    previewCard2.setRadius(value);
                }
            });
            elevSlider2.addOnChangeListener(new Slider.OnChangeListener() {
                @Override
                public void onValueChange(@NonNull Slider slider, float value, boolean fromUser) {
                    previewCard2.setCardElevation(value);
                }
            });
            transparencySlider2.addOnChangeListener(new Slider.OnChangeListener() {
                @Override
                public void onValueChange(@NonNull Slider slider, float value, boolean fromUser) {
                    previewCard2.setAlpha(value);
                }
            });
            backgroundColor2.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    BubbleFlag bubbleFlag = new BubbleFlag(SettingsActivity.this);
                    bubbleFlag.setFlagMode(FlagMode.FADE);
                    ColorPickerDialog.Builder pickerDialog = new ColorPickerDialog.Builder(SettingsActivity.this)
                            .setTitle("Pick Color")
                            .setPositiveButton(getString(R.string.confirm),
                                    new ColorEnvelopeListener() {
                                        @Override
                                        public void onColorSelected(ColorEnvelope envelope, boolean fromUser) {
                                            pref.setFloatingWindowBackgroundColor("#" + envelope.getHexCode());
                                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                                                previewCard2.getBackground().setTint(Color.parseColor("#" + envelope.getHexCode()));
                                            } else {
                                                previewCard2.setCardBackgroundColor(Color.parseColor("#" + envelope.getHexCode()));
                                            }
                                        }
                                    })
                            .setNegativeButton(getString(R.string.cancel),
                                    new DialogInterface.OnClickListener() {
                                        @Override
                                        public void onClick(DialogInterface dialogInterface, int i) {
                                            dialogInterface.dismiss();
                                        }
                                    })
                            .setBottomSpace(12);// set a bottom space between the last slidebar and buttons.
                    pickerDialog.getColorPickerView().setFlagView(bubbleFlag);
                    pickerDialog.show();
                }
            });
        }

        //set values
        {
            sizeSlider.setValue((float) pref.getFloatingButtonSize());
            borderSlider.setValue((float) pref.getFloatingButtonRadius());
            transparencySlider.setValue(pref.getFloatingButtonTransparency());
            sizeSlider2.setValue((float) pref.getFloatingWindowSize());
            borderSlider2.setValue((float) pref.getFloatingWindowRadius());
            elevSlider2.setValue((float) pref.getFloatingWindowElev());
            transparencySlider2.setValue(pref.getFloatingWindowTransparency());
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

    public static int dpToPx(int dp, Context context) {
        float density = context.getResources().getDisplayMetrics().density;
        return Math.round((float) dp * density);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        pref.setFloatingButtonSize((int) sizeSlider.getValue());
        pref.setFloatingButtonRadius((int) borderSlider.getValue());
        pref.setFloatingButtonTransparency(transparencySlider.getValue());
        pref.setFloatingWindowSize((int) sizeSlider2.getValue());
        pref.setFloatingWindowRadius((int) borderSlider2.getValue());
        pref.setFloatingWindowElev((int) elevSlider2.getValue());
        pref.setFloatingWindowTransparency(transparencySlider2.getValue());
        if (isMyServiceRunning(FloatingService.class)) {
            stopService(new Intent(this, FloatingService.class));
            ContextCompat.startForegroundService(this, new Intent(this, FloatingService.class));
        }
    }
}
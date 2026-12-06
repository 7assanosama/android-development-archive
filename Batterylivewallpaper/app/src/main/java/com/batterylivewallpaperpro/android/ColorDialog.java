package com.batterylivewallpaperpro.android;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.google.android.material.slider.Slider;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;

public class ColorDialog implements ColorDialogAdapter.ItemClickListener {
    Activity context;
    ColorInterface colorInterface;

    ArrayList<String> m300 = new ArrayList<>();
    ArrayList<String> m500 = new ArrayList<>();
    ArrayList<String> m700 = new ArrayList<>();
    ArrayList<String> ma200 = new ArrayList<>();
    ArrayList<String> ma400 = new ArrayList<>();
    ArrayList<String> ma700 = new ArrayList<>();

    Dialog dialog;


    public ColorDialog(Activity context, ColorInterface colorInterface) {
        this.context = context;
        this.colorInterface = colorInterface;
        setupColors();
    }

    void setupColors() {
        //m300
        {
            m300.add("#e57373");
            m300.add("#f06292");
            m300.add("#ba68c8");
            m300.add("#9575cd");
            m300.add("#7986cb");
            m300.add("#64b5f6");
            m300.add("#4fc3f7");
            m300.add("#4dd0e1");
            m300.add("#4db6ac");
            m300.add("#81c784");
            m300.add("#aed581");
            m300.add("#dce775");
            m300.add("#fff176");
            m300.add("#ffd54f");
            m300.add("#ffb74d");
            m300.add("#ff8a65");
            m300.add("#a1887f");
            m300.add("#e0e0e0");
            m300.add("#90a4ae");
        }
        //m500
        {
            m500.add("#f44336");
            m500.add("#e91e63");
            m500.add("#9c27b0");
            m500.add("#673ab7");
            m500.add("#3f51b5");
            m500.add("#2196f3");
            m500.add("#03a9f4");
            m500.add("#00bcd4");
            m500.add("#009688");
            m500.add("#4caf50");
            m500.add("#8bc34a");
            m500.add("#cddc39");
            m500.add("#ffeb3b");
            m500.add("#ffc107");
            m500.add("#ff9800");
            m500.add("#ff5722");
            m500.add("#795548");
            m500.add("#795548");
            m500.add("#607d8b");
        }
        //m700
        {
            m700.add("#d32f2f");
            m700.add("#c2185b");
            m700.add("#7b1fa2");
            m700.add("#512da8");
            m700.add("#303f9f");
            m700.add("#1976d2");
            m700.add("#0288d1");
            m700.add("#0097a7");
            m700.add("#00796b");
            m700.add("#388e3c");
            m700.add("#689f38");
            m700.add("#afb42b");
            m700.add("#fbc02d");
            m700.add("#ffa000");
            m700.add("#f57c00");
            m700.add("#e64a19");
            m700.add("#5d4037");
            m700.add("#616161");
            m700.add("#455a64");
        }
        //ma200
        {
            ma200.add("#ff5252");
            ma200.add("#ff4081");
            ma200.add("#e040fb");
            ma200.add("#7c4dff");
            ma200.add("#536dfe");
            ma200.add("#448aff");
            ma200.add("#40c4ff");
            ma200.add("#18ffff");
            ma200.add("#64ffda");
            ma200.add("#69f0ae");
            ma200.add("#b2ff59");
            ma200.add("#eeff41");
            ma200.add("#ffff00");
            ma200.add("#ffd740");
            ma200.add("#ffab40");
            ma200.add("#ff6e40");
        }
        //ma400
        {
            ma400.add("#ff1744");
            ma400.add("#f50057");
            ma400.add("#d500f9");
            ma400.add("#651fff");
            ma400.add("#3d5afe");
            ma400.add("#2979ff");
            ma400.add("#00b0ff");
            ma400.add("#00e5ff");
            ma400.add("#1de9b6");
            ma400.add("#00e676");
            ma400.add("#76ff03");
            ma400.add("#c6ff00");
            ma400.add("#ffea00");
            ma400.add("#ffc400");
            ma400.add("#ff9100");
            ma400.add("#ff3d00");
        }
        //ma700
        {
            ma700.add("#d50000");
            ma700.add("#c51162");
            ma700.add("#aa00ff");
            ma700.add("#6200ea");
            ma700.add("#304ffe");
            ma700.add("#2962ff");
            ma700.add("#0091ea");
            ma700.add("#00b8d4");
            ma700.add("#00bfa5");
            ma700.add("#00c853");
            ma700.add("#64dd17");
            ma700.add("#aeea00");
            ma700.add("#ffd600");
            ma700.add("#ffab00");
            ma700.add("#ff6d00");
            ma700.add("#dd2c00");
        }
    }

    public void showColorsDialog() {
        dialog = new Dialog(context, R.style.WideDialog);
        dialog.setContentView(R.layout.color_dialog);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        setupRecyclerView(dialog.findViewById(R.id.mc300), m300);
        setupRecyclerView(dialog.findViewById(R.id.mc500), m500);
        setupRecyclerView(dialog.findViewById(R.id.mc700), m700);
        setupRecyclerView(dialog.findViewById(R.id.ma200), ma200);
        setupRecyclerView(dialog.findViewById(R.id.ma400), ma400);
        setupRecyclerView(dialog.findViewById(R.id.ma700), ma700);
        dialog.findViewById(R.id.moreColors).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final boolean[] slide = {false};
                ImageView selectedColor = dialog.findViewById(R.id.selectedColor);
                TextInputLayout inputLayout = dialog.findViewById(R.id.hexColor);
                Slider r = dialog.findViewById(R.id.red);
                Slider g = dialog.findViewById(R.id.green);
                Slider b = dialog.findViewById(R.id.blue);
                r.addOnChangeListener(new Slider.OnChangeListener() {
                    @Override
                    public void onValueChange(@NonNull Slider slider, float value, boolean fromUser) {
                        selectedColor.setImageBitmap(getBitmap(Color.rgb((int) r.getValue(), (int) g.getValue(), (int) b.getValue())));
                        Objects.requireNonNull(inputLayout.getEditText()).setText(Integer.toHexString(Color.rgb((int) r.getValue(), (int) g.getValue(), (int) b.getValue())).toLowerCase(Locale.ROOT).substring(2));
                    }
                });
                r.addOnSliderTouchListener(new Slider.OnSliderTouchListener() {
                    @Override
                    public void onStartTrackingTouch(@NonNull Slider slider) {
                        slide[0] = true;
                    }

                    @Override
                    public void onStopTrackingTouch(@NonNull Slider slider) {
                        slide[0] = false;
                    }
                });
                g.addOnChangeListener(new Slider.OnChangeListener() {
                    @Override
                    public void onValueChange(@NonNull Slider slider, float value, boolean fromUser) {
                        selectedColor.setImageBitmap(getBitmap(Color.rgb((int) r.getValue(), (int) g.getValue(), (int) b.getValue())));
                        Objects.requireNonNull(inputLayout.getEditText()).setText(Integer.toHexString(Color.rgb((int) r.getValue(), (int) g.getValue(), (int) b.getValue())).toLowerCase(Locale.ROOT).substring(2));
                    }
                });
                g.addOnSliderTouchListener(new Slider.OnSliderTouchListener() {
                    @Override
                    public void onStartTrackingTouch(@NonNull Slider slider) {
                        slide[0] = true;
                    }

                    @Override
                    public void onStopTrackingTouch(@NonNull Slider slider) {
                        slide[0] = false;
                    }
                });
                b.addOnChangeListener(new Slider.OnChangeListener() {
                    @Override
                    public void onValueChange(@NonNull Slider slider, float value, boolean fromUser) {
                        selectedColor.setImageBitmap(getBitmap(Color.rgb((int) r.getValue(), (int) g.getValue(), (int) b.getValue())));
                        Objects.requireNonNull(inputLayout.getEditText()).setText(Integer.toHexString(Color.rgb((int) r.getValue(), (int) g.getValue(), (int) b.getValue())).toLowerCase(Locale.ROOT).substring(2));
                    }
                });
                b.addOnSliderTouchListener(new Slider.OnSliderTouchListener() {
                    @Override
                    public void onStartTrackingTouch(@NonNull Slider slider) {
                        slide[0] = true;
                    }

                    @Override
                    public void onStopTrackingTouch(@NonNull Slider slider) {
                        slide[0] = false;
                    }
                });
                dialog.findViewById(R.id.mCard).setVisibility(View.GONE);
                dialog.findViewById(R.id.moreCard).setVisibility(View.VISIBLE);
                Objects.requireNonNull(inputLayout.getEditText()).setText("000000");
                selectedColor.setImageBitmap(getBitmap(Color.parseColor("#000000")));
                inputLayout.getEditText().addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                    }

                    @Override
                    public void onTextChanged(CharSequence s, int start, int before, int count) {
                    }

                    @Override
                    public void afterTextChanged(Editable s) {
                        if (slide[0]) return;
                        if (inputLayout.getEditText().getText().toString().length() != 6) return;
                        try {
                            selectedColor.setImageBitmap(getBitmap(Color.parseColor("#" + inputLayout.getEditText().getText().toString())));
                            r.setValue(Color.red(Color.parseColor("#" + inputLayout.getEditText().getText().toString())));
                            g.setValue(Color.green(Color.parseColor("#" + inputLayout.getEditText().getText().toString())));
                            b.setValue(Color.blue(Color.parseColor("#" + inputLayout.getEditText().getText().toString())));
                        } catch (Exception ignored) {
                        }
                    }
                });
                dialog.findViewById(R.id.doneColor).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (inputLayout.getEditText().getText().toString().length() != 6) {
                            inputLayout.setError(context.getString(R.string.write_the_full_values));
                            return;
                        }
                        try {
                            selectedColor.setImageBitmap(getBitmap(Color.parseColor("#" + inputLayout.getEditText().getText().toString())));
                        } catch (Exception ignored) {
                            inputLayout.setError(context.getString(R.string.sure_you_type_the_color_correctly));
                            return;
                        }
                        dialog.dismiss();
                        colorInterface.setColor("#" + inputLayout.getEditText().getText().toString());
                    }
                });
            }
        });
        dialog.show();
    }

    void setupRecyclerView(RecyclerView recyclerView, ArrayList<String> colors) {
        ColorDialogAdapter colorDialogAdapter = new ColorDialogAdapter(context, colors);
        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(1, RecyclerView.HORIZONTAL));
        colorDialogAdapter.setClickListener(this);
        recyclerView.setAdapter(colorDialogAdapter);
    }

    Bitmap getBitmap(int color) {
        Bitmap b = Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(b);
        canvas.drawColor(color);
        return b;
    }

    @Override
    public void onClick(String color) {
        dialog.dismiss();
        colorInterface.setColor(color);
    }
}

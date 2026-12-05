package com.learnjavapro.android;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Lesson extends AppCompatActivity {

    int s = 16;
    ImageView p, m;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lesson);

        p = findViewById(R.id.p);
        m = findViewById(R.id.m);
        TextView textView = findViewById(R.id.lesson_text);
        String fileName = this.getIntent().getStringExtra("file");
        BufferedReader reader = null;
        String txt = "";
        try {
            reader = new BufferedReader(new InputStreamReader(getAssets().open(fileName), "UTF-8"));
            String mLine;
            while ((mLine = reader.readLine()) != null) {
                if (txt == "") {
                    txt = txt + mLine;
                } else {
                    txt = txt + "\n" + mLine;
                }

            }
        } catch (IOException ignored) {
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException ignored) {
                }
                textView.setText(txt);
            }
        }

        p.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (s > 32) return;
                s++;
                textView.setTextSize(s);
            }
        });
        m.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (s < 12) return;
                s--;
                textView.setTextSize(s);
            }
        });
    }
}
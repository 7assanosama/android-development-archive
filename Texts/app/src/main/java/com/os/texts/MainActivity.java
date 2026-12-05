package com.os.texts;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.InputStream;
import java.io.InputStreamReader;

public class MainActivity extends AppCompatActivity {
    TextView textview;
    ImageView first, prev, next, last;

    int p = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        setContentView(R.layout.activity_main);
        File[] files = new File(Environment.getExternalStorageDirectory().toString() + "/texts").listFiles();
        {
            textview = findViewById(R.id.textview);
            first = findViewById(R.id.first);
            prev = findViewById(R.id.prev);
            next = findViewById(R.id.next);
            last = findViewById(R.id.last);
        }

        assert files != null;
        if (files.length != 0) {
            textview.setText(getText(files[p]));
            textview.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
                    ClipData clip = ClipData.newPlainText("text", textview.getText());
                    clipboard.setPrimaryClip(clip);
                    Toast.makeText(MainActivity.this, "تم النسخ", Toast.LENGTH_SHORT).show();
                }
            });
        }

        first.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                p = 0;
                textview.setText(getText(files[p]));
            }
        });
        next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                p++;
                if (p >= files.length)p=files.length-1;
                textview.setText(getText(files[p]));
            }
        });
        prev.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                p--;
                if (p < 0) p = 0;
                textview.setText(getText(files[p]));
            }
        });
        last.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                p = files.length - 1;
                textview.setText(getText(files[p]));
            }
        });
    }

    public String getText(File file) {
        try {
            StringBuilder text = new StringBuilder();
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            int i = 0;
            while ((line = br.readLine()) != null) {
                if (i != 0) text.append(System.getProperty("line.separator"));
                text.append(line);
                i++;
            }
            br.close();
            return text.toString();
        } catch (Exception e) {
            return e.getMessage();
        }
    }
}
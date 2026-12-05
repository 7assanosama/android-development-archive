package com.os.autoclicks;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStreamReader;

public class PosActivity extends AppCompatActivity {

    TextView pos1, pos2, pos3, pos4, pos5, pos6, pos7, pos8, pos9, pos10;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pos);

        pos1 = findViewById(R.id.pos1);
        pos2 = findViewById(R.id.pos2);
        pos3 = findViewById(R.id.pos3);
        pos4 = findViewById(R.id.pos4);
        pos5 = findViewById(R.id.pos5);
        pos6 = findViewById(R.id.pos6);
        pos7 = findViewById(R.id.pos7);
        pos8 = findViewById(R.id.pos8);
        pos9 = findViewById(R.id.pos9);
        pos10 = findViewById(R.id.pos10);

        load();

        findViewById(R.id.copy1).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setClipboard(PosActivity.this, pos1.getText().toString());
            }
        });
        findViewById(R.id.copy2).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setClipboard(PosActivity.this, pos2.getText().toString());
            }
        });
        findViewById(R.id.copy3).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setClipboard(PosActivity.this, pos3.getText().toString());
            }
        });
        findViewById(R.id.copy4).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setClipboard(PosActivity.this, pos4.getText().toString());
            }
        });
        findViewById(R.id.copy5).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setClipboard(PosActivity.this, pos5.getText().toString());
            }
        });
        findViewById(R.id.copy6).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setClipboard(PosActivity.this, pos6.getText().toString());
            }
        });
        findViewById(R.id.copy7).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setClipboard(PosActivity.this, pos7.getText().toString());
            }
        });
        findViewById(R.id.copy8).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setClipboard(PosActivity.this, pos8.getText().toString());
            }
        });
        findViewById(R.id.copy9).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setClipboard(PosActivity.this, pos9.getText().toString());
            }
        });
        findViewById(R.id.copy10).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setClipboard(PosActivity.this, pos10.getText().toString());
            }
        });
    }

    void load() {
        try {
            FileInputStream fis = new FileInputStream(getFilesDir() + "/" + "pos.txt");
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader bufferedReader = new BufferedReader(isr);
            StringBuilder sb = new StringBuilder();
            String line;
            int i = 0;
            while ((line = bufferedReader.readLine()) != null) {
                i++;
                switch (i){
                    case 1:
                        pos1.setText(line);
                        break;
                    case 2:
                        pos2.setText(line);
                        break;
                    case 3:
                        pos3.setText(line);
                        break;
                    case 4:
                        pos4.setText(line);
                        break;
                    case 5:
                        pos5.setText(line);
                        break;
                    case 6:
                        pos6.setText(line);
                        break;
                    case 7:
                        pos7.setText(line);
                        break;
                    case 8:
                        pos8.setText(line);
                        break;
                    case 9:
                        pos9.setText(line);
                        break;
                    case 10:
                        pos10.setText(line);
                        break;
                }
            }
        } catch (Exception e) {
            try {
                if (!getFilesDir().exists()) {
                    getFilesDir().mkdirs();
                }
                File f = new File(getFilesDir(), "pos.txt");
                FileWriter writer = new FileWriter(f);
                writer.append("(0,0)\n(0,0)\n(0,0)\n(0,0)\n(0,0)\n(0,0)\n(0,0)\n(0,0)\n(0,0)\n(0,0)");
                writer.flush();
                writer.close();
                load();
            } catch (Exception ee) { 
                finish();
            }
        }
    }

    private void setClipboard(Context context, String text) {
        try {
            ClipboardManager clipboard = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText(text, text);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(context, "تم النسخ", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(context, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}
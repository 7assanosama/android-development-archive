package com.os.textfromweb;

import static android.Manifest.permission.READ_EXTERNAL_STORAGE;
import static android.Manifest.permission.WRITE_EXTERNAL_STORAGE;
import static android.os.Build.VERSION.SDK_INT;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.android.material.textfield.TextInputLayout;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Objects;

public class MainActivity extends AppCompatActivity {
    TextInputLayout url;
    TextInputLayout urlh;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        {
            supportRequestWindowFeature(Window.FEATURE_NO_TITLE);
            getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
            getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_IMMERSIVE);
            getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
            if (SDK_INT >= Build.VERSION_CODES.P) {
                getWindow().setFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS, WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS);
                getWindow().getAttributes().layoutInDisplayCutoutMode = WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES;
            }
        }
        setContentView(R.layout.activity_main);
        if (!checkPermission()) requestPermission();
        else {
            url = findViewById(R.id.url);
            urlh = findViewById(R.id.urlh);
            findViewById(R.id.go).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        new GetHtml().execute();
                    } catch (Exception e) {
                        Toast.makeText(MainActivity.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }
            });
            findViewById(R.id.goh).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        new GetHtmlh().execute();
                    } catch (Exception e) {
                        Toast.makeText(MainActivity.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }
            });
        }

    }

    private boolean checkPermission() {
        if (SDK_INT >= Build.VERSION_CODES.R) {
            return Environment.isExternalStorageManager();
        } else {
            int result = ContextCompat.checkSelfPermission(MainActivity.this, READ_EXTERNAL_STORAGE);
            int result1 = ContextCompat.checkSelfPermission(MainActivity.this, WRITE_EXTERNAL_STORAGE);
            return result == PackageManager.PERMISSION_GRANTED && result1 == PackageManager.PERMISSION_GRANTED;
        }
    }

    private void requestPermission() {
        if (SDK_INT >= Build.VERSION_CODES.R) {
            try {
                Intent intent = new Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION);
                intent.addCategory("android.intent.category.DEFAULT");
                intent.setData(Uri.parse(String.format("package:%s", getApplicationContext().getPackageName())));
                startActivityForResult(intent, 2296);
            } catch (Exception e) {
                Intent intent = new Intent();
                intent.setAction(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
                startActivityForResult(intent, 2296);
            }
        } else {
            //below android 11
            ActivityCompat.requestPermissions(MainActivity.this, new String[]{WRITE_EXTERNAL_STORAGE}, 2296);
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 2296) {
            if (SDK_INT >= Build.VERSION_CODES.R) {
                if (!Environment.isExternalStorageManager()) {
                    Toast.makeText(this, "Allow permission for storage access!", Toast.LENGTH_SHORT).show();
                }
                Intent i = getIntent();
                finish();
                startActivity(i);
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 2296) {
            if (grantResults.length > 0) {
                boolean READ_EXTERNAL_STORAGE = grantResults[0] == PackageManager.PERMISSION_GRANTED;
                boolean WRITE_EXTERNAL_STORAGE = grantResults[1] == PackageManager.PERMISSION_GRANTED;
                if (!READ_EXTERNAL_STORAGE || !WRITE_EXTERNAL_STORAGE) {
                    Toast.makeText(this, "Allow permission for storage access!", Toast.LENGTH_SHORT).show();
                }
                Intent i = getIntent();
                finish();
                startActivity(i);
            }
        }
    }

    @SuppressLint("StaticFieldLeak")
    public final class GetHtml extends AsyncTask<Void, Void, Void> {

        Dialog dialog;
        URL url1;

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                BufferedReader in = new BufferedReader(new InputStreamReader(url1.openStream()));
                String input;
                StringBuilder stringBuffer = new StringBuilder();
                while ((input = in.readLine()) != null) {
                    stringBuffer.append(input);
                }
                in.close();
                String htmlData = stringBuffer.toString();
                htmlData = htmlData.replaceAll("\\<a.*?\\>", "");
                htmlData = htmlData.replaceAll("</a>", "");
                htmlData = htmlData.replaceAll("\\<b.*?\\>", "");
                htmlData = htmlData.replaceAll("</b>", "");
                htmlData = htmlData.replaceAll("\\<sup.*?\\>", "");
                htmlData = htmlData.replaceAll("</sup>", "");
                htmlData = htmlData.replaceAll("\\<img.*?\\>", "");
                ArrayList<String> lines = new ArrayList<>();
                while (true) {
                    if (htmlData.contains("<p>")) {
                        lines.add(htmlData.substring(htmlData.indexOf("<p>") + 3, htmlData.indexOf("</p>")));
                        htmlData = htmlData.substring(htmlData.indexOf("</p>") + 4);
                    } else {
                        break;
                    }
                }
                File file = new File(Environment.getExternalStorageDirectory().toString() + "/texts");
                if (!file.exists()) {
                    file.mkdir();
                }
                File gpxfile = new File(file, Calendar.getInstance().getTime().toString().replaceAll(":", "-") + ".txt");
                FileWriter writer = new FileWriter(gpxfile);
                for (String i : lines) {
                    writer.append(i);
                }
                writer.flush();
                writer.close();
            } catch (Exception e) {
                Log.d("osos", "doInBackground: " + e.getMessage());
            }
            return null;
        }

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            try {
                url1 = new URL(Objects.requireNonNull(url.getEditText()).getEditableText().toString());
            } catch (MalformedURLException e) {
                Log.d("osos", "doInBackground: " + e.getMessage());
            }
            dialog = new Dialog(MainActivity.this);
            dialog.setContentView(R.layout.load_dialog);
            Objects.requireNonNull(dialog.getWindow()).setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
            dialog.setCancelable(false);
            dialog.show();
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            dialog.dismiss();
            Toast.makeText(MainActivity.this, "done", Toast.LENGTH_SHORT).show();
        }
    }

    @SuppressLint("StaticFieldLeak")
    public final class GetHtmlh extends AsyncTask<Void, Void, Void> {

        Dialog dialog;
        URL url1;

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                BufferedReader in = new BufferedReader(new InputStreamReader(url1.openStream()));
                String input;
                StringBuilder stringBuffer = new StringBuilder();
                while ((input = in.readLine()) != null) {
                    stringBuffer.append(input);
                }
                in.close();
                String htmlData = stringBuffer.toString();
                File file = new File(Environment.getExternalStorageDirectory().toString() + "/texts");
                if (!file.exists()) {
                    file.mkdir();
                }
                File gpxfile = new File(file, Calendar.getInstance().getTime().toString().replaceAll(":", "-") + ".txt");
                FileWriter writer = new FileWriter(gpxfile);
                writer.append(htmlData);
                writer.flush();
                writer.close();
            } catch (Exception e) {
                Log.d("osos", "doInBackground: " + e.getMessage());
            }
            return null;
        }

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            try {
                url1 = new URL(Objects.requireNonNull(urlh.getEditText()).getEditableText().toString());
            } catch (MalformedURLException e) {
                Log.d("osos", "doInBackground: " + e.getMessage());
            }
            dialog = new Dialog(MainActivity.this);
            dialog.setContentView(R.layout.load_dialog);
            Objects.requireNonNull(dialog.getWindow()).setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
            dialog.setCancelable(false);
            dialog.show();
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            dialog.dismiss();
            Toast.makeText(MainActivity.this, "done", Toast.LENGTH_SHORT).show();
        }
    }
}
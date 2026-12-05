package com.doyoyknow.androidPRO;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class ReadMoreActivity extends AppCompatActivity {

    int id, img;
    String title, shortDesc, desc, date, url;

    ImageView addToFavorite, image;
    TextView titleView, descView, dateView, urlView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_read_more);

        {
            id = getIntent().getExtras().getInt("id");
            img = getIntent().getExtras().getInt("img");
            title = getIntent().getExtras().getString("title");
            shortDesc = getIntent().getExtras().getString("shortDesc");
            desc = getIntent().getExtras().getString("desc");
            date = getIntent().getExtras().getString("date");
            url = getIntent().getExtras().getString("url");
        }

        {
            addToFavorite = findViewById(R.id.addToFavorite);
            image = findViewById(R.id.image);
            titleView = findViewById(R.id.t);
            descView = findViewById(R.id.desc);
            dateView = findViewById(R.id.date);
            urlView = findViewById(R.id.url);
        }

        {
            image.setImageResource(img);
            titleView.setText(title);
            descView.setText(desc);
            dateView.setText(date);
            urlView.setText(url);
        }

        try {
            InputStream is = new FileInputStream(getApplicationInfo().dataDir + "/fav.json");
            byte[] buffer = new byte[is.available()];
            is.read(buffer);
            is.close();
            JSONObject jsonObject = new JSONObject(new String(buffer, StandardCharsets.UTF_8));
            JSONArray array = jsonObject.getJSONArray("fav");
            for (int i = 0; i < array.length(); i++) {
                if (array.getInt(i) == id) {
                    addToFavorite.setColorFilter(Color.RED);
                    break;
                }
            }
        } catch (Exception ignored) {
        }

        addToFavorite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    if (!new File(getApplicationInfo().dataDir + "/fav.json").exists()) {
                        JSONObject jsonObject = new JSONObject();
                        JSONArray array = new JSONArray();
                        array.put(id);
                        jsonObject.put("fav", array);
                        OutputStream outputStream = new FileOutputStream(new File(getApplicationInfo().dataDir, "/fav.json"));
                        outputStream.write(jsonObject.toString().getBytes(StandardCharsets.UTF_8));
                        addToFavorite.setColorFilter(Color.RED);
                        return;
                    }
                    InputStream is = new FileInputStream(getApplicationInfo().dataDir + "/fav.json");
                    byte[] buffer = new byte[is.available()];
                    is.read(buffer);
                    is.close();
                    JSONObject jsonObject = new JSONObject(new String(buffer, StandardCharsets.UTF_8));
                    JSONArray array = jsonObject.getJSONArray("fav");
                    for (int i = 0; i < array.length(); i++) {
                        if (array.getInt(i) == id) {
                            array.remove(i);
                            jsonObject.put("fav", array);
                            OutputStream outputStream = new FileOutputStream(new File(getApplicationInfo().dataDir, "/fav.json"));
                            outputStream.write(jsonObject.toString().getBytes(StandardCharsets.UTF_8));
                            addToFavorite.setColorFilter(Color.TRANSPARENT);
                            return;
                        }
                    }
                    array.put(id);
                    addToFavorite.setColorFilter(Color.RED);
                    jsonObject.put("fav", array);
                    OutputStream outputStream = new FileOutputStream(new File(getApplicationInfo().dataDir, "/fav.json"));
                    outputStream.write(jsonObject.toString().getBytes(StandardCharsets.UTF_8));
                } catch (Exception e) {
                    Toast.makeText(ReadMoreActivity.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}

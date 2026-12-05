package com.sim_wall.app;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;

public class FavoriteActivity extends AppCompatActivity implements ImageAdapter.ItemClickListener {
    LinearLayout favView;

    ArrayList<File> imgs = new ArrayList<>();
    ImageAdapter adapter;
    RecyclerView favRec;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorite);

        favRec = findViewById(R.id.favRec);
        if (!getData()) {
            favRec.setVisibility(View.GONE);
            findViewById(R.id.noFavFound).setVisibility(View.VISIBLE);
        } else {
            favRec.setLayoutManager(new StaggeredGridLayoutManager(1, RecyclerView.VERTICAL));
            adapter = new ImageAdapter(this, imgs, false);
            adapter.setClickListener(this);
            favRec.setAdapter(adapter);
        }
    }

    private boolean getData() {
        try {
            File dir = new File(getApplicationInfo().dataDir + File.separator + "fav" + File.separator);
            if (dir.isDirectory()) {
                File[] listOfFiles = dir.listFiles();
                if (listOfFiles == null || listOfFiles.length == 0) {
                    return false;
                }
                imgs.addAll(Arrays.asList(listOfFiles));
                return true;
            } else {
                dir.delete();
            }
            return false;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public void onItemClick() {
    }
}
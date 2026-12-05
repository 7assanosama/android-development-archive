package com.doyoyknow.androidPRO;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.doyoyknow.androidPRO.adapters.ContentAdapter;
import com.doyoyknow.androidPRO.code.PrefMange;
import com.doyoyknow.androidPRO.models.InfoModel;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class FavoriteActivity extends AppCompatActivity implements ContentAdapter.ItemClickListener {
    RecyclerView rec;

    ArrayList<InfoModel> data = new ArrayList<>();
    PrefMange prefMange;
    ContentAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorite);

        prefMange = new PrefMange(this);

        rec = findViewById(R.id.favRec);
        if (!getData()) {
            finish();
        } else {
            rec.setLayoutManager(new StaggeredGridLayoutManager(1, RecyclerView.VERTICAL));
            adapter = new ContentAdapter(this, data);
            adapter.setClickListener(this);
            rec.setAdapter(adapter);
        }
    }

    private boolean getData() {
        try {
            if (!new File(getApplicationInfo().dataDir + "/fav.json").exists()) {
                JSONObject jsonObject = new JSONObject();
                JSONArray array = new JSONArray();
                jsonObject.put("fav", array);
                OutputStream outputStream = new FileOutputStream(new File(getApplicationInfo().dataDir, "/fav.json"));
                outputStream.write(jsonObject.toString().getBytes(StandardCharsets.UTF_8));
            }
            InputStream is = new FileInputStream(getApplicationInfo().dataDir + "/fav.json");
            byte[] buffer = new byte[is.available()];
            is.read(buffer);
            is.close();
            JSONObject jsonObject = new JSONObject(new String(buffer, StandardCharsets.UTF_8));
            JSONArray array = jsonObject.getJSONArray("fav");
            ArrayList<Integer> integers = new ArrayList<>();
            for (int i = 0; i < array.length(); i++) {
                integers.add(array.getInt(i));
            }

            is = getResources().openRawResource(getRawDataFile(prefMange.getLang()));
            buffer = new byte[is.available()];
            is.read(buffer);
            is.close();
            jsonObject = new JSONObject(new String(buffer, StandardCharsets.UTF_8));
            array = jsonObject.getJSONArray("data");
            for (int i = 0; i < array.length(); i++) {
                JSONObject object = array.getJSONObject(i);
                for (int integer : integers) {
                    if (integer == object.getInt("id"))
                        data.add(new InfoModel(object.getInt("id"), object.getString("img"), object.getString("title"), object.getString("shortDesc"), object.getString("desc"), object.getString("date"), object.getString("url")));
                }
            }
            return true;
        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
            return false;
        }
    }

    int getRawDataFile(String code) {
        switch (code) {
            case "af":
                return R.raw.af;
            case "am":
                return R.raw.am;
            case "ar":
                return R.raw.ar;
            case "be":
                return R.raw.be;
            case "bg":
                return R.raw.bg;
            case "bn":
                return R.raw.bn;
            case "ca":
                return R.raw.ca;
            case "cs":
                return R.raw.cs;
            case "da":
                return R.raw.da;
            case "de":
                return R.raw.de;
            case "el":
                return R.raw.el;
            case "es":
                return R.raw.es;
            case "et":
                return R.raw.et;
            case "eu":
                return R.raw.eu;
            case "fa":
                return R.raw.fa;
            case "fr":
                return R.raw.fr;
            case "gl":
                return R.raw.gl;
            case "gu":
                return R.raw.gu;
            case "hi":
                return R.raw.hi;
            case "hr":
                return R.raw.hr;
            case "hu":
                return R.raw.hu;
            case "hy":
                return R.raw.hy;
            case "id":
                return R.raw.id;
            case "is":
                return R.raw.is;
            case "it":
                return R.raw.it;
            case "ja":
                return R.raw.ja;
            case "ko":
                return R.raw.ko;
            case "ln":
                return R.raw.ln;
            case "lo":
                return R.raw.lo;
            case "lv":
                return R.raw.lv;
            case "ml":
                return R.raw.ml;
            case "mr":
                return R.raw.mr;
            case "ms":
                return R.raw.ms;
            case "nl":
                return R.raw.nl;
            case "no":
                return R.raw.no;
            case "pt":
                return R.raw.pt;
            case "ro":
                return R.raw.ro;
            case "ru":
                return R.raw.ru;
            case "sk":
                return R.raw.sk;
            case "sl":
                return R.raw.sl;
            case "sq":
                return R.raw.sq;
            case "sr":
                return R.raw.sr;
            case "sv":
                return R.raw.sv;
            case "sw":
                return R.raw.sw;
            case "ta":
                return R.raw.ta;
            case "th":
                return R.raw.th;
            case "tr":
                return R.raw.tr;
            case "uk":
                return R.raw.uk;
            case "ur":
                return R.raw.ur;
            case "vi":
                return R.raw.vi;
            case "zh":
                return R.raw.zh;
            case "zu":
                return R.raw.zu;
            default:
                return R.raw.data;
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        data.clear();
        getData();
        rec.setLayoutManager(new StaggeredGridLayoutManager(1, RecyclerView.VERTICAL));
        adapter = new ContentAdapter(this, data);
        adapter.setClickListener(this);
        rec.setAdapter(adapter);
    }

    @Override
    public void onItemClick(int p, int img) {
        Intent i = new Intent(this, ReadMoreActivity.class);
        i.putExtra("img", img);
        i.putExtra("id", data.get(p).id);
        i.putExtra("title", data.get(p).title);
        i.putExtra("shortDesc", data.get(p).shortDesc);
        i.putExtra("desc", data.get(p).desc);
        i.putExtra("date", data.get(p).date);
        i.putExtra("url", data.get(p).url);
        startActivity(i);
    }
}

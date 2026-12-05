package com.doyoyknow.androidPRO;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.doyoyknow.androidPRO.adapters.ContentAdapter;
import com.doyoyknow.androidPRO.code.PrefMange;
import com.doyoyknow.androidPRO.models.InfoModel;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity implements ContentAdapter.ItemClickListener {
    RecyclerView rec;

    ArrayList<InfoModel> data = new ArrayList<>();
    PrefMange prefMange;
    ContentAdapter adapter;

    boolean langPressed = false;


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

        prefMange = new PrefMange(this);

        DrawerLayout drawerLayout = findViewById(R.id.drawer_layout);
        findViewById(R.id.drawer).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                drawerLayout.openDrawer(GravityCompat.START);
            }
        });

        rec = findViewById(R.id.rec);
        if (!getData()) {
            finish();
        } else {
            rec.setLayoutManager(new StaggeredGridLayoutManager(1, RecyclerView.VERTICAL));
            adapter = new ContentAdapter(this, data);
            adapter.setClickListener(this);
            rec.setAdapter(adapter);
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

    private boolean getData() {
        try {
            InputStream is = getResources().openRawResource(getRawDataFile(prefMange.getLang()));
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            JSONObject jsonObject = new JSONObject(new String(buffer, StandardCharsets.UTF_8));
            JSONArray array = jsonObject.getJSONArray("data");
            for (int i = 0; i < array.length(); i++) {
                JSONObject object = array.getJSONObject(i);
                data.add(new InfoModel(object.getInt("id"), object.getString("img"), object.getString("title"), object.getString("shortDesc"), object.getString("desc"), object.getString("date"), object.getString("url")));
            }
            Collections.shuffle(data);
            return true;
        } catch (Exception e) {
            System.out.println(e.getMessage());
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
        } catch (Exception e) {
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

    @Override
    public void onBackPressed() {
        try {
            final Dialog dialog = new Dialog(this, R.style.WideDialog);
            dialog.setContentView(R.layout.exit_dialog);
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
            int i = new Random().nextInt(6);
            ArrayList<Bitmap> bitmapArrayList = new ArrayList<>();
            bitmapArrayList.add(BitmapFactory.decodeResource(getResources(), R.drawable.easy));
            bitmapArrayList.add(BitmapFactory.decodeResource(getResources(), R.drawable.flap));
            bitmapArrayList.add(BitmapFactory.decodeResource(getResources(), R.drawable.notify));
            bitmapArrayList.add(BitmapFactory.decodeResource(getResources(), R.drawable.sim_wall));
            bitmapArrayList.add(BitmapFactory.decodeResource(getResources(), R.drawable.k9));
            bitmapArrayList.add(BitmapFactory.decodeResource(getResources(), R.drawable.mo));
            ArrayList<String> titles = new ArrayList<>();
            titles.add("Easy Moji - emoji symbols");
            titles.add("Flap to up - Arcade game");
            titles.add("Notifications tones & remixes");
            titles.add("Simple wallpapers");
            titles.add("2023 Karim Benzema Wallpapers");
            titles.add("2023 Mohamed Salah Wallpapers");
            ArrayList<String> urls = new ArrayList<>();
            urls.add("com.easy_moji.android");
            urls.add("com.Flaptoup.android");
            urls.add("com.elqaisernotification.android");
            urls.add("com.simWall.android");
            urls.add("com.leowall.android");
            urls.add("com.cr7wall.android");
            ImageView appImg = dialog.findViewById(R.id.appImg);
            appImg.setImageBitmap(bitmapArrayList.get(i));
            TextView appTitle = dialog.findViewById(R.id.appTitle);
            appTitle.setText(titles.get(i));
            dialog.findViewById(R.id.openApp).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    final String appPackageName = urls.get(i);
                    try {
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=" + appPackageName)));
                    } catch (android.content.ActivityNotFoundException e) {
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=" + appPackageName)));
                    }
                }
            });
            dialog.findViewById(R.id.exit).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });
            dialog.show();
        } catch (Exception e) {
            Toast.makeText(MainActivity.this, e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.game) {
            startActivity(new Intent(MainActivity.this, AskMeActivity.class));
        } else if (id == R.id.favorite) {
            startActivity(new Intent(MainActivity.this, FavoriteActivity.class));
        } else if (id == R.id.lang) {
            langPressed = true;
            startActivity(new Intent(MainActivity.this, LanguageActivity.class));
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
    protected void onResume() {
        super.onResume();
        if (langPressed) {
            langPressed = false;
            data.clear();
            getData();
            rec.setLayoutManager(new StaggeredGridLayoutManager(1, RecyclerView.VERTICAL));
            adapter = new ContentAdapter(this, data);
            adapter.setClickListener(this);
            rec.setAdapter(adapter);
        }
    }
}

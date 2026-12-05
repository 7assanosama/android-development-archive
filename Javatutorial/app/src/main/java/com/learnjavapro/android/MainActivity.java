package com.learnjavapro.android;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity implements MyRecyclerViewAdapter.ItemClickListener {
    String[] lessons = {"Java Intro", "Java Get Started", "Java Syntax", "Java Comments", "Java Variables", "Java Data Types", "Java Type Casting", "Java Operators", "Java Strings", "Java Math", "Java Booleans", "Java If...Else", "Java Switch", "Java While Loop", "Java For Loop", "Java Break/Continue", "Java Arrays", "Java Methods", "Java Method Parameters", "Java Method Overloading", "Java Scope", "Java Recursion", "Java OOP", "Java Classes/Objects", "Java Class Attributes", "Java Class Methods", "Java Constructors", "Java Modifiers", "Java Encapsulation", "Java Packages / API", "Java Inheritance", "Java Polymorphism", "Java Inner Classes", "Java Abstraction", "Java Interface", "Java Enums", "Java User Input", "Java Date", "Java ArrayList", "Java LinkedList", "Java HashMap", "Java HashSet", "Java Iterator", "Java Wrapper Classes", "Java Exceptions", "Java RegEx", "Java Threads", "Java Lambda", "Java Files", "Java Create/Write Files", "Java Read Files", "Java Delete Files", "Add Two Number", "Java Keywords", "Java String Methods", "Java Math Methods"};

    ArrayList<String> lessonsArray = new ArrayList<String>();
    ArrayList<String> lessonsnumArray = new ArrayList<String>();
    MyRecyclerViewAdapter adapter;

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

        DrawerLayout drawerLayout = findViewById(R.id.drawer_layout);
        findViewById(R.id.drawer).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                drawerLayout.openDrawer(GravityCompat.START);
            }
        });


        for (int i = 0; i < lessons.length; i++) {
            lessonsnumArray.add(Integer.toString(i + 1));
            lessonsArray.add(lessons[i]);
        }

        // set up the RecyclerView
        RecyclerView recyclerView = findViewById(R.id.lessonsrec);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MyRecyclerViewAdapter(this, lessonsArray);
        adapter.setClickListener(this);
        recyclerView.setAdapter(adapter);
    }

    boolean verifyInstallerId(Context context) {
        // A list with valid installers package name
        List<String> validInstallers = new ArrayList<>(Arrays.asList("com.android.vending", "com.google.android.feedback"));

        // The package name of the app that has installed your app
        final String installer = context.getPackageManager().getInstallerPackageName(context.getPackageName());

        // true if your app has been downloaded from Play Store
        return installer != null && validInstallers.contains(installer);
    }

    @Override
    public void onItemClick(View view, int position) {
        String fname = "lessons/" + position + ".txt";
        Intent lessonIntent = new Intent(MainActivity.this, Lesson.class);
        lessonIntent.putExtra("file", fname);
        lessonIntent.putExtra("title", lessonsArray.get(position));
        startActivity(lessonIntent);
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
        } catch (Exception ignored) {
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
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.rateApp) {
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
}

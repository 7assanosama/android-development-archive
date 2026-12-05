package com.sim_wall.app;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class MainActivity extends AppCompatActivity implements ImageAdapter.ItemClickListener {

    // Progress Dialog
    private ProgressDialog pDialog;
    public static final int progress_bar_type = 0;

    ArrayList<File> imgs = new ArrayList<>();
    ImageAdapter adapter;
    RecyclerView imageRec;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        DrawerLayout drawerLayout = findViewById(R.id.drawer_layout);
        findViewById(R.id.drawer).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                drawerLayout.openDrawer(GravityCompat.START);
            }
        });

        imageRec = findViewById(R.id.imageRec);
        if (!getData()) {
            imageRec.setVisibility(View.GONE);
            findViewById(R.id.needRes).setVisibility(View.VISIBLE);
            new DownloadFileFromURL().execute();
        } else {
            imageRec.setLayoutManager(new StaggeredGridLayoutManager(2, RecyclerView.VERTICAL));
            adapter = new ImageAdapter(this, imgs, true);
            adapter.setClickListener(this);
            imageRec.setAdapter(adapter);
        }
    }

    private boolean getData() {
        try {
            File dir = new File(getApplicationInfo().dataDir + File.separator + "res" + File.separator);
            if (dir.isDirectory()) {
                File[] listOfFiles = dir.listFiles();
                if (listOfFiles == null || listOfFiles.length == 0) {
                    return false;
                }
                imgs.addAll(Arrays.asList(listOfFiles));
                Collections.shuffle(imgs);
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
    protected void onResume() {
        super.onResume();
        imageRec.setLayoutManager(new StaggeredGridLayoutManager(2, RecyclerView.VERTICAL));
        adapter = new ImageAdapter(this, imgs, true);
        adapter.setClickListener(this);
        imageRec.setAdapter(adapter);
    }

    /**
     * Showing Dialog
     */
    @Override
    protected Dialog onCreateDialog(int id) {
        if (id == progress_bar_type) { // we set this to 0
            pDialog = new ProgressDialog(this);
            pDialog.setMessage(getString(R.string.downloading));
            pDialog.setIndeterminate(false);
            pDialog.setMax(100);
            pDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
            pDialog.setCancelable(false);
            pDialog.show();
            return pDialog;
        }
        return null;
    }

    @Override
    public void onItemClick() {
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.favorite) {
            startActivity(new Intent(MainActivity.this, FavoriteActivity.class));
        } else if (id == R.id.rateApp) {
            rate();
        } else if (id == R.id.shareApp) {
            shareApp();
        }
        return super.onOptionsItemSelected(item);
    }

    /**
     * Background Async Task to download file
     */
    class DownloadFileFromURL extends AsyncTask<Void, String, String> {

        /**
         * Before starting background thread Show Progress Bar Dialog
         */
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
            showDialog(progress_bar_type);
        }

        /**
         * Downloading file in background thread
         */
        @Override
        protected String doInBackground(Void... voids) {
            int count;
            long total;
            try {
                InputStream input = getResources().openRawResource(R.raw.res);
                OutputStream output = new FileOutputStream(getApplicationInfo().dataDir + File.separator + "res.zip");
                byte[] data = new byte[1024];
                total = 0;
                while ((count = input.read(data)) != -1) {
                    total += count;
                    // writing data to file
                    output.write(data, 0, count);
                }
                // flushing output
                output.flush();
                // closing streams
                output.close();
                input.close();

                File zip = new File(getApplicationInfo().dataDir + File.separator + "res.zip");
                FileInputStream is = new FileInputStream(zip.getCanonicalFile());
                FileChannel channel = is.getChannel();
                try (ZipInputStream zis = new ZipInputStream(new BufferedInputStream(is))) {
                    ZipEntry ze;
                    while ((ze = zis.getNextEntry()) != null) {
                        File f = new File(getApplicationInfo().dataDir + File.separator, ze.getName());
                        if (ze.isDirectory()) {
                            f.mkdirs();
                            continue;
                        }
                        f.getParentFile().mkdirs();
                        OutputStream fos = new BufferedOutputStream(new FileOutputStream(f));
                        try {
                            try {
                                final byte[] buf = new byte[1024];
                                int bytesRead;
                                long nread = 0L;
                                long length = zip.length();

                                while (-1 != (bytesRead = zis.read(buf))) {
                                    fos.write(buf, 0, bytesRead);
                                    nread += bytesRead;
                                    publishProgress("" + (channel.position() * 100) / length);
                                }
                            } finally {
                                fos.close();
                            }
                        } catch (final IOException ioe) {
                            f.delete();
                            throw ioe;
                        }
                    }
                }
                zip.delete();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
            return null;
        }

        /**
         * Updating progress bar
         */
        protected void onProgressUpdate(String... progress) {
            pDialog.setProgress(Integer.parseInt(progress[0]));
        }

        /**
         * After completing background task Dismiss the progress dialog
         **/
        @Override
        protected void onPostExecute(String file_url) {
            // dismiss the dialog after the file was downloaded
            dismissDialog(progress_bar_type);
            Intent i = getIntent();
            finish();
            startActivity(i);
        }
    }
}
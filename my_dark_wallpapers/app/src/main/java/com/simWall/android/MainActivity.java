package com.simWall.android;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAdLoadCallback;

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
import java.util.Random;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class MainActivity extends AppCompatActivity implements ImageAdapter.ItemClickListener {
    private RewardedInterstitialAd rewardedInterstitialAd;
    private String AD_UNIT_ID = "ca-app-pub-3786419310150414/1143224579";
    private String BANNER_AD_UNIT_ID = "ca-app-pub-3786419310150414/6744961117";
    LinearLayout mainView;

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
        //ADS
        {
            loadAD();
            mainView = findViewById(R.id.mainView);
            AdView adView = new AdView(this);
            adView.setAdSize(AdSize.FULL_BANNER);
            adView.setAdUnitId(BANNER_AD_UNIT_ID);
            adView.loadAd(new AdRequest.Builder().build());
            mainView.addView(adView);
        }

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

    void loadAD() {
        RewardedInterstitialAd.load(this, AD_UNIT_ID, new AdRequest.Builder().build(), new RewardedInterstitialAdLoadCallback() {
            @Override
            public void onAdLoaded(RewardedInterstitialAd ad) {
                rewardedInterstitialAd = ad;
                rewardedInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                    @Override
                    public void onAdDismissedFullScreenContent() {
                        new Handler().postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                loadAD();
                            }
                        }, 6000);
                    }

                    @Override
                    public void onAdFailedToShowFullScreenContent(AdError adError) {
                        loadAD();
                    }

                    @Override
                    public void onAdShowedFullScreenContent() {
                        rewardedInterstitialAd = null;
                    }
                });
            }

            @Override
            public void onAdFailedToLoad(LoadAdError loadAdError) {
                rewardedInterstitialAd = null;
            }
        });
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

    void showAd() {
        if (rewardedInterstitialAd != null) rewardedInterstitialAd.show(this, null);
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

    @Override
    public void onBackPressed() {
        try {
            final Dialog dialog = new Dialog(this, R.style.WideDialog);
            dialog.setContentView(R.layout.exit_dialog);
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
            int i = new Random().nextInt(3);
            ArrayList<Bitmap> bitmapArrayList = new ArrayList<>();
            bitmapArrayList.add(BitmapFactory.decodeResource(getResources(), R.drawable.easy));
            bitmapArrayList.add(BitmapFactory.decodeResource(getResources(), R.drawable.flap));
            bitmapArrayList.add(BitmapFactory.decodeResource(getResources(), R.drawable.pixel));
            ArrayList<String> titles = new ArrayList<>();
            titles.add("Easy Moji - emoji symbols");
            titles.add("Flap to up - Arcade game");
            titles.add("Pixel - Photo Editor");
            ArrayList<String> urls = new ArrayList<>();
            urls.add("com.easy_moji.android");
            urls.add("com.Flaptoup.android");
            urls.add("com.aquabrown.android");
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
        showAd();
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
        } else if (id == R.id.support) {
            support();
        } else if (id == R.id.web) {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://elqaiser.blogspot.com")));
        } else if (id == R.id.moreApps) {
            myApps();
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
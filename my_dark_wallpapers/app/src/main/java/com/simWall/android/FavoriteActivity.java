package com.simWall.android;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.LinearLayout;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAdLoadCallback;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;

public class FavoriteActivity extends AppCompatActivity implements ImageAdapter.ItemClickListener {
    private RewardedInterstitialAd rewardedInterstitialAd;
    private String AD_UNIT_ID = "ca-app-pub-3786419310150414/1143224579";
    private String BANNER_AD_UNIT_ID = "ca-app-pub-3786419310150414/6744961117";
    LinearLayout favView;

    ArrayList<File> imgs = new ArrayList<>();
    ImageAdapter adapter;
    RecyclerView favRec;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorite);
        //ADS
        {
            loadAD();
            favView = findViewById(R.id.favView);
            AdView adView = new AdView(this);
            adView.setAdSize(AdSize.FULL_BANNER);
            adView.setAdUnitId(BANNER_AD_UNIT_ID);
            adView.loadAd(new AdRequest.Builder().build());
            favView.addView(adView);
        }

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

    void showAd() {
        if (rewardedInterstitialAd != null) rewardedInterstitialAd.show(this, null);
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
        showAd();
    }
}
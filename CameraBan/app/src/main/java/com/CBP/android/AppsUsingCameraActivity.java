package com.CBP.android;

import android.Manifest;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import java.util.ArrayList;
import java.util.List;

public class AppsUsingCameraActivity extends AppCompatActivity implements AppsAdapter.ItemClickListener {

    private ArrayList<AppsAdapter.AppList> installedApps = new ArrayList<>();
    private AppsAdapter appsAdapter;
    RecyclerView rec;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_apps_using_camera);

        rec = findViewById(R.id.rec);
        rec.setLayoutManager(new StaggeredGridLayoutManager(1, RecyclerView.VERTICAL));
        installedApps = getInstalledApps();
        appsAdapter = new AppsAdapter(AppsUsingCameraActivity.this, installedApps);
        rec.setAdapter(appsAdapter);
        appsAdapter.setClickListener(this);
    }

    private ArrayList<AppsAdapter.AppList> getInstalledApps() {
        ArrayList<AppsAdapter.AppList> apps = new ArrayList<>();
        List<PackageInfo> packs = getPackageManager().getInstalledPackages(PackageManager.GET_PERMISSIONS);
        for (PackageInfo pack : packs) {
            if (pack.requestedPermissions != null) {
                for (String per : pack.requestedPermissions) {
                    if (per.equals(Manifest.permission.CAMERA)) {
                        String appName = pack.applicationInfo.loadLabel(getPackageManager()).toString();
                        Drawable icon = pack.applicationInfo.loadIcon(getPackageManager());
                        String packages = pack.applicationInfo.packageName;
                        apps.add(new AppsAdapter.AppList(appName, icon, packages));
                    }
                }
            }
        }
        return apps;
    }

    @Override
    public void onItemClick(int position) {
        String[] colors = {getString(R.string.open_App), getString(R.string.app_info)};
        AlertDialog.Builder builder = new AlertDialog.Builder(AppsUsingCameraActivity.this);
        builder.setIcon(installedApps.get(position).getIcon());
        builder.setTitle(installedApps.get(position).getName());
        builder.setItems(colors, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {
                // The 'which' argument contains the index position of the selected item
                if (which == 0) {
                    Intent intent = getPackageManager().getLaunchIntentForPackage(installedApps.get(position).getPackages());
                    if (intent != null) {
                        startActivity(intent);
                    } else {
                        Toast.makeText(AppsUsingCameraActivity.this, installedApps.get(position).getPackages() + " Error, Please Try Again...", Toast.LENGTH_SHORT).show();
                    }
                }
                if (which == 1) {
                    Intent intent = new Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                    intent.setData(Uri.parse("package:" + installedApps.get(position).getPackages()));
                    startActivity(intent);
                }
            }
        });
        builder.show();
    }
}

package com.batterylivewallpaperpro.android;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.google.android.material.slider.Slider;
import com.google.android.material.textfield.TextInputEditText;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

public class CustomizeActivity extends AppCompatActivity implements ColorInterface {

    Bitmap previewBitmap;
    Dialog dialog;
    ColorDialog colorDialog;
    PrefManger prefManger;
    ImageView preview;
    Button wallType, backgroundColor, gallery, batteryIcon, batteryPercentageFontSize, batteryPercentageTextStyle, batteryPercentageTextcolor, bioFontSize, bioTextStyle, bioTextcolor, frontColor, firstColor, draw, bio, hideSticker;
    Slider batteryIconMarginSlider, batteryIconSizeSlider, batteryPercentageMarginTopSlider, bioMarginTopSlider;

    String c;
    int pickNum = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customize);
        prefManger = new PrefManger(this);

        colorDialog = new ColorDialog(this, this);

        {
            preview = findViewById(R.id.preview);
            wallType = findViewById(R.id.wallType);
            bio = findViewById(R.id.bio);
            backgroundColor = findViewById(R.id.backgroundColor);
            gallery = findViewById(R.id.gallery);
            hideSticker = findViewById(R.id.hideSticker);
            batteryIcon = findViewById(R.id.batteryIcon);
            batteryPercentageMarginTopSlider = findViewById(R.id.batteryPercentageMarginTopSlider);
            batteryPercentageFontSize = findViewById(R.id.batteryPercentageFontSize);
            batteryPercentageTextStyle = findViewById(R.id.batteryPercentageTextStyle);
            batteryPercentageTextcolor = findViewById(R.id.batteryPercentageTextcolor);
            bioFontSize = findViewById(R.id.bioFontSize);
            bioTextStyle = findViewById(R.id.bioTextStyle);
            bioTextcolor = findViewById(R.id.bioTextcolor);
            bioMarginTopSlider = findViewById(R.id.bioMarginTopSlider);
            frontColor = findViewById(R.id.frontColor);
            firstColor = findViewById(R.id.firstColor);
            draw = findViewById(R.id.draw);
            batteryIconMarginSlider = findViewById(R.id.batteryIconMarginSlider);
            batteryIconSizeSlider = findViewById(R.id.batteryIconSizeSlider);
        }

        refresh();

        {
            wallType.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dialog = new Dialog(CustomizeActivity.this, R.style.WideDialog);
                    dialog.setContentView(R.layout.dialog);
                    dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
                    dialog.findViewById(R.id.wallTypeLayout).setVisibility(View.VISIBLE);
                    dialog.findViewById(R.id.hideFront).setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            prefManger.setWallType("hide");
                            makeToast(getString(R.string.done));
                            dialog.dismiss();
                            refresh();
                        }
                    });
                    dialog.findViewById(R.id.basic).setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            prefManger.setWallType("basic");
                            makeToast(getString(R.string.done));
                            dialog.dismiss();
                            refresh();
                        }
                    });
                    dialog.findViewById(R.id.twoColors).setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            prefManger.setWallType("gradientColor");
                            makeToast(getString(R.string.done));
                            dialog.dismiss();
                            refresh();
                        }
                    });
                    dialog.findViewById(R.id.modern).setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            prefManger.setWallType("modern");
                            makeToast(getString(R.string.done));
                            dialog.dismiss();
                            refresh();
                        }
                    });
                    dialog.show();
                }
            });
            backgroundColor.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    c = "setBackColor";
                    colorDialog.showColorsDialog();
                    makeToast(getString(R.string.done));
                }
            });
            gallery.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    pickNum = 0;
                    pick();
                }
            });
            hideSticker.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    delSticker();
                    refresh();
                }
            });
            batteryIcon.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    pickNum = 1;
                    pick();
                }
            });
            batteryIconMarginSlider.setValue(prefManger.getBatteryIconMarginTop());
            batteryIconMarginSlider.addOnChangeListener(new Slider.OnChangeListener() {
                @Override
                public void onValueChange(@NonNull Slider slider, float value, boolean fromUser) {
                    prefManger.setBatteryIconMarginTop((int) value);
                    refresh();
                }
            });
            batteryIconSizeSlider.setValue(prefManger.getBatteryIconSize());
            batteryIconSizeSlider.addOnChangeListener(new Slider.OnChangeListener() {
                @Override
                public void onValueChange(@NonNull Slider slider, float value, boolean fromUser) {
                    prefManger.setBatteryIconSize((int) value);
                    refresh();
                }
            });
            batteryPercentageFontSize.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dialog = new Dialog(CustomizeActivity.this, R.style.WideDialog);
                    dialog.setContentView(R.layout.dialog);
                    dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
                    dialog.findViewById(R.id.sizeLayout).setVisibility(View.VISIBLE);
                    Slider s = dialog.findViewById(R.id.sizeSlider);
                    s.addOnSliderTouchListener(new Slider.OnSliderTouchListener() {
                        @Override
                        public void onStartTrackingTouch(@NonNull Slider slider) {

                        }

                        @Override
                        public void onStopTrackingTouch(@NonNull Slider slider) {
                            try {
                                prefManger.setBatteryFontSize("" + slider.getValue());
                                makeToast(getString(R.string.done));
                                dialog.dismiss();
                                refresh();
                            } catch (Exception e) {
                                makeToast(e.getMessage());
                            }
                        }
                    });
                    dialog.show();
                }
            });
            batteryPercentageTextStyle.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dialog = new Dialog(CustomizeActivity.this, R.style.WideDialog);
                    dialog.setContentView(R.layout.dialog);
                    dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
                    dialog.findViewById(R.id.styleLayout).setVisibility(View.VISIBLE);
                    dialog.findViewById(R.id.normal).setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            prefManger.setBatteryTextStyle("normal");
                            makeToast(getString(R.string.done));
                            dialog.dismiss();
                            refresh();
                        }
                    });
                    dialog.findViewById(R.id.bold).setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            prefManger.setBatteryTextStyle("bold");
                            makeToast(getString(R.string.done));
                            dialog.dismiss();
                            refresh();
                        }
                    });
                    dialog.findViewById(R.id.italic).setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            prefManger.setBatteryTextStyle("italic");
                            makeToast(getString(R.string.done));
                            dialog.dismiss();
                            refresh();
                        }
                    });
                    dialog.show();
                }
            });
            batteryPercentageTextcolor.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    c = "setBatteryTextColor";
                    colorDialog.showColorsDialog();
                    makeToast(getString(R.string.done));
                }
            });
            bio.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dialog = new Dialog(CustomizeActivity.this, R.style.WideDialog);
                    dialog.setContentView(R.layout.dialog);
                    dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
                    dialog.findViewById(R.id.bioLayout).setVisibility(View.VISIBLE);
                    TextInputEditText input = dialog.findViewById(R.id.bioInput);
                    dialog.findViewById(R.id.submit).setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            prefManger.setBio(input.getText().toString());
                            makeToast(getString(R.string.done));
                            dialog.dismiss();
                            refresh();
                        }
                    });
                    dialog.show();
                }
            });
            bioFontSize.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dialog = new Dialog(CustomizeActivity.this, R.style.WideDialog);
                    dialog.setContentView(R.layout.dialog);
                    dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
                    dialog.findViewById(R.id.sizeLayout).setVisibility(View.VISIBLE);
                    Slider s = dialog.findViewById(R.id.sizeSlider);
                    s.addOnSliderTouchListener(new Slider.OnSliderTouchListener() {
                        @Override
                        public void onStartTrackingTouch(@NonNull Slider slider) {

                        }

                        @Override
                        public void onStopTrackingTouch(@NonNull Slider slider) {
                            try {
                                prefManger.setBioFontSize("" + slider.getValue());
                                makeToast(getString(R.string.done));
                                dialog.dismiss();
                                refresh();
                            } catch (Exception e) {
                                makeToast(e.getMessage());
                            }
                        }
                    });
                    dialog.show();
                }
            });
            bioTextStyle.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dialog = new Dialog(CustomizeActivity.this, R.style.WideDialog);
                    dialog.setContentView(R.layout.dialog);
                    dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
                    dialog.findViewById(R.id.styleLayout).setVisibility(View.VISIBLE);
                    dialog.findViewById(R.id.normal).setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            prefManger.setBioTextStyle("normal");
                            makeToast(getString(R.string.done));
                            dialog.dismiss();
                            refresh();
                        }
                    });
                    dialog.findViewById(R.id.bold).setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            prefManger.setBioTextStyle("bold");
                            makeToast(getString(R.string.done));
                            dialog.dismiss();
                            refresh();
                        }
                    });
                    dialog.findViewById(R.id.italic).setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            prefManger.setBioTextStyle("italic");
                            makeToast(getString(R.string.done));
                            dialog.dismiss();
                            refresh();
                        }
                    });
                    dialog.show();
                }
            });
            bioTextcolor.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    c = "setBioTextColor";
                    colorDialog.showColorsDialog();
                    makeToast(getString(R.string.done));
                }
            });

            batteryPercentageMarginTopSlider.setValue(prefManger.getBatteryTextMarginTop());
            batteryPercentageMarginTopSlider.addOnChangeListener(new Slider.OnChangeListener() {
                @Override
                public void onValueChange(@NonNull Slider slider, float value, boolean fromUser) {
                    prefManger.setBatteryTextMarginTop((int) value);
                    refresh();
                }
            });

            bioMarginTopSlider.setValue(prefManger.getBioTextMarginTop());
            bioMarginTopSlider.addOnChangeListener(new Slider.OnChangeListener() {
                @Override
                public void onValueChange(@NonNull Slider slider, float value, boolean fromUser) {
                    prefManger.setBioTextMarginTop((int) value);
                    refresh();
                }
            });

            frontColor.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    c = "setFrontColor";
                    colorDialog.showColorsDialog();
                    makeToast(getString(R.string.done));
                }
            });
            firstColor.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    c = "setFirstColor";
                    colorDialog.showColorsDialog();
                    makeToast(getString(R.string.done));
                }
            });
            draw.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    pickNum = 2;
                    pick();
                }
            });
        }
    }

    void refresh() {
        new Preview().execute();
    }

    void delSticker() {
        if (!new File(getApplicationInfo().dataDir + File.separator + "sticker.png").exists())
            return;
        new File(getApplicationInfo().dataDir + File.separator + "sticker.png").delete();
    }

    void delImg() {
        if (!new File(getApplicationInfo().dataDir + File.separator + "wall.png").exists()) return;
        new File(getApplicationInfo().dataDir + File.separator + "wall.png").delete();
    }

    void makeToast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_LONG).show();
    }

    public boolean isReadAndWritePermGenerated() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            return true;//Environment.isExternalStorageManager();
        } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            return checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED && checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED;
        } else {
            return true;
        }
    }

    public void requestReadAndWritePerm() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.R)
            //below android 11
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.READ_EXTERNAL_STORAGE}, 99);
    }

    public void pick() {
        if (isReadAndWritePermGenerated()) try {
            Intent i = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            i.addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
            i.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, false);
            startActivityForResult(i, 77);
        } catch (Exception e) {
            makeToast(e.getMessage());
        }
        else requestReadAndWritePerm();
    }

    public static Bitmap rotateImage(Bitmap source, float angle) {
        Matrix matrix = new Matrix();
        matrix.postRotate(angle);
        return Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(), matrix, true);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent intent) {
        super.onActivityResult(requestCode, resultCode, intent);
        if (intent == null) return;
        if (requestCode == 77) try {
            InputStream inputStream = getContentResolver().openInputStream(intent.getData());
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            Bitmap bitmap = BitmapFactory.decodeStream(bufferedInputStream);
            try {
                ExifInterface ei = null;
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.N) {
                    ei = new ExifInterface(inputStream);
                } else {
                    ei = new ExifInterface(getPath(this, intent.getData()));
                }
                int orientation = ei.getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_UNDEFINED);
                switch (orientation) {
                    case ExifInterface.ORIENTATION_ROTATE_90:
                        bitmap = rotateImage(bitmap, 90);
                        break;

                    case ExifInterface.ORIENTATION_ROTATE_180:
                        bitmap = rotateImage(bitmap, 180);
                        break;

                    case ExifInterface.ORIENTATION_ROTATE_270:
                        bitmap = rotateImage(bitmap, 270);
                        break;

                    case ExifInterface.ORIENTATION_NORMAL:
                    default:

                }
            } catch (Exception ignored) {
            }
            OutputStream fos;
            String fname;
            switch (pickNum) {
                case 1:
                    fname = "sticker.png";
                    bitmap = resizeBitmap(bitmap);
                    break;
                case 2:
                    fname = "draw.png";
                    bitmap = resizeDraw(bitmap);
                    break;
                default:
                    fname = "wall.png";
                    bitmap = scaleCenterCrop(bitmap, Resources.getSystem().getDisplayMetrics().heightPixels, Resources.getSystem().getDisplayMetrics().widthPixels);
                    prefManger.setBackColor(-1);
                    break;
            }
            String imagesDir = getApplicationInfo().dataDir;
            File image = new File(imagesDir, fname);
            fos = new FileOutputStream(image);
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
            makeToast(getString(R.string.done));
            refresh();
        } catch (Exception e) {
            makeToast(e.getMessage());
        }

    }

    public static String getPath(Context context, Uri uri) {
        if (DocumentsContract.isDocumentUri(context, uri)) {
            // ExternalStorageProvider
            if (isExternalStorageDocument(uri)) {
                final String docId = DocumentsContract.getDocumentId(uri);
                final String[] split = docId.split(":");
                final String type = split[0];
                if ("primary".equalsIgnoreCase(type)) {
                    return Environment.getExternalStorageDirectory() + "/" + split[1];
                } else {
                    return "/storage/" + type + "/" + split[1];
                }
            }
            // DownloadsProvider
            else if (isDownloadsDocument(uri)) {
                final String id = DocumentsContract.getDocumentId(uri);
                final Uri contentUri = ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(id));
                return getDataColumn(context, contentUri, null, null);
            }
            // MediaProvider
            else if (isMediaDocument(uri)) {
                final String docId = DocumentsContract.getDocumentId(uri);
                final String[] split = docId.split(":");
                final String type = split[0];
                Uri contentUri = null;
                if ("image".equals(type)) {
                    contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                } else if ("video".equals(type)) {
                    contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                } else if ("audio".equals(type)) {
                    contentUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                }
                final String selection = "_id=?";
                final String[] selectionArgs = new String[]{split[1]};
                return getDataColumn(context, contentUri, selection, selectionArgs);
            }
        }
        // MediaStore (and general)
        else if ("content".equalsIgnoreCase(uri.getScheme())) {
            // Return the remote address
            if (isGooglePhotosUri(uri)) return uri.getLastPathSegment();
            return getDataColumn(context, uri, null, null);
        }
        // File
        else if ("file".equalsIgnoreCase(uri.getScheme())) {
            return uri.getPath();
        }
        try {
            File file = new File(uri.getPath());
            return file.getPath();
        } catch (Exception e) {
            return null;
        }
    }

    public static String getDataColumn(Context context, Uri uri, String selection, String[] selectionArgs) {
        Cursor cursor = null;
        final String column = "_data";
        final String[] projection = {column};
        try {
            cursor = context.getContentResolver().query(uri, projection, selection, selectionArgs, null);
            if (cursor != null && cursor.moveToFirst()) {
                final int index = cursor.getColumnIndexOrThrow(column);
                return cursor.getString(index);
            }
        } finally {
            if (cursor != null) cursor.close();
        }
        return null;
    }

    public static boolean isExternalStorageDocument(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    public static boolean isDownloadsDocument(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    public static boolean isMediaDocument(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    public static boolean isGooglePhotosUri(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 99) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                if (Environment.isExternalStorageManager()) {
                    if (grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                        pick();
                    }
                } else {
                    makeToast(getString(R.string.we_need_perm));
                }
            } else {
                if (grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    pick();
                }
                if (grantResults[0] == PackageManager.PERMISSION_DENIED)
                    makeToast(getString(R.string.we_need_perm));
            }
        }
    }

    public Bitmap scaleCenterCrop(Bitmap source, int newHeight, int newWidth) {
        int sourceWidth = source.getWidth();
        int sourceHeight = source.getHeight();

        // Compute the scaling factors to fit the new height and width, respectively.
        // To cover the final image, the final scaling will be the bigger
        // of these two.
        float xScale = (float) newWidth / sourceWidth;
        float yScale = (float) newHeight / sourceHeight;
        float scale = Math.max(xScale, yScale);

        // Now get the size of the source bitmap when scaled
        float scaledWidth = scale * sourceWidth;
        float scaledHeight = scale * sourceHeight;

        // Let's find out the upper left coordinates if the scaled bitmap
        // should be centered in the new size give by the parameters
        float left = (newWidth - scaledWidth) / 2;
        float top = (newHeight - scaledHeight) / 2;

        // The target rectangle for the new, scaled version of the source bitmap will now
        // be
        RectF targetRect = new RectF(left, top, left + scaledWidth, top + scaledHeight);

        // Finally, we create a new bitmap of the specified size and draw our new,
        // scaled bitmap onto it.
        Bitmap dest = Bitmap.createBitmap(newWidth, newHeight, source.getConfig());
        Canvas canvas = new Canvas(dest);
        canvas.drawBitmap(source, null, targetRect, null);

        return dest;
    }


    int getBatteryPercentage() {
        BatteryManager bm = (BatteryManager) getSystemService(Context.BATTERY_SERVICE);
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
            return bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY);
        } else {
            IntentFilter intentFilter = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
            Intent batteryStatus = registerReceiver(null, intentFilter);
            int level = batteryStatus != null ? batteryStatus.getIntExtra(BatteryManager.EXTRA_LEVEL, -1) : 0;
            int s = batteryStatus != null ? batteryStatus.getIntExtra(BatteryManager.EXTRA_SCALE, -1) : 0;
            double batteryPct = level / s;
            return (int) (batteryPct * 100);
        }
    }

    @Override
    public void setColor(String color) {
        switch (c) {
            case "setBackColor":
                prefManger.setBackColor(Color.parseColor(color));
                delImg();
                refresh();
                break;
            case "setBatteryTextColor":
                prefManger.setBatteryTextColor(Color.parseColor(color));
                refresh();
                break;
            case "setBioTextColor":
                prefManger.setBioTextColor(Color.parseColor(color));
                refresh();
                break;
            case "setFirstColor":
                prefManger.setFirstColor(Color.parseColor(color));
                refresh();
                break;
        }
    }

    @SuppressLint("StaticFieldLeak")
    public final class Preview extends AsyncTask<Void, Void, Void> {

        @SuppressWarnings("IntegerDivisionInFloatingPointContext")
        @Override
        protected Void doInBackground(Void... voids) {
            try {
                previewBitmap = new Functions(CustomizeActivity.this, getBatteryPercentage()).getWallBitmap();
            } catch (Exception ignored) {
                Log.d("osos", "doInBackground: " + ignored.getMessage());
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            if (previewBitmap != null) preview.setImageBitmap(previewBitmap);
        }
    }

    Bitmap resizeBitmap(Bitmap bm) {
        float w, W, h, H;
        w = bm.getWidth();
        h = bm.getHeight();
        if (Math.max(w, h) <= 1080) return bm;
        try {
            if (Math.max(h, w) == w) {
                W = 1080;
                H = 1080 * (h / w);
            } else {
                W = 1080 * (w / h);
                H = 1080;
            }
            return Bitmap.createScaledBitmap(bm, (int) W, (int) H, true);
        } catch (Exception ignored) {
        }
        return bm;
    }

    Bitmap resizeDraw(Bitmap bm) {
        float w, W, h, H;
        w = bm.getWidth();
        h = bm.getHeight();
        if (Math.max(w, h) <= (Resources.getSystem().getDisplayMetrics().widthPixels - (Resources.getSystem().getDisplayMetrics().widthPixels / 10f) * 2))
            return bm;
        try {
            if (Math.max(h, w) == w) {
                W = Resources.getSystem().getDisplayMetrics().widthPixels - (Resources.getSystem().getDisplayMetrics().widthPixels / 10f) * 2;
                H = (Resources.getSystem().getDisplayMetrics().widthPixels - (Resources.getSystem().getDisplayMetrics().widthPixels / 10f) * 2) * (h / w);
            } else {
                W = (Resources.getSystem().getDisplayMetrics().widthPixels - (Resources.getSystem().getDisplayMetrics().widthPixels / 10f) * 2) * (w / h);
                H = Resources.getSystem().getDisplayMetrics().widthPixels - (Resources.getSystem().getDisplayMetrics().widthPixels / 10f) * 2;
            }
            return Bitmap.createScaledBitmap(bm, (int) W, (int) H, true);
        } catch (Exception ignored) {
        }
        return bm;
    }
}
package com.easy_moji_pro.android.Activityes;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.provider.MediaStore;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.easy_moji_pro.android.R;
import com.easy_moji_pro.android.adabters.StickersAdapter;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

public class StickersActivity extends AppCompatActivity implements StickersAdapter.ItemClickListener {
    int p = 0;
    ArrayList<StickerModel> models = new ArrayList<>();
    RecyclerView stickersRec;

    Dialog dialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stickers);
        stickersRec = findViewById(R.id.stickersRec);

        new GetModels().execute();
    }

    public int calculateNoOfColumns() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        float dpWidth = displayMetrics.widthPixels / displayMetrics.density;
        return (int) (dpWidth / 190);
    }

    public Bitmap getBitmapFromModel(StickerModel model) {
        Bitmap bitmap = Bitmap.createBitmap(model.getWidth(), model.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        bitmap.eraseColor(Color.TRANSPARENT);
        canvas.drawColor(Color.parseColor(model.getBackColor()));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(canvas.getWidth() * model.getSize());
        textPaint.setColor(Color.parseColor(model.getEmojiColor()));
        Rect bounds = new Rect();
        textPaint.getTextBounds(model.getEmoji(), 0, model.getEmoji().length(), bounds);
        canvas.drawText(model.getEmoji(), model.getX() - (bounds.width() / 2f), model.getY() + (bounds.height() / 2f), textPaint);
        return bitmap;
    }

    @Override
    public void onItemClick(View view, int position) {
        p = position;
        dialog = new Dialog(StickersActivity.this, R.style.WideDialog);
        dialog.setContentView(R.layout.sticker_dialog);
        ImageView i = dialog.findViewById(R.id.stickerDialogImg);
        i.setImageBitmap(getBitmapFromModel(models.get(position)));
        dialog.findViewById(R.id.save).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new Export().execute();
            }
        });
        dialog.findViewById(R.id.shareSticker).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new Export(true).execute();
            }
        });
        dialog.findViewById(R.id.removeSticker).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    File file = new File(getApplicationInfo().dataDir + File.separator + "stickers.txt");
                    if (models.size() == 1) {
                        file.delete();
                        startActivity(getIntent());
                        finish();
                        return;
                    }
                    int i = 0;
                    ArrayList<String> lines = new ArrayList<>();
                    try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                        String line = br.readLine();
                        while (line != null) {
                            //width&height&backgroundColor&emoji&emojiColor&size&x&y
                            if (!line.startsWith("/*")) {
                                if (i != models.size() - 1 - p) {
                                    lines.add("\n/*new sticker\n");
                                    lines.add(line);
                                }
                                i++;
                            }
                            line = br.readLine();
                        }
                    }
                    file = new File(getApplicationInfo().dataDir, "stickers.txt");
                    PrintWriter writer = new PrintWriter(file, "UTF-8");
                    writer.println("/*Stickers file *EasyMoji*");
                    writer.append("/*width&height&backgroundColor&emoji&emojiColor&size&x&y");
                    for (String line : lines) {
                        writer.append(line);
                    }
                    writer.flush();
                    writer.close();
                    startActivity(getIntent());
                    finish();
                } catch (Exception e) {
                }
            }
        });
        dialog.show();
    }

    public class GetModels extends AsyncTask<Void, Void, Void> {
        boolean saved = true;
        String errorMsg = "";

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            dialog = new Dialog(StickersActivity.this, R.style.WideDialog);
            dialog.setContentView(R.layout.load_dialog);
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dialog.setCancelable(false);
            dialog.show();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                File file = new File(getApplicationInfo().dataDir + File.separator + "stickers.txt");
                if (!file.exists())
                    return null;
                try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                    String line = br.readLine();
                    while (line != null) {
                        //width&height&backgroundColor&emoji&emojiColor&size&x&y
                        if (!line.startsWith("/*")) {
                            StickerModel model = new StickerModel();
                            model.setY(Float.parseFloat(line.substring(line.lastIndexOf("&") + 1)));
                            line = line.substring(0, line.lastIndexOf("&"));
                            model.setX(Float.parseFloat(line.substring(line.lastIndexOf("&") + 1)));
                            line = line.substring(0, line.lastIndexOf("&"));
                            model.setSize(Float.parseFloat(line.substring(line.lastIndexOf("&") + 1)));
                            line = line.substring(0, line.lastIndexOf("&"));
                            model.setEmojiColor(line.substring(line.lastIndexOf("&") + 1));
                            line = line.substring(0, line.lastIndexOf("&"));
                            model.setEmoji(line.substring(line.lastIndexOf("&") + 1));
                            line = line.substring(0, line.lastIndexOf("&"));
                            model.setBackColor(line.substring(line.lastIndexOf("&") + 1));
                            line = line.substring(0, line.lastIndexOf("&"));
                            model.setHeight(Integer.parseInt(line.substring(line.lastIndexOf("&") + 1)));
                            line = line.substring(0, line.lastIndexOf("&"));
                            model.setWidth(Integer.parseInt(line));
                            models.add(model);
                        }
                        line = br.readLine();
                    }
                }
            } catch (Exception e) {
                saved = false;
                errorMsg = e.getMessage();
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            dialog.dismiss();
            if (!saved)
                Toast.makeText(StickersActivity.this, errorMsg, Toast.LENGTH_LONG).show();
            if (models.size() == 0) {
                findViewById(R.id.view).setVisibility(View.GONE);
                findViewById(R.id.noStickersView).setVisibility(View.VISIBLE);
                findViewById(R.id.makeSticker).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        startActivity(new Intent(StickersActivity.this, JapaneseEmojiToPNGActivity.class));
                        finish();
                    }
                });
            } else {
                ArrayList<StickerModel> models2 = new ArrayList<>();
                for (int i = 1; i <= models.size(); i++) {
                    models2.add(models.get(models.size() - i));
                }
                models = models2;
                stickersRec.setLayoutManager(new StaggeredGridLayoutManager(calculateNoOfColumns(), RecyclerView.VERTICAL));
                StickersAdapter adapter = new StickersAdapter(StickersActivity.this, models);
                adapter.setClickListener(StickersActivity.this);
                stickersRec.setAdapter(adapter);
            }
        }
    }

    public class StickerModel {
        int width;
        int height;
        String backColor;
        String emoji;
        String emojiColor;
        float size;
        float x;
        float y;

        public StickerModel() {
        }

        public StickerModel(int width, int height, String backColor, String emoji, String emojiColor, float size, float x, float y) {
            this.width = width;
            this.height = height;
            this.backColor = backColor;
            this.emoji = emoji;
            this.emojiColor = emojiColor;
            this.size = size;
            this.x = x;
            this.y = y;
        }

        public int getWidth() {
            return width;
        }

        public void setWidth(int width) {
            this.width = width;
        }

        public int getHeight() {
            return height;
        }

        public void setHeight(int height) {
            this.height = height;
        }

        public String getBackColor() {
            return backColor;
        }

        public void setBackColor(String backColor) {
            this.backColor = backColor;
        }

        public String getEmoji() {
            return emoji;
        }

        public void setEmoji(String emoji) {
            this.emoji = emoji;
        }

        public String getEmojiColor() {
            return emojiColor;
        }

        public void setEmojiColor(String emojiColor) {
            this.emojiColor = emojiColor;
        }

        public float getSize() {
            return size;
        }

        public void setSize(float size) {
            this.size = size;
        }

        public float getX() {
            return x;
        }

        public void setX(float x) {
            this.x = x;
        }

        public float getY() {
            return y;
        }

        public void setY(float y) {
            this.y = y;
        }
    }

    @SuppressLint("StaticFieldLeak")
    public final class Export extends AsyncTask<Void, Void, Void> {
        boolean share = false;
        Uri uri;

        public Export() {
        }

        public Export(boolean share) {
            this.share = share;
        }

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            dialog = new Dialog(StickersActivity.this, R.style.WideDialog);
            dialog.setContentView(R.layout.load_dialog);
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dialog.setCancelable(false);
            dialog.show();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                OutputStream fos;
                Date currentTime = Calendar.getInstance().getTime();
                String fname = getString(R.string.app_name) + " " + currentTime + ".png";
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    ContentResolver resolver = getContentResolver();
                    ContentValues values = new ContentValues();
                    values.put(MediaStore.MediaColumns.DISPLAY_NAME, fname);
                    values.put(MediaStore.MediaColumns.MIME_TYPE, "image/png");
                    values.put(MediaStore.MediaColumns.RELATIVE_PATH, "DCIM/" + getString(R.string.app_name));
                    Uri imageUri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
                    fos = resolver.openOutputStream(imageUri);
                    uri = imageUri;
                } else {
                    String imagesDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).toString() + File.separator + getString(R.string.app_name);
                    File file = new File(imagesDir);
                    if (!file.exists()) file.mkdir();
                    File image = new File(imagesDir, fname);
                    fos = new FileOutputStream(image);
                    uri = Uri.fromFile(image);
                }
                getBitmapFromModel(models.get(p)).compress(Bitmap.CompressFormat.PNG, 100, fos);
                fos.flush();
                fos.close();

            } catch (Exception e) {
                Log.d("osos", "osos: " + e.getMessage());
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            dialog.dismiss();
            if (share) {
                Intent intent = new Intent(Intent.ACTION_SEND);
                intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                intent.putExtra(Intent.EXTRA_STREAM, uri);
                intent.setType("image/*");
                startActivity(Intent.createChooser(intent, "Share sticker using"));
            } else
                Toast.makeText(StickersActivity.this, getString(R.string.done), Toast.LENGTH_SHORT).show();
        }
    }

}
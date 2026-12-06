package com.batterylivewallpaperpro.android;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.Log;

import java.io.File;

public class Functions {
    Context context;
    PrefManger prefManger;
    int batteryPercentage;

    public Functions(Context context, int batteryPercentage) {
        this.context = context;
        prefManger = new PrefManger(context);
        this.batteryPercentage = batteryPercentage;
    }

    public Bitmap getWallBitmap() {
        int W = Resources.getSystem().getDisplayMetrics().widthPixels;
        int H = Resources.getSystem().getDisplayMetrics().heightPixels;
        float scale = Resources.getSystem().getDisplayMetrics().density;
        Bitmap src = Bitmap.createBitmap(W, H, Bitmap.Config.ARGB_8888);
        int length = W * H;
        Canvas canvas = new Canvas(src);
        if (prefManger.getBackColor() == -1)
            canvas.drawBitmap(BitmapFactory.decodeFile(context.getApplicationInfo().dataDir + File.separator + "wall.png"), 0, 0, null);
        else canvas.drawColor(prefManger.getBackColor());
        setBackground(src, canvas, length, scale, batteryPercentage);
        return src;
    }

    void setBackground(Bitmap src, Canvas canvas, int length, float scale, int batteryPercentage) {
        switch (prefManger.getWallType()) {
            case "hide":
                backOnly(src, canvas, scale, batteryPercentage);
                break;
            case "gradientColor":
                gradientColor(src, canvas, scale, batteryPercentage);
                break;
            case "modern":
                modernBackground(src, canvas, length, scale, batteryPercentage);
                break;
            default:
                oneColorBackground(src, canvas, scale, batteryPercentage);
                break;
        }
    }

    void gradientColor(Bitmap src, Canvas canvas, float scale, int batteryPercentage) {
        int chargeValueByPixels = (src.getHeight() / 100) * batteryPercentage;
        int firstColor = prefManger.getFirstColor();
        LinearGradient grad = new LinearGradient(0, src.getHeight() - chargeValueByPixels, 0, src.getHeight(), Color.TRANSPARENT, firstColor, Shader.TileMode.CLAMP);
        Paint gradPaint = new Paint();
        gradPaint.setStyle(Paint.Style.FILL);
        gradPaint.setShader(grad);
        canvas.drawRect(0, src.getHeight() - chargeValueByPixels, src.getWidth(), src.getHeight(), gradPaint);
        writeStringsToBitmap(src, canvas, scale, batteryPercentage);
    }

    void modernBackground(Bitmap src, Canvas canvas, int length, float scale, int batteryPercentage) {
        if (!new File(context.getApplicationInfo().dataDir + File.separator + "draw.png").exists())
            return;
        Bitmap b = BitmapFactory.decodeFile(context.getApplicationInfo().dataDir + File.separator + "draw.png");
        int l = b.getWidth() * b.getHeight();
        int[] p = new int[l];
        b.getPixels(p, 0, b.getWidth(), 0, 0, b.getWidth(), b.getHeight());
        int chargeValueByPixels = (l / 100) * batteryPercentage;
        for (int i = 0; i < l; i++) {
            if (p[i] != Color.TRANSPARENT && i < (l - chargeValueByPixels)) {
                int newColor = Color.argb(99, Color.red(p[i]), Color.green(p[i]), Color.blue(p[i]));
                p[i] = newColor;
            }
        }

        b = Bitmap.createBitmap(b.getWidth(), b.getHeight(), Bitmap.Config.ARGB_8888);
        b.setPixels(p, 0, b.getWidth(), 0, 0, b.getWidth(), b.getHeight());

        canvas.drawBitmap(b, canvas.getWidth() / 2f - b.getWidth() / 2f, (canvas.getHeight() / 100f) * 50 - b.getHeight() / 2f, null);
        //Bio
        writeStringsToBitmap(src, canvas, scale, batteryPercentage);
    }

    void oneColorBackground(Bitmap src, Canvas canvas, float scale, int batteryPercentage) {
        Bitmap b = Bitmap.createBitmap(src.getWidth(), (src.getHeight() / 100) * (100 - batteryPercentage), Bitmap.Config.ARGB_8888);
        new Canvas(b).drawColor(Color.parseColor("#66000000"));
        canvas.drawBitmap(b, 0, 0, null);
        writeStringsToBitmap(src, canvas, scale, batteryPercentage);
    }

    void backOnly(Bitmap src, Canvas canvas, float scale, int batteryPercentage) {
        writeStringsToBitmap(src, canvas, scale, batteryPercentage);
    }

    void writeStringsToBitmap(Bitmap src, Canvas canvas, float scale, int batteryPercentage) {
        int batteryAlg = prefManger.getBatteryIconMarginTop();
        String batteryTextStyle = prefManger.getBatteryTextStyle();
        String bio = prefManger.getBio();
        String bioTextStyle = prefManger.getBioTextStyle();
        Paint batteryPaint = new Paint();
        batteryPaint.setColor(prefManger.getBatteryTextColor());
        batteryPaint.setTextSize(Float.parseFloat(prefManger.getBatteryFontSize()) * scale);
        batteryPaint.setShadowLayer(1f, 1f, 1f, Color.BLACK);
        batteryPaint.setAntiAlias(true);
        if (batteryTextStyle.equals("bold"))
            batteryPaint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        else if (batteryTextStyle.equals("italic"))
            batteryPaint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.ITALIC));
        Rect batteryRect = new Rect();
        batteryPaint.getTextBounds(batteryPercentage + "%", 0, (batteryPercentage + "%").length(), batteryRect);
        int alg = prefManger.getBatteryTextMarginTop();
        Paint bioPaint = new Paint();
        bioPaint.setColor(prefManger.getBioTextColor());
        bioPaint.setTextSize(Float.parseFloat(prefManger.getBioFontSize()) * scale);
        bioPaint.setShadowLayer(1f, 1f, 1f, Color.BLACK);
        bioPaint.setAntiAlias(true);
        if (bioTextStyle.equals("bold"))
            bioPaint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        else if (bioTextStyle.equals("italic"))
            bioPaint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.ITALIC));
        Rect bioRect = new Rect();
        bioPaint.getTextBounds(bio, 0, bio.length(), bioRect);

        AddDrawable(canvas, prefManger.getBatteryIconSize(), batteryAlg);

        int bioAlg = prefManger.getBioTextMarginTop();
        canvas.drawText(bio, (src.getWidth() - bioRect.width()) / 2f, (src.getHeight() / 100f) * bioAlg + bioRect.height() / 2f, bioPaint);
        canvas.drawText(batteryPercentage + "%", (src.getWidth() - batteryRect.width()) / 2f, (src.getHeight() / 100f) * alg + batteryRect.height() / 2f, batteryPaint);
    }

    void AddDrawable(Canvas canvas, int scale, int batteryAlg) {
        if (scale == 0 || !new File(context.getApplicationInfo().dataDir + File.separator + "sticker.png").exists())
            return;
        Bitmap b = BitmapFactory.decodeFile(context.getApplicationInfo().dataDir + File.separator + "sticker.png");
        b = resizeBitmap(b, scale);
        canvas.drawBitmap(b, canvas.getWidth() / 2f - b.getWidth() / 2f, (float) ((canvas.getHeight() / 100) * batteryAlg - b.getHeight() / 2f), null);
    }

    Bitmap resizeBitmap(Bitmap bm, int value) {
        float w, W, h, H;
        w = bm.getWidth();
        h = bm.getHeight();
        try {
            W = (int) (value * (w / 100));
            H = (int) (value * (h / 100));

            return Bitmap.createScaledBitmap(bm, (int) W, (int) H, true);
        } catch (Exception ignored) {
        }
        return bm;
    }
}

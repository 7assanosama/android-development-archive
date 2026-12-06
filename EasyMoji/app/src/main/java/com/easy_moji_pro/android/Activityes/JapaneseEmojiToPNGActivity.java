package com.easy_moji_pro.android.Activityes;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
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
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.easy_moji_pro.android.MainActivity;
import com.easy_moji_pro.android.R;
import com.easy_moji_pro.android.adabters.EAdapter;
import com.google.android.material.slider.Slider;
import com.skydoves.colorpickerview.ColorEnvelope;
import com.skydoves.colorpickerview.ColorPickerDialog;
import com.skydoves.colorpickerview.flag.BubbleFlag;
import com.skydoves.colorpickerview.flag.FlagMode;
import com.skydoves.colorpickerview.listeners.ColorEnvelopeListener;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class JapaneseEmojiToPNGActivity extends AppCompatActivity implements EAdapter.ItemClickListener {
    float x = 0, y = 0, size = 0;
    String backColor = "#000000", emojiColor = "#ffffff", e = "◕‿◕";
    ArrayList<String> eArrayList = new ArrayList<>();
    EAdapter eAdapter;

    Bitmap bitmap;
    Canvas canvas;
    TextPaint textPaint;

    ImageView previewIMG;
    RecyclerView eRec;
    Slider sizeSlider;
    Button doneSticker, pickBackColor, pickEmojiColor, ar1, ar4, ar9, ar5, ar16;

    @SuppressLint("ClickableViewAccessibility")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_japanese_emoji_to_p_n_g);

        {
            doneSticker = findViewById(R.id.doneSticker);
            previewIMG = findViewById(R.id.previewIMG);
            eRec = findViewById(R.id.eRec);
            pickBackColor = findViewById(R.id.pickBackColor);
            sizeSlider = findViewById(R.id.sizeSlider);
            pickEmojiColor = findViewById(R.id.pickEmojiColor);
            ar1 = findViewById(R.id.ar1);
            ar4 = findViewById(R.id.ar4);
            ar9 = findViewById(R.id.ar9);
            ar5 = findViewById(R.id.ar5);
            ar16 = findViewById(R.id.ar16);
        }

        //noinspection SuspiciousNameCombination
        bitmap = Bitmap.createBitmap(getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().widthPixels, Bitmap.Config.ARGB_8888);
        canvas = new Canvas(bitmap);
        size = sizeSlider.getValue() / 100;
        x = canvas.getWidth() / 2f;
        y = canvas.getHeight() / 2f;
        textPaint = new TextPaint();
        textPaint.setTextSize(canvas.getWidth() * size);

        setArraysReady();
        eRec.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        eAdapter = new EAdapter(this, eArrayList);
        eAdapter.setClickListener(this);
        eRec.setAdapter(eAdapter);

        pickBackColor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                BubbleFlag bubbleFlag = new BubbleFlag(JapaneseEmojiToPNGActivity.this);
                bubbleFlag.setFlagMode(FlagMode.FADE);
                ColorPickerDialog.Builder pickerDialog = new ColorPickerDialog.Builder(JapaneseEmojiToPNGActivity.this)
                        .setTitle("Pick Color")
                        .setPositiveButton(getString(R.string.confirm),
                                new ColorEnvelopeListener() {
                                    @Override
                                    public void onColorSelected(ColorEnvelope envelope, boolean fromUser) {
                                        backColor = "#" + envelope.getHexCode();
                                        refreshView(x, y);
                                    }
                                })
                        .setNegativeButton(getString(R.string.cancel),
                                new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialogInterface, int i) {
                                        dialogInterface.dismiss();
                                    }
                                })
                        .setBottomSpace(12);// set a bottom space between the last slidebar and buttons.
                pickerDialog.getColorPickerView().setFlagView(bubbleFlag);
                pickerDialog.show();
            }
        });
        sizeSlider.addOnChangeListener(new Slider.OnChangeListener() {
            @Override
            public void onValueChange(@NonNull Slider slider, float value, boolean fromUser) {
                size = slider.getValue() / 100;
                textPaint.setTextSize(canvas.getWidth() * size);
                refreshView(x, y);
            }
        });
        pickEmojiColor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                BubbleFlag bubbleFlag = new BubbleFlag(JapaneseEmojiToPNGActivity.this);
                bubbleFlag.setFlagMode(FlagMode.FADE);
                ColorPickerDialog.Builder pickerDialog = new ColorPickerDialog.Builder(JapaneseEmojiToPNGActivity.this)
                        .setTitle("Pick Color")
                        .setPositiveButton(getString(R.string.confirm),
                                new ColorEnvelopeListener() {
                                    @Override
                                    public void onColorSelected(ColorEnvelope envelope, boolean fromUser) {
                                        emojiColor = "#" + envelope.getHexCode();
                                        refreshView(x, y);
                                    }
                                })
                        .setNegativeButton(getString(R.string.cancel),
                                new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialogInterface, int i) {
                                        dialogInterface.dismiss();
                                    }
                                })
                        .setBottomSpace(12);// set a bottom space between the last slidebar and buttons.
                pickerDialog.getColorPickerView().setFlagView(bubbleFlag);
                pickerDialog.show();
            }
        });
        ar1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //noinspection SuspiciousNameCombination
                bitmap = Bitmap.createBitmap(getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().widthPixels, Bitmap.Config.ARGB_8888);
                canvas = new Canvas(bitmap);
                x = canvas.getWidth() / 2f;
                y = canvas.getHeight() / 2f;
                refreshView(x, y);
            }
        });
        ar4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                bitmap = Bitmap.createBitmap(getResources().getDisplayMetrics().widthPixels, (getResources().getDisplayMetrics().widthPixels / 4) * 5, Bitmap.Config.ARGB_8888);
                canvas = new Canvas(bitmap);
                x = canvas.getWidth() / 2f;
                y = canvas.getHeight() / 2f;
                refreshView(x, y);
            }
        });
        ar9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                bitmap = Bitmap.createBitmap(getResources().getDisplayMetrics().widthPixels, (getResources().getDisplayMetrics().widthPixels / 9) * 16, Bitmap.Config.ARGB_8888);
                canvas = new Canvas(bitmap);
                x = canvas.getWidth() / 2f;
                y = canvas.getHeight() / 2f;
                refreshView(x, y);
            }
        });
        ar5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                bitmap = Bitmap.createBitmap(getResources().getDisplayMetrics().widthPixels, (getResources().getDisplayMetrics().widthPixels / 5) * 4, Bitmap.Config.ARGB_8888);
                canvas = new Canvas(bitmap);
                x = canvas.getWidth() / 2f;
                y = canvas.getHeight() / 2f;
                refreshView(x, y);
            }
        });
        ar16.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                bitmap = Bitmap.createBitmap(getResources().getDisplayMetrics().widthPixels, (getResources().getDisplayMetrics().widthPixels / 16) * 9, Bitmap.Config.ARGB_8888);
                canvas = new Canvas(bitmap);
                x = canvas.getWidth() / 2f;
                y = canvas.getHeight() / 2f;
                refreshView(x, y);
            }
        });

        previewIMG.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        return true;
                    case MotionEvent.ACTION_MOVE:
                    case MotionEvent.ACTION_UP:
                        x = (bitmap.getWidth() * event.getX()) / previewIMG.getWidth();
                        y = (bitmap.getHeight() * event.getY()) / previewIMG.getHeight();
                        refreshView(x, y);
                        break;
                }
                return false;
            }
        });

        doneSticker.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new AddToStickers().execute();
            }
        });

        refreshView(x, y);
    }

    void refreshView(float x, float y) {
        bitmap.eraseColor(Color.TRANSPARENT);
        canvas.drawColor(Color.parseColor(backColor));
        textPaint.setColor(Color.parseColor(emojiColor));
        Rect bounds = new Rect();
        textPaint.getTextBounds(e, 0, e.length(), bounds);
        canvas.drawText(e, x - (bounds.width() / 2f), y + (bounds.height() / 2f), textPaint);
        previewIMG.setImageBitmap(bitmap);
    }

    private void setArraysReady() {
        List<String> popularList = Arrays.asList(
                "◕‿◕", "(•‿•)", "㋡", "乂‿乂", "(✾♛‿♛)", ":)", "ヅ", "^̮^", "◕‿↼", "ʘ‿ʘ", "✪‿✪", "ಠ‿↼", "(ˆ⌣ˆԅ)", "･ᴗ･", "(✪‿✩)", "മ◡മ", "◉‿◉", "≖‿≖", "＾ｖ＾", "＾ω＾", "ꉺᗜꉺ", "◙‿◙", "⊂◉‿◉つ", "◑‿◐", "(─‿─)", "(•‿•)", "(¬‿¬)", "（ꉺ౪ꉺ）", "｡^‿^｡", "´･ᴗ･`", "(ᗒᗨᗕ)", "♪˙‿˙♫♪", "￣‿￣", "❐‿❑", "ಥ﹏ಥ", "•́︿•̀", ":(", "∩︵∩", "(๑◕︵◕๑)", "ب_ب",
                "థ౪థ", "乂︵乂", "*︵*", "+︵+", "'︵'", "ꐠ", "ꐡ", "ꆤ︵ꆤ", "ಠ╭╮ಠ", "个_个", "◉︵◉", "◔̯◔", "◔̯◔", "T⌓T", "༼ಢ_ಢ༽", "༼☯﹏☯༽", "(ಥ﹏ಥ)", "ಠﭛಠ", "(ಥ_ʖಥ)", "ó﹏ò", "أ‿أ", "╥﹏╥", "༼☯﹏☯༽", "❐︵❑", "(⋟﹏⋞)", "(ó﹏ò｡)",
                "ʕథ౪థʔ", "￣￢￣", "^￢^", "x︵x", "┻︵┻", "♥‿♥", "❀◕‿◕❀", "❁◕‿◕❁", "(♥ω♥ ) ~♪", "٩(♡ε♡ )۶", "(♥Ő‿Ő)", "(◕ᴥ◕)", "(✿╹◡╹)", "(♥O♥)", "(♥ω♥*)", "✿♥‿♥✿", "(๑♡⌓♡๑)♥", "（♥￫ｏ￩♥）", "♡´･ᴗ･`♡", "(◕‿-)♥",
                "(-‿-)♥", "(☼◡☼)♥", "(♡~♡)", "(✵.✵)♥", "(⍟-⍟)♥", "✿♥‿♥✿", "♡‿♡", "♡ඩ⌔ඩ♡", "˖◛⁺⑅♡", "o♡o", "ƪ(♥ﻬ♥)ʃ", "ღ˘⌣˘ღ", "(๑♡3♡๑)", "⊂♡⌂♡⊃", "(✿ ♥‿♥)", "⊆♥_㇁♥⊇", "♡∀♡", "w(°ｏ°)w", "ヽ(°〇°)ﾉ", "Σ(O_O)", "Σ(°ロ°)", "(⊙_⊙)", "(o_O)", "(O.O)", "ȏ.̮ȏ", "ὃ", "ටᆼට", "(^Ｏ^)～♪♪", "͡° ͜ʖ ͡°", "° ʖ̯ ͡°", "° ͟ʖ ͡°",
                " ͡ᵔ ͜ʖ ͡ᵔ", " •́ _ʖ •̀", " ఠ ͟ʖ ఠ", " ͡ಠ ʖ̯ ͡ಠ", "ಠ ʖ̯ ಠ", "ಠ ͜ʖ ಠ", " ಥ ʖ̯ ಥ", " ͡• ͜ʖ ͡• ", "･ิ ͜ʖ ･ิ", "( ͡ ͜ʖ ͡ )", "(≖ ͜ʖ≖)", "ʘ ʖ̯ ʘ", "ʘ ͟ʖ ʘ", "ʘ ͜ʖ ʘ", "(;´༎ຶٹ༎ຶ`)", "[̲̅$̲̅(̲̅ ͡° ͜ʖ ͡°̲̅)̲̅$̲̅]", "(͡~ ͜ʖ ͡°)", "( ͡ຈ ͜ʖ ͡ຈ)", "( o˘◡˘o) ┌iii┐", "(╬ಠ益ಠ)", "ƪ(♥ﻬ♥)ʃ",
                "(ღ˘⌣˘ღ)", "◔_◔", "●_●", "―⊂|=0ヘ(^^ )", "◕ᴥ◕", "ʕ•̀ ω •́ ʔ", "ʕ •̀ o •́ ʔ", "(ಠ o ಠ)¤=[]:::>", "♪˙‿˙♫♪", "︻┳═一", "︻┻┳══━一", "︻デ═一", "⊙０⊙", "✴=≡눈`︹´҂", "(︶｡︶✽)", "ʕ•ᴥ•ʔ", "ʕ·ᴥ·ʔ", "ʢᵕᴗᵕʡ", "ʕ◉ᴥ◉ʔ", "ʕ•̮͡•ʔ", "ʕ·ᴥ·ʔ", "=^∇^*=", "(ꅈꇅꅈ)", "(ꀄꀾꀄ)", "=ටᆼට=", "^.~", "ಠ‿↼"
                , ":)", "=/", ":(", "=\\", "3:)", ":o", ";‑)", "O_o", "o_O", "^o^", "◠‿◠", "ツ", ":‑)", ":]", "8)", "3:)", ":}", ";‑)", "=]", "-‿-", "=)", "^‿^", "◠‿◠", "ツ", ":')", ":‑,", ";D", "O:)", "}:‑)",
                "}:)", "o‿o", "0‿0", ".‿.", "*‿*", ":(", "=/", "=\\", ":‑(", ":[", "8(", "3:(", ":{", ":c", "=[", "=(", "^_^", ":×", ":<", ":.(", ":@",
                "D8", ":L", "=L", ":/", "',:-|", "</3", "・_・;", "ﾟдﾟ", "ﾟ⊿ﾟ", "*⌒*", "´◠`", ":^)", "B^D", "8D", ":*", ":-*", "0;^)", "<3", "✿◠‿◠", ":3", ":@", ":X", ":&", "',:-|", "~_~", "~o~", "`ヘ´", "O_o",
                "o_O", ".-.", "・へ・", "*◠*", ":7", ":'(", ".×.", "*x*", ":#", "%(", "O_o", "o_O", "^o^", "!(", ":'c", "</3", ">.<", ">_<", "・.・",
                ",(", "メ(", "＾◇＾", "^O^", ".-.", ".◠.", "✿o✿", "✿‿✿", "oO", "UwU", "旦~", "･ω･", "ﾟヮﾟ", "⌒▽⌒", "(-_-)zzz", ":Þ", ":‑Þ", "*<|:‑)", "><(((*>", "°.°", "◕ヮ◕", "(・・?", "(－‸ლ)", "◎o◎", "°O°", "☆彡", "●～*", "☆ミ", "<°)))彡", ":9", "0x0", ">,", "<:",
                "❆", "✢", "❅", "♛", "♚", "❣", "ღ", "☯", "☭", "➳", "♡", "☪", "ヅ", "ツ", "❦", "❧", "♡", "۵", "卐", "‽", "✍", "☬", "☸", "♆", "☥", "✁", "✃", "✣",
                "❈", "❆", "❉", "❂", "♘", "⚘", "ᵑ", "☄", "☾", "☽", "❋", "⊙", "⇴", "ᵆ", "↺", "✿", "↻", "⇱", "⇲", "⇷", "⇸", "⇜", "⇝", "✾", "∰", "☢", "ᶾ", "❁", "✎", "❅", "ᶨ", "ᶬ", "ᵜ", "ᵡ", "ᴽ", "₪", "៛", "♠", "♝", "⤟", "⤠", "⍨", "⬿", "⤳", "☫", "ლ", "ও", "〥", "〠",
                "ꐠ", "⍣", "ㅭ", "ℰ", "ℋ", "༄", "ㄻ", "\uD835\uDD86", "\uD835\uDD87", "\uD835\uDD88", "\uD835\uDD89", "\uD835\uDD8A", "\uD835\uDD8B", "\uD835\uDD8C", "\uD835\uDD8D", "\uD835\uDD8E", "\uD835\uDD8F", "\uD835\uDD90", "\uD835\uDD91", "\uD835\uDD92", "\uD835\uDD93", "\uD835\uDD94", "\uD835\uDD95", "\uD835\uDD96", "\uD835\uDD97", "\uD835\uDD98", "\uD835\uDD99", "\uD835\uDD9A", "\uD835\uDD9B", "\uD835\uDD9C", "\uD835\uDD9D", "\uD835\uDD9E", "\uD835\uDD9F", "❥",
                "☃", "●", "☀", "❣", "☠", "☣", "✠", "✧", "✮", "✯", "𓏢", "𝄢", "𝄡", "𝄞", "༄", "࿓", "§", "⌂", "⌘", "⌥", "♋", "♈", "♅", "༝", "྾", "☙", "𓀁", "𓀖", "𓀿", "𓁀", "𓁲", "𓂀", "𓁿", "𓁾", "𓁼", "₿", "៛", "﹞", "﹝", "⸘", "ㆀ", "㋿",
                "㊰", "㊯", "㊋", "㊘", "㊨", "㊦", "㊥", "㊮", "㊭", "ξ", "𝝅", "ₔ", "°", "Ω", "𓆚", "𓆙", "𓆗", "𓆘", "𓅊", "✜", "☸", "𓆈", "𓆕", "𓅋", "𓇻", "ꕥ", "𓇼", "⚘", "𓇣", "𓇛", "𓇑");
        eArrayList.addAll(popularList);
    }

    @Override
    public void onItemClick(View view, int position) {
        e = eArrayList.get(position);
        refreshView(x, y);
    }

    @Override
    public void onBackPressed() {
        Dialog dialog = new Dialog(this, R.style.WideDialog);
        dialog.setContentView(R.layout.exit_dialog);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
        dialog.findViewById(R.id.exit).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        dialog.findViewById(R.id.cancel).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }

    public class AddToStickers extends AsyncTask<Void, Void, Void> {
        boolean saved = true;
        String errorMsg = "";
        Dialog dialog;

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            dialog = new Dialog(JapaneseEmojiToPNGActivity.this, R.style.WideDialog);
            dialog.setContentView(R.layout.load_dialog);
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
            dialog.setCancelable(false);
            dialog.show();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                File file = new File(getApplicationInfo().dataDir + File.separator + "stickers.txt");
                if (!file.exists()) {
                    file = new File(getApplicationInfo().dataDir, "stickers.txt");
                    PrintWriter writer = new PrintWriter(file, "UTF-8");
                    writer.println("/*Stickers file *EasyMoji*");
                    writer.append("/*width&height&backgroundColor&emoji&emojiColor&size&x&y");
                    writer.close();
                }
                Writer writer = new BufferedWriter(new FileWriter(file, true));
                writer.append("\n/*new sticker\n");
                writer.append(String.valueOf(bitmap.getWidth())).append("&").append(String.valueOf(bitmap.getHeight())).append("&").append(backColor).append("&").append(e).append("&").append(emojiColor).append("&").append(String.valueOf(size)).append("&").append(String.valueOf(x)).append("&").append(String.valueOf(y));
                writer.flush();
                writer.close();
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
            if (saved)
                Toast.makeText(JapaneseEmojiToPNGActivity.this, "Added to stickers" + errorMsg, Toast.LENGTH_LONG).show();
            else
                Toast.makeText(JapaneseEmojiToPNGActivity.this, "Failed to add to stickers => " + errorMsg, Toast.LENGTH_LONG).show();
        }
    }
}
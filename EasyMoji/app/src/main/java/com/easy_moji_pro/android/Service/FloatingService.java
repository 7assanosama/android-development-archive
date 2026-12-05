package com.easy_moji_pro.android.Service;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.os.Build;
import android.os.IBinder;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.core.app.NotificationCompat;

import com.easy_moji_pro.android.Activityes.ZaghrafaActivity;
import com.easy_moji_pro.android.MainActivity;
import com.easy_moji_pro.android.R;
import com.easy_moji_pro.android.adabters.FloatEmojiAdabter;
import com.easy_moji_pro.android.codes.PrefMange;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FloatingService extends Service {
    public static final String CHANNEL_ID = "ForegroundServiceChannel";

    ArrayList<String> textEmoji = new ArrayList<>();
    ArrayList<String> symbols = new ArrayList<>();
    ArrayList<String> jabanEmoji = new ArrayList<>();

    private WindowManager mWindowManager;
    private View mFloatingView, expandedView, vExpanded, listLayout;
    private CardView collapsedView, expanded_card;
    private ImageView collapsedLogo, i1, i2, i3, i4, i5, closeList;
    private ListView listView;
    private int LAYOUT_TYPE;

    public FloatingService() {
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @SuppressLint("ClickableViewAccessibility")
    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        PrefMange pref = new PrefMange(this);

        createNotificationChannel();

        PendingIntent pendingIntent;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            pendingIntent = PendingIntent.getActivity(this,
                    0, new Intent(this, getClass()).addFlags(
                            Intent.FLAG_ACTIVITY_SINGLE_TOP),
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_MUTABLE);
        }else {
            pendingIntent = PendingIntent.getActivity(this,
                    0, new Intent(this, getClass()).addFlags(
                            Intent.FLAG_ACTIVITY_SINGLE_TOP),
                    PendingIntent.FLAG_UPDATE_CURRENT);
        }

        Notification notification = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setContentTitle(getString(R.string.app_name))
                .setContentText(getString(R.string.notif_desc))
                .setSmallIcon(R.drawable.ic_icon)
                .setContentIntent(pendingIntent)
                .build();

        startForeground(1, notification);

        // View
        {
            mFloatingView = LayoutInflater.from(this).inflate(R.layout.floating_window, null);

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
                LAYOUT_TYPE = WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY;
            else
                LAYOUT_TYPE = WindowManager.LayoutParams.TYPE_TOAST;

            final WindowManager.LayoutParams params = new WindowManager.LayoutParams(
                    WindowManager.LayoutParams.WRAP_CONTENT,
                    WindowManager.LayoutParams.WRAP_CONTENT,
                    LAYOUT_TYPE,
                    WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
                    PixelFormat.TRANSLUCENT);
            params.gravity = Gravity.CENTER | Gravity.START;
            params.x = 0;
            params.y = 0;

            //getting windows services and adding the floating view to it
            mWindowManager = (WindowManager) getSystemService(WINDOW_SERVICE);
            mWindowManager.addView(mFloatingView, params);

            //getting the collapsed and expanded view from the floating view
            collapsedView = mFloatingView.findViewById(R.id.collapse_view);
            collapsedLogo = mFloatingView.findViewById(R.id.collapse_logo);
            expandedView = mFloatingView.findViewById(R.id.expanded_view);
            vExpanded = mFloatingView.findViewById(R.id.vExpanded);
            expanded_card = mFloatingView.findViewById(R.id.expanded_card);
            listLayout = mFloatingView.findViewById(R.id.listLayout);
            i1 = mFloatingView.findViewById(R.id.i1);
            i2 = mFloatingView.findViewById(R.id.i2);
            i3 = mFloatingView.findViewById(R.id.i3);
            i4 = mFloatingView.findViewById(R.id.i4);
            i5 = mFloatingView.findViewById(R.id.i5);
            closeList = mFloatingView.findViewById(R.id.closeList);
            listView = mFloatingView.findViewById(R.id.floatList);

            //setup card
            try {
                // card1
                {
                    collapsedLogo.getLayoutParams().width = dpToPx(pref.getFloatingButtonSize(), this);
                    collapsedLogo.getLayoutParams().height = dpToPx(pref.getFloatingButtonSize(), this);
                    collapsedView.setRadius((float) pref.getFloatingButtonRadius());
                    collapsedView.setAlpha(pref.getFloatingButtonTransparency());
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                        collapsedView.getBackground().setTint(Color.parseColor(pref.getFloatingButtonBackgroundColor()));
                    } else {
                        collapsedView.setCardBackgroundColor(Color.parseColor(pref.getFloatingButtonBackgroundColor()));
                    }
                    collapsedLogo.setColorFilter(Color.parseColor(pref.getFloatingButtonIconColor()));
                }
                // card2
                {
                    i1.getLayoutParams().width = dpToPx((int) pref.getFloatingWindowSize(), this);
                    i1.getLayoutParams().height = dpToPx((int) pref.getFloatingWindowSize(), this);
                    i2.getLayoutParams().width = dpToPx((int) pref.getFloatingWindowSize(), this);
                    i2.getLayoutParams().height = dpToPx((int) pref.getFloatingWindowSize(), this);
                    i3.getLayoutParams().width = dpToPx((int) pref.getFloatingWindowSize(), this);
                    i3.getLayoutParams().height = dpToPx((int) pref.getFloatingWindowSize(), this);
                    i4.getLayoutParams().width = dpToPx((int) pref.getFloatingWindowSize(), this);
                    i4.getLayoutParams().height = dpToPx((int) pref.getFloatingWindowSize(), this);
                    i5.getLayoutParams().width = dpToPx((int) pref.getFloatingWindowSize(), this);
                    i5.getLayoutParams().height = dpToPx((int) pref.getFloatingWindowSize(), this);
                    expanded_card.setRadius((float) pref.getFloatingWindowRadius());
                    expanded_card.setCardElevation((float) pref.getFloatingWindowElev());
                    expanded_card.setAlpha(pref.getFloatingWindowTransparency());
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                        expanded_card.getBackground().setTint(Color.parseColor(pref.getFloatingWindowBackgroundColor()));
                    } else {
                        expanded_card.setCardBackgroundColor(Color.parseColor(pref.getFloatingWindowBackgroundColor()));
                    }
                }
            } catch (Exception e) {
                Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
            }

            setArraysReady();

            i1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    writeEmojiToGridView(FloatingService.this, listView, symbols);
                    vExpanded.setVisibility(View.GONE);
                    listLayout.setVisibility(View.VISIBLE);
                }
            });
            i2.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    writeEmojiToGridView(FloatingService.this, listView, textEmoji);
                    vExpanded.setVisibility(View.GONE);
                    listLayout.setVisibility(View.VISIBLE);
                }
            });
            i3.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    collapsedView.setVisibility(View.VISIBLE);
                    expandedView.setVisibility(View.GONE);
                }
            });
            i4.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    writeEmojiToGridView(FloatingService.this, listView, jabanEmoji);
                    vExpanded.setVisibility(View.GONE);
                    listLayout.setVisibility(View.VISIBLE);
                }
            });
            i5.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    startActivity(
                            new Intent(FloatingService.this, ZaghrafaActivity.class)
                                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
                }
            });

            closeList.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    vExpanded.setVisibility(View.VISIBLE);
                    listLayout.setVisibility(View.GONE);
                }
            });

            collapsedView.setOnTouchListener(new View.OnTouchListener() {
                @SuppressLint("ClickableViewAccessibility")
                private int initialX;
                private int initialY;
                private float initialTouchX;
                private float initialTouchY;

                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    if (isViewCollapsed()) {
                        switch (event.getAction()) {
                            case MotionEvent.ACTION_DOWN:
                                initialX = params.x;
                                initialY = params.y;
                                initialTouchX = event.getRawX();
                                initialTouchY = event.getRawY();
                                return true;
                            case MotionEvent.ACTION_UP:
                                if (event.getRawX() == initialTouchX && event.getRawY() == initialTouchY) {
                                    collapsedView.setVisibility(View.GONE);
                                    expandedView.setVisibility(View.VISIBLE);
                                }
                                return true;
                            case MotionEvent.ACTION_MOVE:
                                params.x = initialX + (int) (event.getRawX() - initialTouchX);
                                params.y = initialY + (int) (event.getRawY() - initialTouchY);
                                mWindowManager.updateViewLayout(mFloatingView, params);
                                return true;
                        }
                    }
                    return false;
                }
            });
            expanded_card.setOnTouchListener(new View.OnTouchListener() {
                private int initialX;
                private int initialY;
                private float initialTouchX;
                private float initialTouchY;

                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    if (!isViewCollapsed()) {
                        switch (event.getAction()) {
                            case MotionEvent.ACTION_DOWN:
                                initialX = params.x;
                                initialY = params.y;
                                initialTouchX = event.getRawX();
                                initialTouchY = event.getRawY();
                                return true;
                            case MotionEvent.ACTION_MOVE:
                                params.x = initialX + (int) (event.getRawX() - initialTouchX);
                                params.y = initialY + (int) (event.getRawY() - initialTouchY);
                                mWindowManager.updateViewLayout(mFloatingView, params);
                                return true;
                        }
                    }
                    return false;
                }
            });
        }
        return START_STICKY;
    }

    @Override
    public void onCreate() {
        super.onCreate();
    }

    private boolean isViewCollapsed() {
        return mFloatingView == null || mFloatingView.findViewById(R.id.collapse_view).getVisibility() == View.VISIBLE;
    }

    public static int dpToPx(int dp, Context context) {
        float density = context.getResources().getDisplayMetrics().density;
        return Math.round((float) dp * density);
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel serviceChannel = new NotificationChannel(
                    CHANNEL_ID,
                    "Foreground Service Channel",
                    NotificationManager.IMPORTANCE_DEFAULT
            );

            NotificationManager manager = getSystemService(NotificationManager.class);
            manager.createNotificationChannel(serviceChannel);
        }
    }

    private void writeEmojiToGridView(Context context, ListView listView, ArrayList<String> arrayList) {
        FloatEmojiAdabter adapter = new FloatEmojiAdabter(context, arrayList);
        listView.setAdapter(adapter);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                setClipboard(context, adapter.getEmoji(position));
                vExpanded.setVisibility(View.VISIBLE);
                listLayout.setVisibility(View.GONE);
            }
        });
    }

    private void setClipboard(Context context, String text) {
        try {
            ClipboardManager clipboard = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText(text, text);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(context, context.getString(R.string.copyDone), Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(context, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void setArraysReady() {
        List<String> textEmojiList = Arrays.asList(
                ":)", "=/", ":(", "=\\", "3:)", ":o", ";‑)", "O_o", "o_O", "^o^", "◠‿◠", "ツ", ":‑)", ":]", "8)", "3:)", ":}", ";‑)", "=]", "-‿-", "=)", "^‿^", "◠‿◠", "ツ", ":')", ":‑,", ";D", "O:)", "}:‑)",
                "}:)", "o‿o", "0‿0", ".‿.", "*‿*", ":(", "=/", "=\\", ":‑(", ":[", "8(", "3:(", ":{", ":c", "=[", "=(", "^_^", ":×", ":<", ":.(", ":@",
                "D8", ":L", "=L", ":/", "',:-|", "</3", "・_・;", "ﾟдﾟ", "ﾟ⊿ﾟ", "*⌒*", "´◠`", ":^)", "B^D", "8D", ":*", ":-*", "0;^)", "<3", "✿◠‿◠", ":3", ":@", ":X", ":&", "',:-|", "~_~", "~o~", "`ヘ´", "O_o",
                "o_O", ".-.", "・へ・", "*◠*", ":7", ":'(", ".×.", "*x*", ":#", "%(", "O_o", "o_O", "^o^", "!(", ":'c", "</3", ">.<", ">_<", "・.・",
                ",(", "メ(", "＾◇＾", "^O^", ".-.", ".◠.", "✿o✿", "✿‿✿", "oO", "UwU", "旦~", "･ω･", "ﾟヮﾟ", "⌒▽⌒", "(-_-)zzz", ":Þ", ":‑Þ", "*<|:‑)", "><(((*>", "°.°", "◕ヮ◕", "(・・?", "(－‸ლ)", "◎o◎", "°O°", "☆彡", "●～*", "☆ミ", "<°)))彡", ":9", "0x0", ">,", "<:");
        textEmoji.addAll(textEmojiList);

        List<String> symbolsList = Arrays.asList(
                "❆", "✢", "❅", "♛", "♚", "❣", "ღ", "☯", "☭", "➳", "♡", "☪", "ヅ", "ツ", "❦", "❧", "♡", "۵", "卐", "‽", "✍", "☬", "☸", "♆", "☥", "✁", "✃", "✣",
                "❈", "❆", "❉", "❂", "♘", "⚘", "ᵑ", "☄", "☾", "☽", "❋", "⊙", "⇴", "ᵆ", "↺", "✿", "↻", "⇱", "⇲", "⇷", "⇸", "⇜", "⇝", "✾", "∰", "☢", "ᶾ", "❁", "✎", "❅", "ᶨ", "ᶬ", "ᵜ", "ᵡ", "ᴽ", "₪", "៛", "♠", "♝", "⤟", "⤠", "⍨", "⬿", "⤳", "☫", "ლ", "ও", "〥", "〠",
                "ꐠ", "⍣", "ㅭ", "ℰ", "ℋ", "༄", "ㄻ", "\uD835\uDD86", "\uD835\uDD87", "\uD835\uDD88", "\uD835\uDD89", "\uD835\uDD8A", "\uD835\uDD8B", "\uD835\uDD8C", "\uD835\uDD8D", "\uD835\uDD8E", "\uD835\uDD8F", "\uD835\uDD90", "\uD835\uDD91", "\uD835\uDD92", "\uD835\uDD93", "\uD835\uDD94", "\uD835\uDD95", "\uD835\uDD96", "\uD835\uDD97", "\uD835\uDD98", "\uD835\uDD99", "\uD835\uDD9A", "\uD835\uDD9B", "\uD835\uDD9C", "\uD835\uDD9D", "\uD835\uDD9E", "\uD835\uDD9F", "❥",
                "☃", "●", "☀", "❣", "☠", "☣", "✠", "✧", "✮", "✯", "𓏢", "𝄢", "𝄡", "𝄞", "༄", "࿓", "§", "⌂", "⌘", "⌥", "♋", "♈", "♅", "༝", "྾", "☙", "𓀁", "𓀖", "𓀿", "𓁀", "𓁲", "𓂀", "𓁿", "𓁾", "𓁼", "₿", "៛", "﹞", "﹝", "⸘", "ㆀ", "㋿",
                "㊰", "㊯", "㊋", "㊘", "㊨", "㊦", "㊥", "㊮", "㊭", "ξ", "𝝅", "ₔ", "°", "Ω", "𓆚", "𓆙", "𓆗", "𓆘", "𓅊", "✜", "☸", "𓆈", "𓆕", "𓅋", "𓇻", "ꕥ", "𓇼", "⚘", "𓇣", "𓇛", "𓇑");
        symbols.addAll(symbolsList);

        List<String> jabanEmojiList = Arrays.asList(
                "◕‿◕", "(•‿•)", "㋡", "乂‿乂", "(✾♛‿♛)", ":)", "ヅ", "^̮^", "◕‿↼", "ʘ‿ʘ", "✪‿✪", "ಠ‿↼", "(ˆ⌣ˆԅ)", "･ᴗ･", "(✪‿✩)", "മ◡മ", "◉‿◉", "≖‿≖", "＾ｖ＾", "＾ω＾", "ꉺᗜꉺ", "◙‿◙", "⊂◉‿◉つ", "◑‿◐", "(─‿─)", "(•‿•)", "(¬‿¬)", "（ꉺ౪ꉺ）", "｡^‿^｡", "´･ᴗ･`", "(ᗒᗨᗕ)", "♪˙‿˙♫♪", "￣‿￣", "❐‿❑", "ಥ﹏ಥ", "•́︿•̀", ":(", "∩︵∩", "(๑◕︵◕๑)", "ب_ب",
                "థ౪థ", "乂︵乂", "*︵*", "+︵+", "'︵'", "ꐠ", "ꐡ", "ꆤ︵ꆤ", "ಠ╭╮ಠ", "个_个", "◉︵◉", "◔̯◔", "◔̯◔", "T⌓T", "༼ಢ_ಢ༽", "༼☯﹏☯༽", "(ಥ﹏ಥ)", "ಠﭛಠ", "(ಥ_ʖಥ)", "ó﹏ò", "أ‿أ", "╥﹏╥", "༼☯﹏☯༽", "❐︵❑", "(⋟﹏⋞)", "(ó﹏ò｡)",
                "ʕథ౪థʔ", "￣￢￣", "^￢^", "x︵x", "┻︵┻", "♥‿♥", "❀◕‿◕❀", "❁◕‿◕❁", "(♥ω♥ ) ~♪", "٩(♡ε♡ )۶", "(♥Ő‿Ő)", "(◕ᴥ◕)", "(✿╹◡╹)", "(♥O♥)", "(♥ω♥*)", "✿♥‿♥✿", "(๑♡⌓♡๑)♥", "（♥￫ｏ￩♥）", "♡´･ᴗ･`♡", "(◕‿-)♥",
                "(-‿-)♥", "(☼◡☼)♥", "(♡~♡)", "(✵.✵)♥", "(⍟-⍟)♥", "✿♥‿♥✿", "♱♡‿♡♰", "♡ඩ⌔ඩ♡", "˖◛⁺⑅♡", "o♡o", "ƪ(♥ﻬ♥)ʃ", "ღ˘⌣˘ღ", "(๑♡3♡๑)", "⊂♡⌂♡⊃", "(✿ ♥‿♥)", "⊆♥_㇁♥⊇", "♡∀♡", "w(°ｏ°)w", "ヽ(°〇°)ﾉ", "Σ(O_O)", "Σ(°ロ°)", "(⊙_⊙)", "(o_O)", "(O.O)", "ȏ.̮ȏ", "ὃ", "ටᆼට", "(^Ｏ^)～♪♪", "͡° ͜ʖ ͡°", "° ʖ̯ ͡°", "° ͟ʖ ͡°",
                " ͡ᵔ ͜ʖ ͡ᵔ", " •́ _ʖ •̀", " ఠ ͟ʖ ఠ", " ͡ಠ ʖ̯ ͡ಠ", "ಠ ʖ̯ ಠ", "ಠ ͜ʖ ಠ", " ಥ ʖ̯ ಥ", " ͡• ͜ʖ ͡• ", "･ิ ͜ʖ ･ิ", "( ͡ ͜ʖ ͡ )", "(≖ ͜ʖ≖)", "ʘ ʖ̯ ʘ", "ʘ ͟ʖ ʘ", "ʘ ͜ʖ ʘ", "(;´༎ຶٹ༎ຶ`)", "[̲̅$̲̅(̲̅ ͡° ͜ʖ ͡°̲̅)̲̅$̲̅]", "(͡~ ͜ʖ ͡°)", "( ͡ຈ ͜ʖ ͡ຈ)", "( o˘◡˘o) ┌iii┐", "(╬ಠ益ಠ)", "ƪ(♥ﻬ♥)ʃ",
                "(ღ˘⌣˘ღ)", "◔_◔", "●_●", "―⊂|=0ヘ(^^ )", "◕ᴥ◕", "ʕ•̀ ω •́ ʔ", "ʕ •̀ o •́ ʔ", "(ಠ o ಠ)¤=[]:::>", "♪˙‿˙♫♪", "︻┳═一", "︻┻┳══━一", "︻デ═一", "⊙０⊙", "✴=≡눈`︹´҂", "(︶｡︶✽)", "ʕ•ᴥ•ʔ", "ʕ·ᴥ·ʔ", "ʢᵕᴗᵕʡ", "ʕ◉ᴥ◉ʔ", "ʕ•̮͡•ʔ", "ʕ·ᴥ·ʔ", "=^∇^*=", "(ꅈꇅꅈ)", "(ꀄꀾꀄ)", "=ටᆼට=", "^.~", "ಠ‿↼");
        jabanEmoji.addAll(jabanEmojiList);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (mFloatingView != null) mWindowManager.removeView(mFloatingView);
    }
}
package com.easy_moji_pro.android.Activityes;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.GridView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.easy_moji_pro.android.R;
import com.easy_moji_pro.android.adabters.EmojiAdapter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class JapanesEmojiActivity extends AppCompatActivity {

    ArrayList<String> popular = new ArrayList<>();
    ArrayList<String> happy = new ArrayList<>();
    ArrayList<String> sad = new ArrayList<>();
    ArrayList<String> love = new ArrayList<>();
    ArrayList<String> wow = new ArrayList<>();
    ArrayList<String> faces = new ArrayList<>();
    ArrayList<String> other = new ArrayList<>();

    Button happyButton;
    Button sadButton;
    Button loveButton;
    Button wowButton;
    Button facesButton;
    Button otherButton;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_japanes_emoji);

        setArraysReady();

        writeEmojiToGridView(R.id.popularJapanesGrid, popular);
        writeEmojiToGridView(R.id.allJapanesGrid, happy);

        happyButton = findViewById(R.id.h);
        sadButton = findViewById(R.id.s);
        loveButton = findViewById(R.id.l);
        wowButton = findViewById(R.id.w);
        facesButton = findViewById(R.id.f);
        otherButton = findViewById(R.id.o);

        happyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                writeEmojiToGridView(R.id.allJapanesGrid, happy);
            }
        });
        sadButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                writeEmojiToGridView(R.id.allJapanesGrid, sad);
            }
        });
        loveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                writeEmojiToGridView(R.id.allJapanesGrid, love);
            }
        });
        wowButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                writeEmojiToGridView(R.id.allJapanesGrid, wow);
            }
        });
        facesButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                writeEmojiToGridView(R.id.allJapanesGrid, faces);
            }
        });
        otherButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                writeEmojiToGridView(R.id.allJapanesGrid, other);
            }
        });
    }

    private void setArraysReady() {
        List<String> popularList = Arrays.asList("◕‿◕", "눈_눈", "︶︹︺", "◉︵◉", "︻┳═一", "ಥ﹏ಥ", "◡﹏◡", "¬_¬", "•́︿•̀");
        popular.addAll(popularList);

        List<String> happyList = Arrays.asList("◕‿◕", "(•‿•)", "㋡", "乂‿乂", "(✾♛‿♛)", ":)", "ヅ", "^̮^", "◕‿↼", "ʘ‿ʘ", "✪‿✪", "ಠ‿↼", "(ˆ⌣ˆԅ)", "･ᴗ･", "(✪‿✩)", "മ◡മ", "◉‿◉", "≖‿≖", "＾ｖ＾", "＾ω＾", "ꉺᗜꉺ", "◙‿◙", "⊂◉‿◉つ", "◑‿◐", "(─‿─)", "(•‿•)", "(¬‿¬)", "（ꉺ౪ꉺ）", "｡^‿^｡", "´･ᴗ･`", "(ᗒᗨᗕ)", "♪˙‿˙♫♪", "￣‿￣", "❐‿❑");
        happy.addAll(happyList);

        List<String> sadList = Arrays.asList("ಥ﹏ಥ", "•́︿•̀", ":(", "∩︵∩", "(๑◕︵◕๑)", "ب_ب", "థ౪థ", "乂︵乂", "*︵*", "+︵+", "'︵'", "ꐠ", "ꐡ", "ꆤ︵ꆤ", "ಠ╭╮ಠ", "个_个", "◉︵◉", "◔̯◔", "◔̯◔", "T⌓T", "༼ಢ_ಢ༽", "༼☯﹏☯༽", "(ಥ﹏ಥ)", "ಠﭛಠ", "(ಥ_ʖಥ)", "ó﹏ò", "أ‿أ", "╥﹏╥", "༼☯﹏☯༽", "❐︵❑", "(⋟﹏⋞)", "(ó﹏ò｡)", "ʕథ౪థʔ", "￣￢￣", "^￢^", "x︵x", "┻︵┻");
        sad.addAll(sadList);

        List<String> loveList = Arrays.asList("♥‿♥", "❀◕‿◕❀", "❁◕‿◕❁", "(♥ω♥ ) ~♪", "٩(♡ε♡ )۶", "(♥Ő‿Ő)", "(◕ᴥ◕)", "(✿╹◡╹)", "(♥O♥)", "(♥ω♥*)", "✿♥‿♥✿", "(๑♡⌓♡๑)♥", "（♥￫ｏ￩♥）", "♡´･ᴗ･`♡", "(◕‿-)♥", "(-‿-)♥", "(☼◡☼)♥", "(♡~♡)", "(✵.✵)♥", "(⍟-⍟)♥", "✿♥‿♥✿", "♡‿♡", "♡ඩ⌔ඩ♡", "˖◛⁺⑅♡", "o♡o", "ƪ(♥ﻬ♥)ʃ", "ღ˘⌣˘ღ", "(๑♡3♡๑)", "⊂♡⌂♡⊃", "(✿ ♥‿♥)", "⊆♥_㇁♥⊇", "♡∀♡");
        love.addAll(loveList);

        List<String> wowList = Arrays.asList("w(°ｏ°)w", "ヽ(°〇°)ﾉ", "Σ(O_O)", "Σ(°ロ°)", "(⊙_⊙)", "(o_O)", "(O.O)", "ȏ.̮ȏ", "ὃ", "ටᆼට", "(^Ｏ^)～♪♪");
        wow.addAll(wowList);

        List<String> facesList = Arrays.asList("͡° ͜ʖ ͡°", "° ʖ̯ ͡°", "° ͟ʖ ͡°", " ͡ᵔ ͜ʖ ͡ᵔ", " •́ _ʖ •̀", " ఠ ͟ʖ ఠ", " ͡ಠ ʖ̯ ͡ಠ", "ಠ ʖ̯ ಠ", "ಠ ͜ʖ ಠ", " ಥ ʖ̯ ಥ", " ͡• ͜ʖ ͡• ", "･ิ ͜ʖ ･ิ", "( ͡ ͜ʖ ͡ )", "(≖ ͜ʖ≖)", "ʘ ʖ̯ ʘ", "ʘ ͟ʖ ʘ", "ʘ ͜ʖ ʘ", "(;´༎ຶٹ༎ຶ`)", "[̲̅$̲̅(̲̅ ͡° ͜ʖ ͡°̲̅)̲̅$̲̅]", "(͡~ ͜ʖ ͡°)", "( ͡ຈ ͜ʖ ͡ຈ)");
        faces.addAll(facesList);

        List<String> otherList = Arrays.asList("( o˘◡˘o) ┌iii┐", "(╬ಠ益ಠ)", "ƪ(♥ﻬ♥)ʃ", "(ღ˘⌣˘ღ)", "◔_◔", "●_●", "―⊂|=0ヘ(^^ )", "◕ᴥ◕", "ʕ•̀ ω •́ ʔ", "ʕ •̀ o •́ ʔ", "(ಠ o ಠ)¤=[]:::>", "♪˙‿˙♫♪", "︻┳═一", "︻┻┳══━一", "︻デ═一", "⊙０⊙", "✴=≡눈`︹´҂", "(︶｡︶✽)", "ʕ•ᴥ•ʔ", "ʕ·ᴥ·ʔ", "ʢᵕᴗᵕʡ", "ʕ◉ᴥ◉ʔ", "ʕ•̮͡•ʔ", "ʕ·ᴥ·ʔ", "=^∇^*=", "(ꅈꇅꅈ)", "(ꀄꀾꀄ)", "=ටᆼට=", "^.~", "ಠ‿↼");
        other.addAll(otherList);
    }

    private void writeEmojiToGridView(int id, ArrayList<String> arrayList) {
        RecyclerView recyclerView = findViewById(id);
        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(3, RecyclerView.VERTICAL));
        EmojiAdapter adapter = new EmojiAdapter(this, arrayList);
        adapter.setClickListener(new EmojiAdapter.ItemClickListener() {
            @Override
            public void onItemClick(int position) {
                setClipboard(JapanesEmojiActivity.this, arrayList.get(position));
            }
        });
        recyclerView.setAdapter(adapter);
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

}
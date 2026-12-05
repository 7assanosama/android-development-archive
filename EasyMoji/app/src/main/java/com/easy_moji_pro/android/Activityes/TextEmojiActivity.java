package com.easy_moji_pro.android.Activityes;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.easy_moji_pro.android.R;
import com.easy_moji_pro.android.adabters.EmojiAdapter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TextEmojiActivity extends AppCompatActivity {
    ArrayList<String> popular = new ArrayList<>();
    ArrayList<String> happy = new ArrayList<>();
    ArrayList<String> sad = new ArrayList<>();
    ArrayList<String> love = new ArrayList<>();
    ArrayList<String> angry = new ArrayList<>();
    ArrayList<String> pain = new ArrayList<>();
    ArrayList<String> other = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_text_emoji);
        try {
            setArraysReady();

            writeEmojiToGridView(R.id.popularGrid, popular);
            writeEmojiToGridView(R.id.happyGrid, happy);
            writeEmojiToGridView(R.id.sadGrid, sad);
            writeEmojiToGridView(R.id.loveGrid, love);
            writeEmojiToGridView(R.id.angryGrid, angry);
            writeEmojiToGridView(R.id.painGrid, pain);
            writeEmojiToGridView(R.id.otherGrid, other);
        } catch (Exception e) {
        }
    }

    private void setArraysReady() {
        List<String> popularList = Arrays.asList(":)", "=/", ":(", "=\\", "3:)", ":o", ";‑)", "O_o", "o_O", "^o^", "◠‿◠", "ツ");
        popular.addAll(popularList);
        List<String> happyList = Arrays.asList(":)", ":‑)", ":]", "8)", "3:)", ":}", ";‑)", "=]", "-‿-", "=)", "^‿^", "◠‿◠", "ツ", ":')", ":‑,", ";D", "O:)", "}:‑)", "}:)", "o‿o", "0‿0", ".‿.", "*‿*");
        happy.addAll(happyList);
        List<String> sadList = Arrays.asList(":(", "=/", "=\\", ":‑(", ":[", "8(", "3:(", ":{", ":c", "=[", "=(", "^_^", ":×", ":<", ":.(", ":@", "D8", ":L", "=L", ":/", "',:-|", "</3", "・_・;", "ﾟдﾟ", "ﾟ⊿ﾟ", "*⌒*", "´◠`");
        sad.addAll(sadList);
        List<String> loveList = Arrays.asList(":^)", "B^D", "8D", ":*", ":-*", "0;^)", "<3", "✿◠‿◠", ":3");
        love.addAll(loveList);
        List<String> angryList = Arrays.asList(":@", ":X", ":&", "',:-|", "~_~", "~o~", "`ヘ´", "O_o", "o_O", ".-.", "・へ・");
        angry.addAll(angryList);
        List<String> painList = Arrays.asList("*◠*", ":7", ":'(", ".×.", "*x*", ":#", "%(", "O_o", "o_O", "^o^", "!(", ":'c", "</3", ">.<", ">_<", "・.・", ",(", "メ(");
        pain.addAll(painList);
        List<String> otherList = Arrays.asList("＾◇＾", "^O^", ".-.", ".◠.", "✿o✿", "✿‿✿", "oO", "UwU", "旦~", "･ω･", "ﾟヮﾟ", "⌒▽⌒", "(-_-)zzz", ":Þ", ":‑Þ", "*<|:‑)", "><(((*>", "°.°", "◕ヮ◕", "(・・?", "(－‸ლ)", "◎o◎", "°O°", "☆彡", "●～*", "☆ミ", "<°)))彡", ":9", "0x0", ">,", "<:");
        other.addAll(otherList);
    }

    private void writeEmojiToGridView(int id, ArrayList<String> arrayList) {
        RecyclerView recyclerView = findViewById(id);
        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(3, RecyclerView.VERTICAL));
        EmojiAdapter adapter = new EmojiAdapter(this, arrayList);
        adapter.setClickListener(new EmojiAdapter.ItemClickListener() {
            @Override
            public void onItemClick(int position) {
                setClipboard(TextEmojiActivity.this, arrayList.get(position));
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
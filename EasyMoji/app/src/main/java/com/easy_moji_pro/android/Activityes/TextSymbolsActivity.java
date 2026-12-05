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
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.easy_moji_pro.android.R;
import com.easy_moji_pro.android.adabters.EmojiAdapter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TextSymbolsActivity extends AppCompatActivity {
    ArrayList<String> popular = new ArrayList<>();
    ArrayList<String> symbols = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_text_symbols);

        setArraysReady();
        writeEmojiToGridView(this, R.id.popularSymbolsGrid, popular);
        writeEmojiToGridView(this, R.id.allSymbolsGrid, symbols);
    }

    private void setArraysReady() {
        List<String> popularList = Arrays.asList("ღ", "☭", "❦", "☬", "☥", "⚘", "ᵑ", "☄", "❋", "⊙", "〠", "ᵆ", "₪", "៛", "♠", "♝", "⍨", "☫");
        popular.addAll(popularList);
        List<String> symbolsList = Arrays.asList("❆", "✢", "❅", "♛", "♚", "❣", "ღ", "☯", "☭", "➳", "♡", "☪", "ヅ", "ツ", "❦", "❧", "♡", "۵", "卐", "‽", "✍", "☬", "☸", "♆", "☥", "✁", "✃", "✣", "❈", "❆", "❉", "❂", "♘", "⚘", "ᵑ", "☄", "☾", "☽", "❋", "⊙", "⇴", "ᵆ", "↺", "✿", "↻", "⇱", "⇲", "⇷", "⇸", "⇜", "⇝", "✾", "∰", "☢", "ᶾ", "❁", "✎", "❅", "ᶨ", "ᶬ", "ᵜ", "ᵡ", "ᴽ", "₪", "៛", "♠", "♝", "⤟", "⤠", "⍨", "⬿", "⤳", "☫", "ლ", "ও", "〥", "〠", "ꐠ", "⍣", "ㅭ", "ℰ", "ℋ", "༄", "ㄻ", "\uD835\uDD86", "\uD835\uDD87", "\uD835\uDD88", "\uD835\uDD89", "\uD835\uDD8A", "\uD835\uDD8B", "\uD835\uDD8C", "\uD835\uDD8D", "\uD835\uDD8E", "\uD835\uDD8F", "\uD835\uDD90", "\uD835\uDD91", "\uD835\uDD92", "\uD835\uDD93", "\uD835\uDD94", "\uD835\uDD95", "\uD835\uDD96", "\uD835\uDD97", "\uD835\uDD98", "\uD835\uDD99", "\uD835\uDD9A", "\uD835\uDD9B", "\uD835\uDD9C", "\uD835\uDD9D", "\uD835\uDD9E", "\uD835\uDD9F", "❥", "☃", "●", "☀", "❣", "☠", "☣", "✠", "✧", "✮", "✯", "𓏢", "𝄢", "𝄡", "𝄞", "༄", "࿓", "§", "⌂", "⌘", "⌥", "♋", "♈", "♅", "༝", "྾", "☙", "𓀁", "𓀖", "𓀿", "𓁀", "𓁲", "𓂀", "𓁿", "𓁾", "𓁼", "₿", "៛", "﹞", "﹝", "⸘", "ㆀ", "㋿", "㊰", "㊯", "㊋", "㊘", "㊨", "㊦", "㊥", "㊮", "㊭", "ξ", "𝝅", "ₔ", "°", "Ω", "𓆚", "𓆙", "𓆗", "𓆘", "𓅊", "✜", "☸", "𓆈", "𓆕", "𓅋", "𓇻", "ꕥ", "𓇼", "⚘", "𓇣", "𓇛", "𓇑");

        symbols.addAll(symbolsList);
    }

    private void writeEmojiToGridView(Context context, int id, ArrayList<String> arrayList) {
        RecyclerView recyclerView = findViewById(id);
        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(6, RecyclerView.VERTICAL));
        EmojiAdapter adapter = new EmojiAdapter(this, arrayList);
        adapter.setClickListener(new EmojiAdapter.ItemClickListener() {
            @Override
            public void onItemClick(int position) {
                setClipboard(TextSymbolsActivity.this, arrayList.get(position));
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
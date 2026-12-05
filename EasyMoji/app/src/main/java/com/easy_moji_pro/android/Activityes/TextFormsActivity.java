package com.easy_moji_pro.android.Activityes;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListView;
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

public class TextFormsActivity extends AppCompatActivity {
    ArrayList<String> popular = new ArrayList<>();
    ArrayList<String> forms = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_text_forms);

        setArraysReady();
        writeEmojiToGridView(popular);
        writeEmojiToListView(forms);
    }

    private void setArraysReady() {
        List<String> popularList = Arrays.asList("≪•◦ ◦•≫", "«დ‡ํ» «ํ‡დ»", "ऊ_» «_ऊ", "வணΨ Ψணவ", "⍅ ⍆", "║ ║♫");
        popular.addAll(popularList);
        List<String> formsList = Arrays.asList("⥌ ⥍", "·\u00AD» «\u00AD·", "⸦ ⸧", "~* *~", "⥈ ⥈", "·)› ‹(·", "⦓ ⦔", "⦕ ⦖", "\u00AD» «\u00AD", "⦂⦃ ⦄⦂", "⚚⚔⚚ ⚚⚔⚚", "⚛♥❯ ❮♥⚛", "⋩ ⌣ ⋨ ⋩ ⌢ ⋨", "⋊ ⋉", "⍅ ⍆", "°o.O O.o°", "⍨ ⍨", "☇☈ ღ", "㋡☇ 〤", "❃⇘ ⇙❃", "そ そ", "➶➶➶ ➶➶➶", "╚»★«╝ ╚»★«╝", "↫↫↫↫↫ ↬↬↬↬↬", "]|I{•------» «------•}I|[", "•´¯`•. .•´¯`•", "↤↤↤↤↤ ↦↦↦↦↦", "◦•●◉✿ ✿◉●•◦", "▀▄▀▄▀▄   ▄▀▄▀▄▀", "▌│█║▌║▌║ ║▌║▌║█│▌", "ıllıllı ıllıllı", "╰☆☆ ☆☆╮", "╰ ╮", "*•.¸♡ ♡¸.•*", "-·=»‡«=·- -·=»‡«=·-", "¯−ـ‗ऊ_» «_ऊ‗ـ−¯", "ஜ .¸¸ ﬗm mﬗ ¸¸. ஜ", "￼◊۩¯−ـ‗ ‗ـ−¯۩◊￼", "≺⨀⊱ ⊰⨀≻", "☾ ☽", "♧♢♡: :♡♢♧", "║ ║♫", "￼￼҉ਿ°●φ¸¸.» «.¸¸φ●°ੀ҉￼￼", "۩Ξ҈Ξ‗_Ψ Ψ_‗Ξ҈Ξ۩", "ツ】ઇ需 需ઇ【ツ", "♂♂l|][Ξ¯▪ ▪¯Ξ][|l♂♂", "╔╦══••✠• •✠••══╦╗", "╚╩══••✠• •✠••══╩╝", "•───≪•◦ ◦•≫───•", "══════ஜ ஜ══════", "━━━━◦ ◦━━━━", "≺⨀⦁━⦁⨀≻ ≺⨀⦁━⦁⨀≻", "⋘❈❁( )❁❈⋙", "⚘◉⚘≺ ≻⚘◉⚘", "••••••「 」••••••", "╰╮✾╭╯ ╰╮✾╭╯", "]¦•¦[ ]¦•¦[", "•´¯¥¯`• •´¯¥¯`•", "•^v^–[ ]–^v^•", "·°¯·• •·¯°·", "•·´¯°· ·°¯`·•", "ðº°˜ ˜°ºð", "•°o_O( )o_O°•", "● \u0984|[ೋી‗ ـ− −ـ ‗ીೋ]|\u0984 ●", "اْई‾־־−ـ…_‗ـ•ֺ •ـ‗_…ـ−־־‾ई", "Ξ҈Ξ»ـ.¸¸.Ϡ₡( )Ϡ₡.¸¸.ـ«Ξ҈Ξ", "₡Ξ҉ਿـ‗_ _‗ـੀ҉Ξ₡", "™®…ॐண҈ண−ـ‗_» «_‗ـ−ண҈ணॐ…®™", "҉ǁǁ|[თღண ணღთ]|ǁǁ҉", "ਊ҉Ξ‗_ _‗Ξ҉ਊ", "ǁ҈ǁǁǁ.¸¸ ¸¸.ǁǁǁ҈ǁ", "ೋਊೋΞ^¯−ـ‗_ _‗ـ−^¯Ξೋਊೋ", "҉ਿ−ـψ₡௬φ−ـ‗ ‗ـ− φ௬₡ψـ−ੀ҉", "™¤¼√…口.¸¸.¨✔¨™★ ★™¨✔¨.¸¸.口…√¼¤ ™", "°ˆ~*¤®‰«ô_° °_ô»‰®¤*~ˆ°", ".¸¸۝❝ ❝۝¸¸.", "ζζ…ΨΏΨஇ இ₯ΨΏΨ…ζζ", "¶Ξ……Ξღ ღΞ…ـ…Ξ¶", "§‰ண‰₪™Җ Җ™₪‰ண‰§", "¯−ـ‗ऊ_»ऋँ ऋँ«_ऊ‗ـ−¯", "۩۞Ξ…۝…Ξ۞۩ ۩Ξ…۝…Ξ۞۩", "ஜ.¸¸ﬗm mﬗ¸¸.ஜ", "₪∫∫∫∫∫.» «.∫∫∫∫₪≝", "₪۩ ۞…§۞ ۩₪» «₪۩ ۞§…۞ ۩₪", "ܔ҉ೋܔΞѽೋܔ ܔೋѽΞܔೋ҉ܔ", "҉ਿ°●φ¸¸.» «.¸¸φ●°ੀ҉", "₪Ξ_‗ـ▫♫‗=¨‾ ‾¨=‗♫▫ـ‗_Ξ₪", "আωשǁ¦[ઔ҉ਿআܔ.  .ܔআੀ҉ઔ]¦ǁשωআ", "_…ـ-*™£ £™*-ـ…_", "წ…℅……ঔღঔ…ੲੜ ੲੜ…ঔღঔ……℅…წ", "ணೋ Ѿ҉ਿـ‗φ φ‗ـੀ҉Ѿ ೋண", "‰«¾¼©•₪₪ ₪₪•©¾¼»‰", "‰™£ﭏ©…Щ‰™ ™‰Щ…©ﭏ£™‰", "§=½‰§®½‰±« »±‰®§‰=½§", "ღ.¸¸. .¸¸.ღ", "҈۩҈ ҈۩҈", "҉ਿ°●φ¸¸.» «.¸¸φ●°ੀ҉", "◊۩¯−ـ‗ ‗ـ−¯۩◊", "҉ਿ°●φ¸¸.»» ««.¸¸φ●°ੀ҉", "₪∫∫∫∫₪≈ ≈₪∫∫∫∫₪", "∫Ξ∫ᆻᆻ|[ ]|ᆻᆻ∫Ξ∫", "Ш¸¸Ψψ¯−ـ‗_φ φ_‗ـ−¯ψΨ¸¸Ш", "∫…Ξψ… …ψΞ…∫", "ツ】ઇ需 需ઇ【ツ", "₪▓Ξ❤Ξ»¯−ـ‗_ღ ღ_‗ـ−¯«Ξ❤Ξ二₪", "ﬗ▁▂▃▅★=【« »】=★▅▃▂▁ﬗ", "ǁ҈ǁǁǁ ǁǁǁ҈ǁ", "წღ҈۩இ۩ਝ» «ਝ۩இ۩҈ღწ", "ﬕൈೋ҉ೋ∫…Ϡ₡ Ϡ₡…ೋ҉ೋൈﬕ", "∆●∕●∕ઔણǁ¦ ¦ǁણઔ●∕●∕∆", "ண ♣‗_Ξ–ــ‗_ _‗ــ–Ξ_‗♣ண", "∫∫ॐ∫∫ﮯ∫ೋ∫ܔ ܔ∫ೋ∫ـﮯ∫∫ॐ∫∫", "█▓░▓█Δ█░▓█ █▓░█Δ█▓░▓█", "ணೋਿـ‗_φ φ_‗ـੀ ೋண", "Ϡ₡«დ‡ํ»[]़[]«ํ‡დ»", "™҉ ҉™", "●۩۝۩● ●۩۝۩●", "«ღ» «ღ»", "ҳ̸Ҳ̸ҳ ҳ̸Ҳ̸ҳ", "₪]¦[_ _]¦[₪", "™√∜ॠक ॠक∜√™", "°•][ ][°•", "வணΨ|=- -=|Ψணவ", "][Ξ҉Ξ_‗ـ−» «−ـ‗_Ξ҉Ξ][", "™ـاô§…» «…§ôلـ™", "҉ૐ°-_ _-°ૐ҉", "« ۩™ ™۩ »", "๑ஐ◄▓▒--> <--▒▓►ஐ๑", "ணண₡ ₡ணண", "☻_♂_۝_♂♫ ♂♫_۝_♂_Ψ", "▂▃▄▅-_ℳ卍 卍ℳ_-▅▄▃▂", "۩ ……۩|[… …]|۩…… ۩", "Ξ‰Ξ£ஊ‰ ‰ஊ£Ξ‰Ξ", "ৣ¯ˉ”—ـ…‗_●♥ ♥●_‗…ـ—“ˉ¯ৣ", "�۞Җ۞Җ�⋘ ⋙�Җ۞Җ۞�");
        forms.addAll(formsList);
    }

    private void writeEmojiToGridView(ArrayList<String> arrayList) {
        RecyclerView recyclerView = findViewById(R.id.popularFormsGrid);
        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, RecyclerView.VERTICAL));
        EmojiAdapter adapter = new EmojiAdapter(this, arrayList);
        adapter.setClickListener(new EmojiAdapter.ItemClickListener() {
            @Override
            public void onItemClick(int position) {
                setClipboard(TextFormsActivity.this, arrayList.get(position));
            }
        });
        recyclerView.setAdapter(adapter);
    }

    private void writeEmojiToListView(ArrayList<String> arrayList) {
        RecyclerView recyclerView = findViewById(R.id.allFormsList);
        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(1, RecyclerView.VERTICAL));
        EmojiAdapter adapter = new EmojiAdapter(this, arrayList);
        adapter.setClickListener(new EmojiAdapter.ItemClickListener() {
            @Override
            public void onItemClick(int position) {
                setClipboard(TextFormsActivity.this, arrayList.get(position));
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
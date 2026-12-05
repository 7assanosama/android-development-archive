package com.easy_moji_pro.android.adabters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.easy_moji_pro.android.R;

import java.util.ArrayList;

public class FloatEmojiAdabter extends ArrayAdapter<String> {

    private final Context context;
    private final ArrayList<String> emojiList;

    public FloatEmojiAdabter(@NonNull Context context, @NonNull ArrayList<String> objects) {
        super(context, R.layout.emoji_item, objects);
        this.context = context;
        this.emojiList = objects;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        convertView = LayoutInflater.from(context).inflate(R.layout.white_emoji_item, parent, false);
        TextView textView = convertView.findViewById(R.id.whiteEmojiTextView);
        textView.setText(emojiList.get(position));

        return convertView;
    }

    public String getEmoji(int i) {
        return emojiList.get(i);
    }
}

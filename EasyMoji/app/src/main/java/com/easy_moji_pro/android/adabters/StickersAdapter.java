package com.easy_moji_pro.android.adabters;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.recyclerview.widget.RecyclerView;

import com.easy_moji_pro.android.Activityes.StickersActivity;
import com.easy_moji_pro.android.R;

import java.util.List;

public class StickersAdapter extends RecyclerView.Adapter<StickersAdapter.ViewHolder> {

    private final List<StickersActivity.StickerModel> mData;
    private final LayoutInflater mInflater;
    private ItemClickListener mClickListener;

    public StickersAdapter(Activity context, List<StickersActivity.StickerModel> data) {
        this.mInflater = LayoutInflater.from(context);
        this.mData = data;
    }

    // inflates the row layout from xml when needed
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = mInflater.inflate(R.layout.s_item, parent, false);
        return new ViewHolder(view);
    }

    // binds the data to the TextView in each row
    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Bitmap bitmap = Bitmap.createBitmap(mData.get(position).getWidth(), mData.get(position).getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        bitmap.eraseColor(Color.TRANSPARENT);
        canvas.drawColor(Color.parseColor(mData.get(position).getBackColor()));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(canvas.getWidth() * mData.get(position).getSize());
        textPaint.setColor(Color.parseColor(mData.get(position).getEmojiColor()));
        Rect bounds = new Rect();
        textPaint.getTextBounds(mData.get(position).getEmoji(), 0, mData.get(position).getEmoji().length(), bounds);
        canvas.drawText(mData.get(position).getEmoji(), mData.get(position).getX() - (bounds.width() / 2f), mData.get(position).getY() + (bounds.height() / 2f), textPaint);
        holder.imageView.setImageBitmap(bitmap);
    }

    // total number of rows
    @Override
    public int getItemCount() {
        return mData.size();
    }

    // stores and recycles views as they are scrolled off screen
    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        ImageView imageView;

        ViewHolder(View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.iv);
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View view) {
            if (mClickListener != null) mClickListener.onItemClick(view, getAdapterPosition());
        }
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }

    // allows clicks events to be caught
    public void setClickListener(ItemClickListener itemClickListener) {
        this.mClickListener = itemClickListener;
    }

    // parent activity will implement this method to respond to click events
    public interface ItemClickListener {
        void onItemClick(View view, int position);
    }
}

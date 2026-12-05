package com.doyoyknow.androidPRO.adapters;

import android.app.Activity;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.doyoyknow.androidPRO.R;
import com.doyoyknow.androidPRO.models.ResultModel;

import java.util.ArrayList;

public class ResultAdapter extends RecyclerView.Adapter<ResultAdapter.ViewHolder> {
    Activity context;
    private final ArrayList<ResultModel> mData;
    private final LayoutInflater mInflater;

    private ItemClickListener mClickListener;


    public ResultAdapter(Activity context, ArrayList<ResultModel> data) {
        this.context = context;
        this.mInflater = LayoutInflater.from(context);
        this.mData = data;
    }


    // inflates the row layout from xml when needed
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = mInflater.inflate(R.layout.result_card_item, parent, false);
        return new ViewHolder(view);
    }

    // binds the data to the TextView in each row
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        if (!mData.get(holder.getAdapterPosition()).skip)
            if (mData.get(holder.getAdapterPosition()).result)
                holder.card.setCardBackgroundColor(Color.GREEN);
            else holder.card.setCardBackgroundColor(Color.RED);
        holder.txt.setText(String.valueOf(mData.get(holder.getAdapterPosition()).num));
        holder.card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mClickListener.onItemClick(holder.getAdapterPosition());
            }
        });
    }

    // total number of rows
    @Override
    public int getItemCount() {
        return mData.size();
    }

    // stores and recycles views as they are scrolled off screen
    public static class ViewHolder extends RecyclerView.ViewHolder {
        CardView card;
        TextView txt;

        ViewHolder(View itemView) {
            super(itemView);
            card = itemView.findViewById(R.id.card);
            txt = itemView.findViewById(R.id.txt);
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
        void onItemClick(int p);
    }
}

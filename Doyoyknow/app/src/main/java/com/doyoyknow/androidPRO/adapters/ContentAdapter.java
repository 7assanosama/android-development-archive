package com.doyoyknow.androidPRO.adapters;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.doyoyknow.androidPRO.R;
import com.doyoyknow.androidPRO.models.InfoModel;

import java.util.ArrayList;

public class ContentAdapter extends RecyclerView.Adapter<ContentAdapter.ViewHolder> {
    Activity context;
    private final ArrayList<InfoModel> mData;
    private final LayoutInflater mInflater;

    private ItemClickListener mClickListener;


    public ContentAdapter(Activity context, ArrayList<InfoModel> data) {
        this.context = context;
        this.mInflater = LayoutInflater.from(context);
        this.mData = data;
    }


    // inflates the row layout from xml when needed
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = mInflater.inflate(R.layout.info_item, parent, false);
        return new ViewHolder(view);
    }

    // binds the data to the TextView in each row
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.img.setImageResource(getImage(mData.get(holder.getAdapterPosition()).img));
        holder.title.setText(mData.get(holder.getAdapterPosition()).title);
        holder.shortDesc.setText(mData.get(holder.getAdapterPosition()).shortDesc);
        holder.readMore.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mClickListener.onItemClick(holder.getAdapterPosition(), getImage(mData.get(holder.getAdapterPosition()).img));
            }
        });
    }

    public void removeAt(int position) {
        mData.remove(position);
        notifyItemRemoved(position);
        notifyItemRangeChanged(position, mData.size());
    }

    // total number of rows
    @Override
    public int getItemCount() {
        return mData.size();
    }

    // stores and recycles views as they are scrolled off screen
    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView img;
        TextView title;
        TextView shortDesc;
        Button readMore;

        ViewHolder(View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.img);
            title = itemView.findViewById(R.id.title);
            shortDesc = itemView.findViewById(R.id.shortDesc);
            readMore = itemView.findViewById(R.id.readMore);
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
        void onItemClick(int p, int img);
    }

    int getImage(String img) {
        switch (img) {
            case "img1":
                return R.raw.img1;
            case "img2":
                return R.raw.img2;
            case "img3":
                return R.raw.img3;
            case "img4":
                return R.raw.img4;
            case "img5":
                return R.raw.img5;
            case "img6":
                return R.raw.img6;
            case "img7":
                return R.raw.img7;
            case "img8":
                return R.raw.img8;
            case "img9":
                return R.raw.img9;
            case "img10":
                return R.raw.img10;
            case "img11":
                return R.raw.img11;
            case "img12":
                return R.raw.img12;
            case "img13":
                return R.raw.img13;
            case "img14":
                return R.raw.img14;
            case "img15":
                return R.raw.img15;
            case "img16":
                return R.raw.img16;
            case "img17":
                return R.raw.img17;
            case "img18":
                return R.raw.img18;
            case "img19":
                return R.raw.img19;
            case "img20":
                return R.raw.img20;
            case "img21":
                return R.raw.img21;
            case "img22":
                return R.raw.img22;
            case "img23":
                return R.raw.img23;
            case "img24":
                return R.raw.img24;
            case "img25":
                return R.raw.img25;
            case "img26":
                return R.raw.img26;
            case "img27":
                return R.raw.img27;
            case "img28":
                return R.raw.img28;
            case "img29":
                return R.raw.img29;
            case "img30":
                return R.raw.img30;
            case "img31":
                return R.raw.img31;
            case "img32":
                return R.raw.img32;
            case "img33":
                return R.raw.img33;
            case "img34":
                return R.raw.img34;
            case "img35":
                return R.raw.img35;
            case "img36":
                return R.raw.img36;
            case "img37":
                return R.raw.img37;
            case "img38":
                return R.raw.img38;
            case "img39":
                return R.raw.img39;
            case "img40":
                return R.raw.img40;
            case "img41":
                return R.raw.img41;
            case "img42":
                return R.raw.img42;
            case "img43":
                return R.raw.img43;
            case "img44":
                return R.raw.img44;
            case "img45":
                return R.raw.img45;
            case "img46":
                return R.raw.img46;
            case "img47":
                return R.raw.img47;
            case "img48":
                return R.raw.img48;
            case "img49":
                return R.raw.img49;
            case "img50":
                return R.raw.img50;
            case "img51":
                return R.raw.img51;
            case "img52":
                return R.raw.img52;
            case "img53":
                return R.raw.img53;
            case "img54":
                return R.raw.img54;
            case "img55":
                return R.raw.img55;
            case "img56":
                return R.raw.img56;
            case "img57":
                return R.raw.img57;
            case "img58":
                return R.raw.img58;
            case "img59":
                return R.raw.img59;
            case "img60":
                return R.raw.img60;
            case "img61":
                return R.raw.img61;
            case "img62":
                return R.raw.img62;
            case "img63":
                return R.raw.img63;
            case "img64":
                return R.raw.img64;
            case "img65":
                return R.raw.img65;
            case "img66":
                return R.raw.img66;
            case "img67":
                return R.raw.img67;
            case "img68":
                return R.raw.img68;
            case "img69":
                return R.raw.img69;
            case "img70":
                return R.raw.img70;
            case "img71":
                return R.raw.img71;
            case "img72":
                return R.raw.img72;
            case "img73":
                return R.raw.img73;
            case "img74":
                return R.raw.img74;
            case "img75":
                return R.raw.img75;
            case "img76":
                return R.raw.img76;
            case "img77":
                return R.raw.img77;
            case "img78":
                return R.raw.img78;
            case "img79":
                return R.raw.img79;
            case "img80":
                return R.raw.img80;
            case "img81":
                return R.raw.img81;
            case "img82":
                return R.raw.img82;
            case "img83":
                return R.raw.img83;
            case "img84":
                return R.raw.img84;
            case "img85":
                return R.raw.img85;
            case "img86":
                return R.raw.img86;
            case "img87":
                return R.raw.img87;
            case "img88":
                return R.raw.img88;
            case "img89":
                return R.raw.img89;
            case "img90":
                return R.raw.img90;
            case "img91":
                return R.raw.img91;
            case "img92":
                return R.raw.img92;
            case "img93":
                return R.raw.img93;
            case "img94":
                return R.raw.img94;
            case "img95":
                return R.raw.img95;
            case "img96":
                return R.raw.img96;
            case "img97":
                return R.raw.img97;
            case "img98":
                return R.raw.img98;
            case "img99":
                return R.raw.img99;
            default:
                return R.raw.error;
        }
    }
}

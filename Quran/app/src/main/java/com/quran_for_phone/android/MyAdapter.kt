package com.quran_for_phone.android

import android.graphics.BitmapFactory
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import java.io.File

class MyAdapter(private val mData: ArrayList<File>) :
    RecyclerView.Adapter<MyAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view: View =
            if (PrefManger(parent.context).getViewType() == 1) LayoutInflater.from(parent.context)
                .inflate(
                    R.layout.page_item_ver,
                    parent,
                    false
                ) else LayoutInflater.from(parent.context)
                .inflate(R.layout.page_item_horiz, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = mData[position]
        holder.imageView.setImageBitmap(BitmapFactory.decodeFile(item.absolutePath))
    }

    override fun getItemCount(): Int {
        return mData.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val imageView = itemView.findViewById<ImageView>(R.id.p_i_img)
    }
}

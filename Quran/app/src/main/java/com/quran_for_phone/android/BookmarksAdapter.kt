package com.quran_for_phone.android

import android.app.Activity
import android.content.Context
import android.graphics.Bitmap
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView


class BookmarksAdapter(context: Activity, mData: ArrayList<Bitmap>, pages: ArrayList<Int>) :
    RecyclerView.Adapter<BookmarksAdapter.ViewHolder>() {
    var context: Context
    private val mData: ArrayList<Bitmap>
    private val pages: ArrayList<Int>
    private val mInflater: LayoutInflater
    private var mClickListener: ItemClickListener? = null

    init {
        this.context = context
        mInflater = LayoutInflater.from(context)
        this.mData = mData
        this.pages = pages
    }

    // inflates the row layout from xml when needed
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = mInflater.inflate(R.layout.bookmark_item, parent, false)
        return ViewHolder(view)
    }

    // binds the data to the TextView in each row
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.background.setImageBitmap(mData[position])
        holder.removeBookmark.setOnClickListener { v ->
            if (mClickListener != null) mClickListener!!.onItemClick(
                v,
                position,
                true
            )
        }
    }

    // total number of rows
    override fun getItemCount(): Int {
        return mData.size
    }

    // stores and recycles views as they are scrolled off screen
    inner class ViewHolder internal constructor(itemView: View) : RecyclerView.ViewHolder(itemView),
        View.OnClickListener {
        var background: ImageView
        var removeBookmark: Button

        init {
            background = itemView.findViewById(R.id.background)
            removeBookmark = itemView.findViewById(R.id.removeBookmark)
            itemView.setOnClickListener(this)
        }

        override fun onClick(view: View) {
            if (mClickListener != null) mClickListener!!.onItemClick(view, adapterPosition, false)
        }
    }

    override fun getItemViewType(position: Int): Int {
        return position
    }

    // allows clicks events to be caught
    fun setClickListener(itemClickListener: ItemClickListener?) {
        mClickListener = itemClickListener
    }

    // parent activity will implement this method to respond to click events
    interface ItemClickListener {
        fun onItemClick(view: View?, position: Int, remove: Boolean)
    }
}

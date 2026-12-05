package com.quran_for_phone.android

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.recyclerview.widget.RecyclerView

class IndexAdapter(private val mData: List<MainActivity.Soura>, private var onClick: OnClick) :
    RecyclerView.Adapter<IndexAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.index_item, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = mData[position]
        holder.button.text = "( ${position + 1} )   ${item.title}"
        holder.button.setOnClickListener {
            onClick.onClick(item.pageNum-1)
        }
    }

    override fun getItemCount(): Int {
        return mData.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val button: Button = itemView.findViewById(R.id.index_button)
    }

    interface OnClick {
        fun onClick(position: Int)
    }
}

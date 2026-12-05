package com.passwordgeneratorandsaver.android

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PassAdapter(private val mData: ArrayList<PasswordModel>, private var onClick: OnClick) :
    RecyclerView.Adapter<PassAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.title_item, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = mData[position]
        holder.textView.text = item.title
        holder.itemView.setOnClickListener {
            onClick.onClick(item.id)
        }
    }

    override fun getItemCount(): Int {
        return mData.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val textView: TextView = itemView.findViewById(R.id.passtitle)
    }

    interface OnClick {
        fun onClick(id: String)
    }
}

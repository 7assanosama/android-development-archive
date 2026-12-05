package com.the7otech.theplatform.adapters

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.the7otech.theplatform.R
import com.the7otech.theplatform.model.TeacherSocialLinkItemModel
import java.net.URI


class TeacherSocialLinkAdapter(
    private val context: Activity, private val data: ArrayList<TeacherSocialLinkItemModel>
) : RecyclerView.Adapter<TeacherSocialLinkAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.teacher_social_link_item, parent, false)

        return ViewHolder(view)
    }

    // binds the list items to a view
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val item = data[position]
        if (item.link != "") {
            val requestOptions = RequestOptions()
            requestOptions.placeholder(R.drawable.ic_downloading)
            requestOptions.error(R.drawable.ic_open_link)

            val uri = Uri.parse(item.link)
            var domain = uri.host
            if (domain == "wa.me") domain = "whatsapp.com"

            Glide.with(context)
                .load("https://www.google.com/s2/favicons?domain=https://$domain&sz=128")
                .apply(requestOptions).into(holder.linkFavicon)
        } else {
            holder.linkFavicon.setImageResource(R.drawable.ic_open_link)
        }

        holder.linkTitle.text = item.title

        holder.itemView.setOnClickListener {
            val i = Intent(Intent.ACTION_VIEW)
            i.setData(Uri.parse(item.link))
            context.startActivity(i)
        }

    }

    // return the number of the items in the list
    override fun getItemCount(): Int {
        return data.size
    }

    // Holds the views for adding it to image and text
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val linkFavicon: ImageView = itemView.findViewById(R.id.link_favicon)
        val linkTitle: TextView = itemView.findViewById(R.id.link_title)
    }
}
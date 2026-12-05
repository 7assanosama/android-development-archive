package com.the7otech.theplatform.adapters

import android.app.Activity
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.google.firebase.ktx.Firebase
import com.google.firebase.storage.ktx.storage
import com.the7otech.theplatform.R
import com.the7otech.theplatform.TeacherActivity
import com.the7otech.theplatform.model.OurTeachersItemModel


class OurTeachersItemAdapter(
    private val context: Activity, private val data: ArrayList<OurTeachersItemModel>
) : RecyclerView.Adapter<OurTeachersItemAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.our_teachers_item, parent, false)

        return ViewHolder(view)
    }

    // binds the list items to a view
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val item = data[position]
        if (item.img != "") {
            val requestOptions = RequestOptions()
            requestOptions.placeholder(R.drawable.ic_downloading)
            requestOptions.error(R.drawable.ic_user_vector)

            val storageRef = Firebase.storage.reference.child(item.img)
            storageRef.downloadUrl.addOnSuccessListener { uri ->
                Glide.with(context).load(uri).apply(requestOptions).into(holder.ourTeachersItemImg)
            }.addOnFailureListener {
                holder.ourTeachersItemImg.setImageResource(R.drawable.ic_user_vector)
            }
        } else {
            holder.ourTeachersItemImg.setImageResource(R.drawable.ic_user_vector)
        }

        holder.ourTeachersItemName.text = item.name

        holder.itemView.setOnClickListener {
            val i = Intent(context, TeacherActivity::class.java)
            i.putExtra("uid", item.uid)
            context.startActivity(i)
        }

    }

    // return the number of the items in the list
    override fun getItemCount(): Int {
        return data.size
    }

    // Holds the views for adding it to image and text
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ourTeachersItemImg: ImageView = itemView.findViewById(R.id.our_teachers_item_img)
        val ourTeachersItemName: TextView = itemView.findViewById(R.id.our_teachers_item_name)
    }
}
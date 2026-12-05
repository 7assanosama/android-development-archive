package com.the7otech.theplatform.adapters

import android.app.Activity
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.google.android.material.progressindicator.CircularProgressIndicator
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.QueryDocumentSnapshot
import com.google.firebase.ktx.Firebase
import com.google.firebase.storage.ktx.storage
import com.the7otech.theplatform.CourseActivity
import com.the7otech.theplatform.LessonActivity
import com.the7otech.theplatform.R
import kotlin.math.log


class CourseAdapter(
    private val context: Activity, private val data: ArrayList<QueryDocumentSnapshot>
) : RecyclerView.Adapter<CourseAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.lesson_item, parent, false)

        return ViewHolder(view)
    }

    // binds the list items to a view
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = data[position]
        if (item.get("videoThumbnail").toString() != "") {
            val storageRef = Firebase.storage.reference.child(item.get("videoThumbnail").toString())
            storageRef.downloadUrl.addOnSuccessListener { uri ->
                Glide.with(context).load(uri).into(holder.lessonVideoThumbnail)
            }
        }
        holder.lessonItemTitle.text = item.get("title").toString()
        holder.lessonItemShortDesc.text = item.get("shortDescription").toString()
        holder.lessonLoading.visibility = View.GONE
        holder.lessonLinearLayout.visibility = View.VISIBLE

        holder.itemView.setOnClickListener {
            val i = Intent(context, LessonActivity::class.java)
            i.putExtra("lesson", item.get("linkID").toString())
            context.startActivity(i)
        }
    }

    // return the number of the items in the list
    override fun getItemCount(): Int {
        return data.size
    }

    // Holds the views for adding it to image and text
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val lessonLoading: CircularProgressIndicator = itemView.findViewById(R.id.lesson_loading)
        val lessonLinearLayout: FrameLayout = itemView.findViewById(R.id.lessonLinearLayout)
        val lessonVideoThumbnail: ImageView = itemView.findViewById(R.id.lesson_video_thumbnail)
        val lessonItemTitle: TextView = itemView.findViewById(R.id.lesson_item_title)
        val lessonItemShortDesc: TextView = itemView.findViewById(R.id.lesson_item_short_desc)
    }
}
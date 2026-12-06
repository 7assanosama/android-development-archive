package com.the7otech.theplatform.adapters

import android.app.Activity
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.progressindicator.CircularProgressIndicator
import com.google.firebase.firestore.FirebaseFirestore
import com.the7otech.theplatform.CourseActivity
import com.the7otech.theplatform.R


class MyCoursesAdapter(
    private val context: Activity,
    private val db: FirebaseFirestore,
    private val data: ArrayList<String>
) : RecyclerView.Adapter<MyCoursesAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.course_item, parent, false)

        return ViewHolder(view)
    }

    // binds the list items to a view
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = data[position]

        try {
            db.collection("courses").document(item).get().addOnSuccessListener { course ->
                if (course.exists()) {
                    if (course.data?.get("enable") == false) {
                        db.collection("portfolio").document(course.data?.get("user").toString())
                            .get().addOnSuccessListener { portfolio ->
                                Log.d("osos", "onBindViewHolder: $portfolio")
                                if (portfolio.exists()) {
                                    holder.myCoursesTeacherName.text =
                                        portfolio.data?.get("portfolioName").toString()
                                } else {
                                    holder.myCoursesTeacherName.visibility = View.GONE
                                }
                            }.addOnFailureListener {
                                Log.d("osos", "onBindViewHolder: addOnFailureListener")
                                holder.myCoursesTeacherName.visibility = View.GONE
                            }
                        holder.myCoursesCourseLoading.visibility = View.GONE
                        holder.myCoursesCourseLinearlayout.visibility = View.VISIBLE
                        holder.myCoursesTeacherName.text =
                            context.getString(R.string.this_item_has_been_disabled_by_the_teacher)
                        holder.myCoursesCourseTitle.text =
                            context.getString(R.string.this_item_has_been_disabled_by_the_teacher)
                        holder.myCoursesCourseShortDesc.text = course.data?.get("title").toString()
                    } else {
                        db.collection("portfolio").document(course.data?.get("user").toString())
                            .get().addOnSuccessListener { portfolio ->
                                if (portfolio.exists()) {
                                    holder.myCoursesTeacherName.text =
                                        portfolio.data?.get("portfolioName").toString()
                                } else {
                                    holder.myCoursesTeacherName.visibility = View.GONE
                                }
                            }.addOnFailureListener {
                                holder.myCoursesTeacherName.visibility = View.GONE
                            }
                        holder.myCoursesCourseLoading.visibility = View.GONE
                        holder.myCoursesCourseLinearlayout.visibility = View.VISIBLE
                        holder.myCoursesCourseTitle.text = course.data?.get("title").toString()
                        holder.myCoursesCourseShortDesc.text =
                            course.data?.get("shortDescription").toString()
                        holder.itemView.setOnClickListener {
                            val i = Intent(context, CourseActivity::class.java)
                            i.putExtra("course", course.data?.get("linkID").toString())
                            i.putExtra("title", course.data?.get("title").toString())
                            i.putExtra(
                                "shortDescription", course.data?.get("shortDescription").toString()
                            )
                            i.putExtra("description", course.data?.get("description").toString())
                            context.startActivity(i)
                        }
                    }
                }

            }
        } catch (_: Exception) {
        }
    }

    // return the number of the items in the list
    override fun getItemCount(): Int {
        return data.size
    }

    // Holds the views for adding it to image and text
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val myCoursesCourseLoading: CircularProgressIndicator =
            itemView.findViewById(R.id.my_courses_course_loading)
        val myCoursesCourseLinearlayout: LinearLayout =
            itemView.findViewById(R.id.my_courses_courseLinearLayout)
        val myCoursesTeacherName: TextView = itemView.findViewById(R.id.my_courses_teacher_name)
        val myCoursesCourseTitle: TextView = itemView.findViewById(R.id.my_courses_course_title)
        val myCoursesCourseShortDesc: TextView =
            itemView.findViewById(R.id.my_courses_course_short_desc)
    }
}
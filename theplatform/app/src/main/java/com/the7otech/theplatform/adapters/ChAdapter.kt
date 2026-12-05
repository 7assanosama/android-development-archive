package com.the7otech.theplatform.adapters

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.the7otech.theplatform.R
import com.the7otech.theplatform.model.ExamChoosingQuestionModel
import com.the7otech.theplatform.model.TeacherSocialLinkItemModel
import java.net.URI


class ChAdapter(
    private val context: Activity, private val data: ArrayList<ExamChoosingQuestionModel>
) : RecyclerView.Adapter<ChAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.choosing_q_item, parent, false)

        return ViewHolder(view)
    }

    // binds the list items to a view
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = data[position]

        holder.chQ.text = item.q

        val values = arrayOf(item.a, item.fa, item.faa, item.faaa)
        val num = ArrayList<Int>()
        while (num.size < 4) {
            val i = (0..3).random()
            if (!num.contains(i)) {
                num.add(i)
            }
        }

        holder.chRadio1.text = values[num[0]]
        holder.chRadio2.text = values[num[1]]
        holder.chRadio3.text = values[num[2]]
        holder.chRadio4.text = values[num[3]]

        holder.chRadioGroup.setOnCheckedChangeListener { group, checkedId ->
            if (checkedId == R.id.chRadio1) {
                if (item.a == holder.chRadio1.text) {
                    holder.chRadio1.setTextColor(Color.GREEN)
                    holder.chRadio2.setTextColor(Color.GRAY)
                    holder.chRadio3.setTextColor(Color.GRAY)
                    holder.chRadio4.setTextColor(Color.GRAY)
                } else {
                    holder.chRadio1.setTextColor(Color.RED)
                }
            }

            if (checkedId == R.id.chRadio2) {
                if (item.a == holder.chRadio2.text) {
                    holder.chRadio2.setTextColor(Color.GREEN)
                    holder.chRadio1.setTextColor(Color.GRAY)
                    holder.chRadio3.setTextColor(Color.GRAY)
                    holder.chRadio4.setTextColor(Color.GRAY)
                } else {
                    holder.chRadio2.setTextColor(Color.RED)
                }
            }

            if (checkedId == R.id.chRadio3) {
                if (item.a == holder.chRadio3.text) {
                    holder.chRadio3.setTextColor(Color.GREEN)
                    holder.chRadio2.setTextColor(Color.GRAY)
                    holder.chRadio1.setTextColor(Color.GRAY)
                    holder.chRadio4.setTextColor(Color.GRAY)
                } else {
                    holder.chRadio3.setTextColor(Color.RED)
                }
            }

            if (checkedId == R.id.chRadio4) {
                if (item.a == holder.chRadio4.text) {
                    holder.chRadio4.setTextColor(Color.GREEN)
                    holder.chRadio2.setTextColor(Color.GRAY)
                    holder.chRadio3.setTextColor(Color.GRAY)
                    holder.chRadio1.setTextColor(Color.GRAY)
                } else {
                    holder.chRadio4.setTextColor(Color.RED)
                }
            }
        }
    }

    // return the number of the items in the list
    override fun getItemCount(): Int {
        return data.size
    }

    // Holds the views for adding it to image and text
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val chQ: TextView = itemView.findViewById(R.id.chQ)
        val chRadioGroup: RadioGroup = itemView.findViewById(R.id.chRadioGroup)
        val chRadio1: RadioButton = itemView.findViewById(R.id.chRadio1)
        val chRadio2: RadioButton = itemView.findViewById(R.id.chRadio2)
        val chRadio3: RadioButton = itemView.findViewById(R.id.chRadio3)
        val chRadio4: RadioButton = itemView.findViewById(R.id.chRadio4)
    }
}
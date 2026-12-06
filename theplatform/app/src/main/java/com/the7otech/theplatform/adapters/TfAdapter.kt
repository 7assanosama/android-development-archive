package com.the7otech.theplatform.adapters

import android.app.Activity
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.the7otech.theplatform.R
import com.the7otech.theplatform.model.ExamTrueAndFalseQuestionModel


class TfAdapter(
    private val context: Activity, private val data: ArrayList<ExamTrueAndFalseQuestionModel>
) : RecyclerView.Adapter<TfAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.true_and_false_q_item, parent, false)

        return ViewHolder(view)
    }

    // binds the list items to a view
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = data[position]

        holder.tfQ.text = item.q

        holder.tfRadioGroup.setOnCheckedChangeListener { group, checkedId ->
            if (checkedId == R.id.radio_true) {
                if (item.a) {
                    holder.radioTrue.setTextColor(Color.GREEN)
                    holder.radioFalse.setTextColor(Color.GRAY)
                } else {
                    holder.radioTrue.setTextColor(Color.RED)
                    holder.radioFalse.setTextColor(Color.GRAY)
                }
            } else {
                if (!item.a) {
                    holder.radioFalse.setTextColor(Color.GREEN)
                    holder.radioTrue.setTextColor(Color.GRAY)
                } else {
                    holder.radioFalse.setTextColor(Color.RED)
                    holder.radioTrue.setTextColor(Color.GRAY)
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
        val tfQ: TextView = itemView.findViewById(R.id.tfQ)
        val tfRadioGroup: RadioGroup = itemView.findViewById(R.id.tfRadioGroup)
        val radioTrue: RadioButton = itemView.findViewById(R.id.radio_true)
        val radioFalse: RadioButton = itemView.findViewById(R.id.radio_false)
    }
}
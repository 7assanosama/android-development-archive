package com.the7otech.theplatform

import android.app.Dialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.firebase.firestore.FirebaseFirestoreSettings
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.the7otech.theplatform.adapters.ChAdapter
import com.the7otech.theplatform.adapters.TfAdapter
import com.the7otech.theplatform.model.ExamChoosingQuestionModel
import com.the7otech.theplatform.model.ExamTrueAndFalseQuestionModel

class ExamActivity : AppCompatActivity() {
    private var chData = ArrayList<ExamChoosingQuestionModel>()
    private var tfData = ArrayList<ExamTrueAndFalseQuestionModel>()

    private lateinit var chAdapter: ChAdapter
    private lateinit var tfAdapter: TfAdapter

    private lateinit var topAppBar: MaterialToolbar

    private lateinit var examChRec: RecyclerView
    private lateinit var examTfRec: RecyclerView
    private lateinit var examLayout: LinearLayout
    private lateinit var examNoDataFound: LinearLayout

    private lateinit var dialog: Dialog
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_exam)

        topAppBar = findViewById(R.id.examAppBar)
        topAppBar.setNavigationOnClickListener {
            finish()
        }

        dialog = Dialog(this, R.style.WideDialog)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT));
        dialog.setContentView(R.layout.loading_dialog)
        dialog.setCancelable(false)
        dialog.show()

        try {
            examChRec = findViewById(R.id.examChRec)
            examTfRec = findViewById(R.id.examTfRec)
            examLayout = findViewById(R.id.exam_layout)
            examNoDataFound = findViewById(R.id.exam_no_data_found)

            val db = Firebase.firestore
            val settings = FirebaseFirestoreSettings.Builder().setPersistenceEnabled(false).build()
            db.firestoreSettings = settings

            examChRec.layoutManager = LinearLayoutManager(this)
            examTfRec.layoutManager = LinearLayoutManager(this)
            if (intent.extras?.getString("exam") != "") {
                db.collection("exams").document(intent.extras?.getString("exam").toString()).get()
                    .addOnSuccessListener { document ->
                        if (document.exists()) {
                            if (document.get("enable") == true) {
                                if (document.get("externalExam") == true) {
                                    val i = Intent(Intent.ACTION_VIEW)
                                    i.setData(Uri.parse(document.get("examLink").toString()))
                                    startActivity(i)
                                    finish()
                                } else {
                                    topAppBar.title = document.get("title").toString()
                                    findViewById<TextView>(R.id.exam_title).text =
                                        document.get("title").toString()
                                    findViewById<TextView>(R.id.exam_short_desc).text =
                                        document.get("shortDescription").toString()

                                    val ch: ArrayList<HashMap<*, *>> =
                                        document.get("ch") as ArrayList<HashMap<*, *>>
                                    for (q in ch) {
                                        chData.add(
                                            ExamChoosingQuestionModel(
                                                q = q["q"].toString(),
                                                a = q["a"].toString(),
                                                fa = q["fa"].toString(),
                                                faa = q["faa"].toString(),
                                                faaa = q["faaa"].toString(),
                                            )
                                        )
                                    }

                                    val tf: ArrayList<HashMap<*, *>> =
                                        document.get("tf") as ArrayList<HashMap<*, *>>
                                    for (q in tf) {
                                        tfData.add(
                                            ExamTrueAndFalseQuestionModel(
                                                q = q["q"].toString(),
                                                a = q["a"].toString().toBoolean(),
                                            )
                                        )
                                    }

                                    chAdapter = ChAdapter(this@ExamActivity, chData)
                                    examChRec.adapter = chAdapter

                                    tfAdapter = TfAdapter(this@ExamActivity, tfData)
                                    examTfRec.adapter = tfAdapter

                                    examLayout.visibility = View.VISIBLE
                                    dialog.dismiss()
                                }
                            } else {
                                examNoDataFound.visibility = View.VISIBLE
                            }
                        } else {
                            examNoDataFound.visibility = View.VISIBLE
                        }
                    }.addOnFailureListener { exception ->
                        dialog.dismiss()
                        MaterialAlertDialogBuilder(this).setTitle(getString(R.string.we_apologize_an_error_occurred))
                            .setMessage(exception.message).setCancelable(false)
                            .setNegativeButton(getString(R.string.try_again)) { _, _ ->
                                val i = intent
                                finish()
                                startActivity(i)
                            }.setPositiveButton(getString(R.string.contact_us)) { _, _ ->
                                startActivity(
                                    Intent(
                                        this@ExamActivity, ContactUsActivity::class.java
                                    )
                                )
                            }.show()
                    }
            }
        } catch (e: Exception) {
            Log.d("osos", "onCreate: ${e.message}")
            dialog.dismiss()
            MaterialAlertDialogBuilder(this).setTitle(getString(R.string.we_apologize_an_error_occurred))
                .setMessage(e.message).setCancelable(false)
                .setNegativeButton(getString(R.string.try_again)) { d, _ ->
                    d.dismiss()
                    val i = intent
                    finish()
                    startActivity(i)
                }.setPositiveButton(getString(R.string.contact_us)) { _, _ ->
                    startActivity(
                        Intent(
                            this@ExamActivity, ContactUsActivity::class.java
                        )
                    )
                }.show()
        }
    }
}
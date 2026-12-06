package com.the7otech.theplatform

import android.app.Dialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.FirebaseFirestoreSettings
import com.google.firebase.firestore.QueryDocumentSnapshot
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.the7otech.theplatform.adapters.CourseAdapter
import com.the7otech.theplatform.adapters.MyCoursesAdapter

class CourseActivity : AppCompatActivity() {
    private var readedQr = ArrayList<String>()
    private var data = ArrayList<QueryDocumentSnapshot>()
    private lateinit var adapter: CourseAdapter

    private lateinit var auth: FirebaseAuth
    private lateinit var currentUser: FirebaseUser

    private lateinit var topAppBar: MaterialToolbar

    private lateinit var courseRec: RecyclerView
    private lateinit var courseNoDataFound: LinearLayout

    private lateinit var dialog: Dialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_course)

        topAppBar = findViewById(R.id.courseAppBar)
        topAppBar.setNavigationOnClickListener {
            finish()
        }

        dialog = Dialog(this, R.style.WideDialog)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT));
        dialog.setContentView(R.layout.loading_dialog)
        dialog.setCancelable(false)
        dialog.show()

        try {
            courseRec = findViewById(R.id.course_rec)
            courseNoDataFound = findViewById(R.id.course_no_data_found)

            if (intent.extras?.getString("course") == null) {
                topAppBar.title = getString(R.string.my_courses)
                courseRec.visibility = View.GONE
                courseNoDataFound.visibility = View.VISIBLE
                dialog.dismiss()
                return
            }

            if (intent.extras?.getString("course") == "") {
                topAppBar.title = getString(R.string.my_courses)
                courseRec.visibility = View.GONE
                courseNoDataFound.visibility = View.VISIBLE
                dialog.dismiss()
                return
            }

            topAppBar.title = intent.extras?.getString("title")

            findViewById<TextView>(R.id.course_title).text = intent.extras?.getString("title")
            findViewById<TextView>(R.id.course_desc).text = intent.extras?.getString("description")

            FirebaseApp.initializeApp(this)
            // Initialize Firebase Auth
            auth = Firebase.auth
            if (auth.currentUser == null) {
                startActivity(Intent(this, SignActivity::class.java))
                finish()
            }
            currentUser = auth.currentUser!!

            val db = Firebase.firestore
            val settings = FirebaseFirestoreSettings.Builder().setPersistenceEnabled(false).build()
            db.firestoreSettings = settings

            courseRec.layoutManager = LinearLayoutManager(this)
            db.collection("readedQr").whereEqualTo("user", currentUser.uid).get()
                .addOnSuccessListener { documents ->
                    if (documents.size() == 0) {
                        courseRec.visibility = View.GONE
                        courseNoDataFound.visibility = View.VISIBLE
                        dialog.dismiss()
                    } else {
                        for (document in documents) {
                            if (document.get("currentViews").toString()
                                    .toInt() < document.get("numberOfViews").toString().toInt()
                            ) {
                                readedQr.add(document.get("lesson").toString())
                            }
                        }
                        if (readedQr.contains(intent.extras?.getString("course"))) {
                            db.collection("lessons")
                                .whereEqualTo("course", intent.extras?.getString("course")).get()
                                .addOnSuccessListener { documents ->
                                    if (documents.size() == 0) {
                                        courseRec.visibility = View.GONE
                                        courseNoDataFound.visibility = View.VISIBLE
                                        dialog.dismiss()
                                    } else {
                                        for (document in documents) {
                                            if (document.get("enable") == true) {
                                                data.add(document)
                                            }
                                        }
                                        adapter = CourseAdapter(this@CourseActivity, data)
                                        courseRec.adapter = adapter
                                        if (data.size == 0) {
                                            courseRec.visibility = View.GONE
                                            courseNoDataFound.visibility = View.VISIBLE
                                        }
                                        dialog.dismiss()
                                    }
                                }.addOnFailureListener { exception ->
                                    dialog.dismiss()
                                    MaterialAlertDialogBuilder(this).setTitle(getString(R.string.we_apologize_an_error_occurred))
                                        .setMessage(exception.message).setCancelable(false)
                                        .setNegativeButton(getString(R.string.try_again)) { _, _ ->
                                            val i = intent
                                            finish()
                                            startActivity(i)
                                        }
                                        .setPositiveButton(getString(R.string.contact_us)) { _, _ ->
                                            startActivity(
                                                Intent(
                                                    this@CourseActivity,
                                                    ContactUsActivity::class.java
                                                )
                                            )
                                        }.show()
                                }
                        } else {
                            db.collection("lessons")
                                .whereEqualTo("course", intent.extras?.getString("course")).get()
                                .addOnSuccessListener { documents ->
                                    if (documents.size() == 0) {
                                        courseRec.visibility = View.GONE
                                        courseNoDataFound.visibility = View.VISIBLE
                                        dialog.dismiss()
                                    } else {
                                        for (document in documents) {
                                            if (readedQr.contains(document.get("linkID"))) {
                                                if (document.get("enable") == true) {
                                                    data.add(document)
                                                }
                                            }
                                        }
                                        adapter = CourseAdapter(this@CourseActivity, data)
                                        courseRec.adapter = adapter
                                        if (data.size == 0) {
                                            courseRec.visibility = View.GONE
                                            courseNoDataFound.visibility = View.VISIBLE
                                        }
                                        dialog.dismiss()
                                    }
                                }.addOnFailureListener { exception ->
                                    dialog.dismiss()
                                    MaterialAlertDialogBuilder(this).setTitle(getString(R.string.we_apologize_an_error_occurred))
                                        .setMessage(exception.message).setCancelable(false)
                                        .setNegativeButton(getString(R.string.try_again)) { _, _ ->
                                            val i = intent
                                            finish()
                                            startActivity(i)
                                        }
                                        .setPositiveButton(getString(R.string.contact_us)) { _, _ ->
                                            startActivity(
                                                Intent(
                                                    this@CourseActivity,
                                                    ContactUsActivity::class.java
                                                )
                                            )
                                        }.show()
                                }
                        }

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
                                    this@CourseActivity, ContactUsActivity::class.java
                                )
                            )
                        }.show()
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
                            this@CourseActivity, ContactUsActivity::class.java
                        )
                    )
                }.show()
        }
    }
}
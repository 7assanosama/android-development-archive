package com.the7otech.theplatform

import android.app.Dialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.LinearLayout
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
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.the7otech.theplatform.adapters.MyCoursesAdapter

class MyCoursesActivity : AppCompatActivity() {
    private var data = ArrayList<String>()
    private lateinit var adapter: MyCoursesAdapter

    private lateinit var auth: FirebaseAuth
    private lateinit var currentUser: FirebaseUser

    private lateinit var topAppBar: MaterialToolbar

    private lateinit var myCoursesRec: RecyclerView
    private lateinit var myCoursesNoDataFound: LinearLayout

    private lateinit var dialog: Dialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_my_courses)

        topAppBar = findViewById(R.id.my_coursesAppBar)
        topAppBar.setNavigationOnClickListener {
            finish()
        }

        dialog = Dialog(this, R.style.WideDialog)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT));
        dialog.setContentView(R.layout.loading_dialog)
        dialog.setCancelable(false)
        dialog.show()

        try {
            myCoursesRec = findViewById(R.id.my_courses_rec)
            myCoursesNoDataFound = findViewById(R.id.my_courses_no_data_found)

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

            myCoursesRec.layoutManager = LinearLayoutManager(this)
            db.collection("readedQr").whereEqualTo("user", currentUser.uid).get()
                .addOnSuccessListener { documents ->
                    if (documents.size() == 0) {
                        myCoursesRec.visibility = View.GONE
                        myCoursesNoDataFound.visibility = View.VISIBLE
                        dialog.dismiss()
                    } else {
                        var done = 0;
                        for (document in documents) {
                            if (document.get("currentViews").toString()
                                    .toInt() < document.get("numberOfViews").toString().toInt()
                            ) {
                                db.collection("lessons").document(document.get("lesson").toString())
                                    .get().addOnSuccessListener { les ->
                                        done += 1
                                        if (les.exists()) {
                                            if (!data.contains(
                                                    les.get("course").toString()
                                                )
                                            ) data.add(
                                                les.get("course").toString()
                                            )
                                        } else {
                                            if (!data.contains(
                                                    document.get("lesson").toString()
                                                )
                                            ) data.add(
                                                document.get("lesson").toString()
                                            )
                                        }
                                        if (done == documents.size()) {
                                            adapter =
                                                MyCoursesAdapter(this@MyCoursesActivity, db, data)
                                            myCoursesRec.adapter = adapter
                                            if (data.size == 0) {
                                                myCoursesRec.visibility = View.GONE
                                                myCoursesNoDataFound.visibility = View.VISIBLE
                                            }
                                            dialog.dismiss()
                                        }
                                    }.addOnFailureListener {
                                        done += 1
                                        if (!data.contains(
                                                document.get("lesson").toString()
                                            )
                                        ) data.add(
                                            document.get("lesson").toString()
                                        )
                                        if (done == documents.size()) {
                                            adapter =
                                                MyCoursesAdapter(this@MyCoursesActivity, db, data)
                                            myCoursesRec.adapter = adapter
                                            if (data.size == 0) {
                                                myCoursesRec.visibility = View.GONE
                                                myCoursesNoDataFound.visibility = View.VISIBLE
                                            }
                                            dialog.dismiss()
                                        }
                                    }
                            } else {
                                done += 1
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
                                    this@MyCoursesActivity, ContactUsActivity::class.java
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
                            this@MyCoursesActivity, ContactUsActivity::class.java
                        )
                    )
                }.show()
        }
    }
}
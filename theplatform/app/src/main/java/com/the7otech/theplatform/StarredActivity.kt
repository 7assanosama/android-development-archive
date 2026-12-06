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
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FirebaseFirestoreSettings
import com.google.firebase.firestore.QueryDocumentSnapshot
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.the7otech.theplatform.adapters.CourseAdapter

class StarredActivity : AppCompatActivity() {
    private var data = ArrayList<QueryDocumentSnapshot>()
    private lateinit var adapter: CourseAdapter

    private lateinit var auth: FirebaseAuth
    private lateinit var currentUser: FirebaseUser

    private lateinit var topAppBar: MaterialToolbar

    private lateinit var starredRec: RecyclerView
    private lateinit var starredNoDataFound: LinearLayout

    private lateinit var dialog: Dialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_starred)

        topAppBar = findViewById(R.id.starredAppBar)
        topAppBar.setNavigationOnClickListener {
            finish()
        }

        dialog = Dialog(this, R.style.WideDialog)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT));
        dialog.setContentView(R.layout.loading_dialog)
        dialog.setCancelable(false)
        dialog.show()

        try {
            starredRec = findViewById(R.id.starred_rec)
            starredNoDataFound = findViewById(R.id.starred_no_data_found)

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

            starredRec.layoutManager = LinearLayoutManager(this)
            db.collection("starred").document(currentUser.uid).get()
                .addOnSuccessListener { document ->
                    val starredArray = document.get("starredArray") as ArrayList<*>
                    if (starredArray.size == 0) {
                        starredRec.visibility = View.GONE
                        starredNoDataFound.visibility = View.VISIBLE
                        dialog.dismiss()
                    } else {
                        for (star in starredArray) {
                            db.collection("lessons").whereEqualTo("linkID", star.toString()).get()
                                .addOnSuccessListener { x ->
                                    for (d in x) {
                                        data.add(d)
                                    }
                                    adapter = CourseAdapter(this@StarredActivity, data)
                                    starredRec.adapter = adapter
                                    if (data.size == 0) {
                                        starredRec.visibility = View.GONE
                                        starredNoDataFound.visibility = View.VISIBLE
                                    }
                                }
                        }
                        dialog.dismiss()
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
                            this@StarredActivity, ContactUsActivity::class.java
                        )
                    )
                }.show()
        }
    }
}
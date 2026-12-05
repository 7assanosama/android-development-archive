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
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.gms.tasks.OnCompleteListener
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.firebase.firestore.FirebaseFirestoreSettings
import com.google.firebase.firestore.QuerySnapshot
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.the7otech.theplatform.adapters.OurTeachersItemAdapter
import com.the7otech.theplatform.model.OurTeachersItemModel


class OurTeachersActivity : AppCompatActivity() {
    private var data = ArrayList<OurTeachersItemModel>()
    private lateinit var adapter: OurTeachersItemAdapter

    private lateinit var topAppBar: MaterialToolbar
    private lateinit var ourTeachersRec: RecyclerView
    private lateinit var ourTeachersNoDataFound: LinearLayout

    private lateinit var dialog: Dialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_our_teachers)
        topAppBar = findViewById(R.id.our_teachersAppBar)
        topAppBar.setNavigationOnClickListener {
            finish()
        }

        dialog = Dialog(this, R.style.WideDialog)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT));
        dialog.setContentView(R.layout.loading_dialog)
        dialog.setCancelable(false)
        dialog.show()

        try {
            ourTeachersRec = findViewById(R.id.our_teachers_rec)
            ourTeachersNoDataFound = findViewById(R.id.our_teachers_no_data_found)

            val db = Firebase.firestore
            val settings = FirebaseFirestoreSettings.Builder().setPersistenceEnabled(false).build()
            db.firestoreSettings = settings

            ourTeachersRec.layoutManager = GridLayoutManager(this, 2)
            db.collection("portfolio").whereEqualTo("enable", true).get()
                .addOnCompleteListener(OnCompleteListener<QuerySnapshot> { task ->
                    if (task.isSuccessful) {
                        for (document in task.result) {
                            data.add(
                                OurTeachersItemModel(
                                    uid = document.data["linkID"].toString(),
                                    img = document.data["portfolioPicture"].toString(),
                                    name = document.data["portfolioName"].toString()
                                )
                            )
                        }
                        adapter = OurTeachersItemAdapter(this@OurTeachersActivity, data)
                        ourTeachersRec.adapter = adapter
                        if (data.size == 0) {
                            ourTeachersRec.visibility = View.GONE
                            ourTeachersNoDataFound.visibility = View.VISIBLE
                        }
                        dialog.dismiss()
                    }
                })
        } catch (e: Exception) {
            Log.d("osos", "onCreate: ${e.message}")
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
                            this@OurTeachersActivity, ContactUsActivity::class.java
                        )
                    )
                }.show()
        }
    }
}
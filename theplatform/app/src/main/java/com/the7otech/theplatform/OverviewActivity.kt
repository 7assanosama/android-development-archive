package com.the7otech.theplatform

import android.app.Dialog
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.FirebaseApp
import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.FirebaseFirestoreSettings
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.the7otech.theplatform.model.UserModel
import java.text.SimpleDateFormat

class OverviewActivity : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var currentUser: FirebaseUser
    private lateinit var userModel: UserModel

    private lateinit var dialog: Dialog

    private lateinit var topAppBar: MaterialToolbar
    private lateinit var overviewLinearlayout: LinearLayout
    private lateinit var overviewAccountCreatedIn: TextView
    private lateinit var overviewAccountLastSign: TextView
    private lateinit var overviewAccountId: TextView
    private lateinit var overviewMyAccount: CardView
    private lateinit var overviewAccountImg: ImageView
    private lateinit var overviewAccountName: TextView
    private lateinit var overviewAccountEmail: TextView
    private lateinit var overviewReadedQrCodes: TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_overview)

        topAppBar = findViewById(R.id.overviewAppBar)
        topAppBar.setNavigationOnClickListener {
            finish()
        }

        dialog = Dialog(this, R.style.WideDialog)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT));
        dialog.setContentView(R.layout.loading_dialog)
        dialog.setCancelable(false)
        dialog.show()

        try {
            FirebaseApp.initializeApp(this)
            // Initialize Firebase Auth
            auth = Firebase.auth
            if (auth.currentUser == null) {
                startActivity(Intent(this, SignActivity::class.java))
                finish()
            }

            currentUser = auth.currentUser!!

            overviewLinearlayout = findViewById(R.id.overview_linearLayout)
            overviewAccountCreatedIn = findViewById(R.id.overview_account_created_in)
            overviewAccountLastSign = findViewById(R.id.overview_account_last_sign)
            overviewAccountId = findViewById(R.id.overview_account_id)
            overviewMyAccount = findViewById(R.id.overview_my_account)
            overviewAccountImg = findViewById(R.id.overview_account_img)
            overviewAccountName = findViewById(R.id.overview_account_name)
            overviewAccountEmail = findViewById(R.id.overview_account_email)
            overviewReadedQrCodes = findViewById(R.id.overview_readed_qr_codes)

            overviewMyAccount.setOnClickListener {
                startActivity(
                    Intent(this@OverviewActivity, MyAccountActivity::class.java)
                )
            }

            val db = Firebase.firestore
            val settings = FirebaseFirestoreSettings.Builder().setPersistenceEnabled(false).build()
            db.firestoreSettings = settings

            db.collection("users").document(currentUser.uid).get()
                .addOnSuccessListener { document ->
                    dialog.dismiss()
                    if (document.data == null) {
                        MaterialAlertDialogBuilder(this).setTitle(getString(R.string.we_apologize_an_error_occurred))
                            .setMessage(getString(R.string.account_data_empty)).setCancelable(false)
                            .setNegativeButton(getString(R.string.try_again)) { _, _ ->
                                val i = intent
                                finish()
                                startActivity(i)
                            }.setPositiveButton(getString(R.string.contact_us)) { _, _ ->
                                startActivity(
                                    Intent(
                                        this@OverviewActivity, ContactUsActivity::class.java
                                    )
                                )
                            }.show()
                    } else {
                        Log.d("osos", "onCreate: " + document.data)
                        userModel = UserModel(
                            document.data!!["uid"],
                            document.data!!["role"],
                            document.data!!["phone"],
                            document.data!!["dateOfBirth"],
                            document.data!!["school"],
                            document.data!!["class"],
                            document.data!!["createDate"],
                            document.data!!["updateDate"],
                            document.data!!["lastSign"],
                            document.data!!["lastActive"],
                            document.data!!["isSignedInAnyDevice"],
                        )

                        val createDate: Timestamp = userModel.createDate as Timestamp
                        val lastSign: Timestamp = userModel.lastSign as Timestamp

                        overviewAccountCreatedIn.text =
                            SimpleDateFormat("E d/M/yyyy K:m aaa").format(createDate.toDate())
                        overviewAccountLastSign.text =
                            SimpleDateFormat("E d/M/yyyy K:m aaa").format(lastSign.toDate())
                        overviewAccountId.text = currentUser.uid
                        overviewAccountId.setOnClickListener {
                            val clipboard: ClipboardManager =
                                getSystemService(CLIPBOARD_SERVICE) as ClipboardManager
                            val clip = ClipData.newPlainText("User uid", currentUser.uid)
                            clipboard.setPrimaryClip(clip)
                            Snackbar.make(
                                overviewLinearlayout,
                                getString(R.string.successfully_copied_to_clipboard),
                                Snackbar.LENGTH_SHORT
                            ).show()
                        }

                        Glide.with(this).load(currentUser.photoUrl).apply(
                            RequestOptions().placeholder(R.drawable.ic_downloading) // Placeholder image
                                .error(R.drawable.ic_user_vector) // Error image in case of loading failure
                        ).into(overviewAccountImg)
                        overviewAccountName.text = currentUser.displayName
                        overviewAccountEmail.text = currentUser.email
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
                                    this@OverviewActivity, ContactUsActivity::class.java
                                )
                            )
                        }.show()
                }

            db.collection("readedQr").whereEqualTo("user", currentUser.uid).get()
                .addOnSuccessListener { data ->
                    overviewReadedQrCodes.text =
                        getString(R.string.qr_codes_successfully_read) + " : " + data.size()
                }.addOnFailureListener {
                    overviewReadedQrCodes.text =
                        getString(R.string.qr_codes_successfully_read) + " : " + getString(R.string.we_apologize_an_error_occurred)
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
                            this@OverviewActivity, ContactUsActivity::class.java
                        )
                    )
                }.show()
        }
    }
}
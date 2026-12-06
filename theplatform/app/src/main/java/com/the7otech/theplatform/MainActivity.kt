package com.the7otech.theplatform

import android.app.Activity
import android.app.Dialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.drawerlayout.widget.DrawerLayout
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.navigation.NavigationView
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.textfield.TextInputLayout
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuth.AuthStateListener
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreSettings
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import io.github.g00fy2.quickie.QRResult
import io.github.g00fy2.quickie.ScanQRCode
import java.util.Date


class MainActivity : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var currentUser: FirebaseUser
    private lateinit var db: FirebaseFirestore

    private lateinit var topAppBar: MaterialToolbar
    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navigationView: NavigationView

    private lateinit var userIMG: ImageView
    private lateinit var userFullName: TextView
    private lateinit var userEmail: TextView

    private lateinit var contentMainLinearLayout: LinearLayout

    private lateinit var scanQrCode: CardView
    private lateinit var addTheCodeManually: CardView
    private lateinit var addTheCodeManuallyImg: ImageView
    private lateinit var addTheCodeManuallyLinearlayout: LinearLayout
    private lateinit var codeTextField: TextInputLayout
    private lateinit var verifyAndAddCode: Button

    private lateinit var dialog: Dialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        dialog = Dialog(this, R.style.WideDialog)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.setContentView(R.layout.loading_dialog)
        dialog.setCancelable(false)
        dialog.show()

        try {
            FirebaseApp.initializeApp(this)
            // Initialize Firebase Auth
            auth = Firebase.auth
            if (auth.currentUser == null) {
                dialog.dismiss()
                startActivity(Intent(this, SignActivity::class.java))
                finish()
            } else {
                currentUser = auth.currentUser!!

                db = Firebase.firestore
                val settings =
                    FirebaseFirestoreSettings.Builder().setPersistenceEnabled(false).build()
                db.firestoreSettings = settings

                if (intent.extras != null) {
                    if (intent.extras!!.getBoolean("login")) {
                        db.collection("users").document(currentUser.uid).update(
                            "lastSign", Date()
                        )
                    }
                }

                db.collection("users").document(currentUser.uid).get()
                    .addOnSuccessListener { document ->
                        if (document.data == null) {
                            val user = hashMapOf(
                                "uid" to currentUser.uid,
                                "role" to "user",
                                "phone" to "",
                                "dateOfBirth" to "",
                                "school" to "",
                                "class" to "",
                                "createDate" to Date(),
                                "updateDate" to Date(),
                                "lastSign" to Date(),
                                "lastActive" to Date(),
                                "isSignedInAnyDevice" to true,
                            )
                            db.collection("users").document(currentUser.uid).set(user)
                                .addOnFailureListener { e ->
                                    MaterialAlertDialogBuilder(this).setTitle(getString(R.string.we_apologize_an_error_occurred))
                                        .setMessage(e.message).setCancelable(false)
                                        .setNegativeButton(getString(R.string.try_again)) { d, _ ->
                                            d.dismiss()
                                            val i = intent
                                            finish()
                                            startActivity(i)
                                        }
                                        .setPositiveButton(getString(R.string.contact_us)) { _, _ ->
                                            startActivity(
                                                Intent(
                                                    this@MainActivity, ContactUsActivity::class.java
                                                )
                                            )
                                        }.show()
                                }
                        } else {
                            Log.d("osos", "onCreate: " + document.data)
                        }
                        dialog.dismiss()
                    }.addOnFailureListener { exception ->
                        dialog.dismiss()
                        MaterialAlertDialogBuilder(this).setTitle(getString(R.string.we_apologize_an_error_occurred))
                            .setMessage(exception.message).setCancelable(false)
                            .setNegativeButton(getString(R.string.try_again)) { d, _ ->
                                d.dismiss()
                                val i = intent
                                finish()
                                startActivity(i)
                            }.setPositiveButton(getString(R.string.contact_us)) { _, _ ->
                                startActivity(
                                    Intent(
                                        this@MainActivity, ContactUsActivity::class.java
                                    )
                                )
                            }.show()
                    }

                topAppBar = findViewById(R.id.topAppBar)
                drawerLayout = findViewById(R.id.drawerLayout)

                topAppBar.setNavigationOnClickListener {
                    drawerLayout.open()
                }

                contentMainLinearLayout = findViewById(R.id.contentMainLinearLayout)

                navigationView = findViewById(R.id.nav)
                val parentView: View = navigationView.getHeaderView(0)
                parentView.setOnClickListener {
                    startActivity(
                        Intent(
                            this@MainActivity, MyAccountActivity::class.java
                        )
                    )
                }

                userIMG = parentView.findViewById(R.id.userIMG)!!
                Glide.with(this).load(currentUser.photoUrl).apply(
                    RequestOptions().placeholder(R.drawable.ic_downloading) // Placeholder image
                        .error(R.drawable.ic_user_vector) // Error image in case of loading failure
                ).into(userIMG)

                userFullName = parentView.findViewById(R.id.userFullName)!!
                userFullName.text = currentUser.displayName
                userEmail = parentView.findViewById(R.id.userEmail)!!
                userEmail.text = currentUser.email
                navigationView.setNavigationItemSelectedListener { menuItem ->
                    if (menuItem.itemId == R.id.starred) {
                        startActivity(Intent(this@MainActivity, StarredActivity::class.java))
                    }
                    if (menuItem.itemId == R.id.my_courses) {
                        startActivity(Intent(this@MainActivity, MyCoursesActivity::class.java))
                    }
                    /*if (menuItem.itemId == R.id.my_tasks) {
                        startActivity(Intent(this@MainActivity, ComingSoonActivity::class.java))
                    }
                    if (menuItem.itemId == R.id.my_reminders) {
                        startActivity(Intent(this@MainActivity, ComingSoonActivity::class.java))
                    }
                    if (menuItem.itemId == R.id.study_schedules) {
                        startActivity(Intent(this@MainActivity, ComingSoonActivity::class.java))
                    }
                    if (menuItem.itemId == R.id.focus_mode) {
                        startActivity(Intent(this@MainActivity, ComingSoonActivity::class.java))
                    }
                    if (menuItem.itemId == R.id.our_community) {
                        startActivity(Intent(this@MainActivity, ComingSoonActivity::class.java))
                    }*/
                    if (menuItem.itemId == R.id.our_teachers) {
                        startActivity(Intent(this@MainActivity, OurTeachersActivity::class.java))
                    }
                    if (menuItem.itemId == R.id.overview) {
                        startActivity(Intent(this@MainActivity, OverviewActivity::class.java))
                    }
                    if (menuItem.itemId == R.id.my_account) {
                        startActivity(Intent(this@MainActivity, MyAccountActivity::class.java))
                    }
                    if (menuItem.itemId == R.id.settings) {
                        startActivity(Intent(this@MainActivity, SettingsActivity::class.java))
                    }
                    if (menuItem.itemId == R.id.our_goals) {
                        startActivity(Intent(this@MainActivity, OurGoalsActivity::class.java))
                    }
                    if (menuItem.itemId == R.id.about_us_the_platform) {
                        startActivity(
                            Intent(
                                this@MainActivity, AboutThePlatformActivity::class.java
                            )
                        )
                    }
                    if (menuItem.itemId == R.id.technology_used) {
                        val dialog = Dialog(this@MainActivity, R.style.WideDialog)
                        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT));
                        dialog.setContentView(R.layout.technology_used_dialog)
                        dialog.setCancelable(true)
                        dialog.show()
                    }
                    if (menuItem.itemId == R.id.contact_platform) {
                        startActivity(Intent(this@MainActivity, ContactUsActivity::class.java))
                    }

                    if (menuItem.itemId == R.id.about7o) {
                        startActivity(Intent(this@MainActivity, About7oActivity::class.java))
                    }
                    if (menuItem.itemId == R.id.services) {
                        startActivity(Intent(this@MainActivity, The7oServicesActivity::class.java))
                    }
                    if (menuItem.itemId == R.id.contact7o) {
                        startActivity(Intent(this@MainActivity, ContactUsActivity::class.java))
                    }
                    drawerLayout.close()
                    false
                }

                if (!currentUser.isEmailVerified) {
                    MaterialAlertDialogBuilder(this).setTitle(getString(R.string.email_not_verified))
                        .setMessage(getString(R.string.verify_your_email_address))
                        .setCancelable(false)
                        .setNegativeButton(getString(R.string.sign_out)) { dial, _ ->
                            FirebaseAuth.getInstance().signOut()
                            val i = intent
                            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
                            dial.dismiss()
                            finish()
                            startActivity(i)
                        }.setPositiveButton(getString(R.string.verify)) { dia, _ ->
                            currentUser.sendEmailVerification().addOnCompleteListener { task ->
                                if (task.isSuccessful) {
                                    Snackbar.make(
                                        contentMainLinearLayout,
                                        getString(R.string.verification_email_sent_to) + currentUser.email,
                                        Toast.LENGTH_LONG
                                    ).show()
                                    dia.dismiss()
                                    MaterialAlertDialogBuilder(this).setTitle(getString(R.string.waiting_for_verification))
                                        .setMessage(getString(R.string.check_the_link_sent_to_you_then_log_out_and_log_in_again_after_verifying_your_email))
                                        .setCancelable(false)
                                        .setPositiveButton(getString(R.string.i_m_verified_my_email)) { dialoggg, _ ->
                                            FirebaseAuth.getInstance().signOut()
                                            val i = intent
                                            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                                            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
                                            dialoggg.dismiss()
                                            finish()
                                            startActivity(i)
                                        }.show()
                                } else {
                                    Snackbar.make(
                                        contentMainLinearLayout,
                                        getString(R.string.failed_to_send_verification_email),
                                        Toast.LENGTH_LONG
                                    ).show()
                                }
                            }
                        }.show()
                }

                scanQrCode = findViewById(R.id.scan_qr_code)
                addTheCodeManually = findViewById(R.id.add_the_code_manually)
                addTheCodeManuallyImg = findViewById(R.id.add_the_code_manually_img)
                addTheCodeManuallyLinearlayout =
                    findViewById(R.id.add_the_code_manuallyLinearLayout)
                codeTextField = findViewById(R.id.code_text_field)
                verifyAndAddCode = findViewById(R.id.verify_and_add_code)

                scanQrCode.setOnClickListener {
                    scanQrCodeLauncher.launch(null)
                }

                addTheCodeManually.setOnClickListener {
                    if (addTheCodeManuallyLinearlayout.visibility == View.VISIBLE) {
                        addTheCodeManuallyLinearlayout.visibility = View.GONE
                        addTheCodeManuallyImg.setImageResource(R.drawable.ic_arrow_cool_down)
                    } else {
                        addTheCodeManuallyLinearlayout.visibility = View.VISIBLE
                        addTheCodeManuallyImg.setImageResource(R.drawable.ic_arrow_warm_up)
                    }
                }

                verifyAndAddCode.setOnClickListener {
                    verifyCode(codeTextField.editText?.editableText.toString())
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
                            this@MainActivity, ContactUsActivity::class.java
                        )
                    )
                }.show()
        }
    }

    private val scanQrCodeLauncher = registerForActivityResult(ScanQRCode()) { result: QRResult ->
        try {
            result as QRResult.QRSuccess
            verifyCode(result.content.rawValue.toString())
            Snackbar.make(
                contentMainLinearLayout,
                getString(R.string.verify) + " : " + result.content.rawValue.toString(),
                Snackbar.LENGTH_LONG
            ).show()
        } catch (_: Exception) {
        }
    }

    override fun onResume() {
        super.onResume()
        // Initialize Firebase Auth
        auth = Firebase.auth
        if (auth.currentUser == null) {
            startActivity(Intent(this, SignActivity::class.java))
            finish()
        }
        currentUser = auth.currentUser!!
    }

    private fun verifyCode(code: String) {
        try {
            hideKeyboard(this)
            if (code != "") {
                dialog.show()
                db.collection("qr").document(code).get().addOnSuccessListener { document ->
                    dialog.dismiss()
                    if (document.data == null) {
                        MaterialAlertDialogBuilder(this).setTitle(resources.getString(R.string.we_apologize_an_error_occurred))
                            .setMessage(getString(R.string.code_not_found))
                            .setNeutralButton(resources.getString(R.string.close)) { dialog, _ ->
                                dialog.dismiss()
                            }.show()
                    } else {
                        if (document.data!!["readed"] == true) {
                            MaterialAlertDialogBuilder(this).setTitle(resources.getString(R.string.we_apologize_an_error_occurred))
                                .setMessage(getString(R.string.the_code_has_already_been_used_by_a_user))
                                .setNeutralButton(resources.getString(R.string.close)) { dialog, _ ->
                                    dialog.dismiss()
                                }.show()
                        } else {
                            if (document.data!!["code"] != code) {
                                MaterialAlertDialogBuilder(this).setTitle(resources.getString(R.string.we_apologize_an_error_occurred))
                                    .setMessage(getString(R.string.code_not_found))
                                    .setNeutralButton(resources.getString(R.string.close)) { dialog, _ ->
                                        dialog.dismiss()
                                    }.show()
                            } else {
                                if (document.data!!["enable"] == false) {
                                    MaterialAlertDialogBuilder(this).setTitle(resources.getString(R.string.we_apologize_an_error_occurred))
                                        .setMessage(getString(R.string.the_code_is_not_usable_it_has_been_cancelled_by_the_teacher))
                                        .setNeutralButton(resources.getString(R.string.close)) { dialog, _ ->
                                            dialog.dismiss()
                                        }.show()
                                } else {
                                    val updates: MutableMap<String, Any> = HashMap()
                                    updates["readed"] = true
                                    updates["readedBy"] = currentUser.email.toString()
                                    updates["readedDate"] = Date()
                                    db.collection("qr").document(code).update(updates)
                                        .addOnSuccessListener {
                                            val readedQrData: MutableMap<String, Any> = HashMap()
                                            readedQrData["code"] = code
                                            readedQrData["user"] = currentUser.uid
                                            readedQrData["lesson"] =
                                                document.data!!["lesson"].toString()
                                            readedQrData["numberOfViews"] =
                                                document.data!!["numberOfViews"].toString()
                                            readedQrData["viewStartedFrom"] =
                                                document.data!!["viewStartedFrom"].toString()
                                            readedQrData["currentViews"] = 0
                                            readedQrData["readedDate"] = Date()
                                            db.collection("readedQr").document(code)
                                                .set(readedQrData).addOnSuccessListener {
                                                    MaterialAlertDialogBuilder(this).setTitle(
                                                        resources.getString(
                                                            R.string.done
                                                        )
                                                    )
                                                        .setMessage(getString(R.string.congratulations_your_verification_and_addition_has_been_successful))
                                                        .setNeutralButton(resources.getString(R.string.close)) { dialog, _ ->
                                                            dialog.dismiss()
                                                        }.show()
                                                }.addOnFailureListener { eee ->
                                                    MaterialAlertDialogBuilder(this).setTitle(
                                                        getString(
                                                            R.string.we_apologize_an_error_occurred
                                                        )
                                                    ).setMessage(eee.message).setCancelable(false)
                                                        .setNegativeButton(getString(R.string.try_again)) { d, _ ->
                                                            d.dismiss()
                                                            val i = intent
                                                            finish()
                                                            startActivity(i)
                                                        }
                                                        .setPositiveButton(getString(R.string.contact_us)) { _, _ ->
                                                            startActivity(
                                                                Intent(
                                                                    this@MainActivity,
                                                                    ContactUsActivity::class.java
                                                                )
                                                            )
                                                        }.show()
                                                }

                                        }.addOnFailureListener { e ->
                                            MaterialAlertDialogBuilder(this).setTitle(getString(R.string.we_apologize_an_error_occurred))
                                                .setMessage(e.message).setCancelable(false)
                                                .setNegativeButton(getString(R.string.try_again)) { d, _ ->
                                                    d.dismiss()
                                                    val i = intent
                                                    finish()
                                                    startActivity(i)
                                                }
                                                .setPositiveButton(getString(R.string.contact_us)) { _, _ ->
                                                    startActivity(
                                                        Intent(
                                                            this@MainActivity,
                                                            ContactUsActivity::class.java
                                                        )
                                                    )
                                                }.show()
                                        }
                                }
                            }
                        }
                    }
                }.addOnFailureListener { exception ->
                    dialog.dismiss()
                    MaterialAlertDialogBuilder(this).setTitle(getString(R.string.we_apologize_an_error_occurred))
                        .setMessage(exception.message).setCancelable(false)
                        .setNegativeButton(getString(R.string.try_again)) { d, _ ->
                            d.dismiss()
                            val i = intent
                            finish()
                            startActivity(i)
                        }.setPositiveButton(getString(R.string.contact_us)) { _, _ ->
                            startActivity(
                                Intent(
                                    this@MainActivity, ContactUsActivity::class.java
                                )
                            )
                        }.show()
                }
            } else {
                MaterialAlertDialogBuilder(this).setTitle(resources.getString(R.string.we_apologize_an_error_occurred))
                    .setMessage(getString(R.string.code_verification_failed_make_sure_you_typed_it_correctly))
                    .setNeutralButton(resources.getString(R.string.close)) { dialog, _ ->
                        dialog.dismiss()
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
                            this@MainActivity, ContactUsActivity::class.java
                        )
                    )
                }.show()
        }
    }

    private fun hideKeyboard(activity: Activity) {
        try {
            val imm = activity.getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
            //Find the currently focused view, so we can grab the correct window token from it.
            var view = activity.currentFocus
            //If no view currently has focus, create a new one, just so we can grab a window token from it
            if (view == null) {
                view = View(activity)
            }
            imm.hideSoftInputFromWindow(view.windowToken, 0)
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
                            this@MainActivity, ContactUsActivity::class.java
                        )
                    )
                }.show()
        }
    }
}
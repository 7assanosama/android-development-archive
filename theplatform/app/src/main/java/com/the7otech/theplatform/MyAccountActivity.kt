package com.the7otech.theplatform

import android.app.Activity
import android.app.Dialog
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.ktx.auth
import com.google.firebase.auth.userProfileChangeRequest
import com.google.firebase.firestore.FirebaseFirestoreSettings
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.UploadTask
import com.the7otech.theplatform.model.UserModel
import java.util.Date


class MyAccountActivity : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var currentUser: FirebaseUser
    private lateinit var userModel: UserModel

    private lateinit var dialog: Dialog

    private lateinit var topAppBar: MaterialToolbar

    private lateinit var myAccountLinearlayout: LinearLayout
    private lateinit var myAccountId: TextView
    private lateinit var myAccountImgChange: CardView
    private lateinit var myAccountImg: ImageView
    private lateinit var myAccountName: TextView
    private lateinit var myAccountEmail: TextView

    private lateinit var myAccountFullName: EditText
    private lateinit var myAccountPhone: EditText
    private lateinit var myAccountDateOfBirth: EditText
    private lateinit var myAccountSchool: EditText
    private lateinit var myAccountClassroom: EditText

    private lateinit var myAccountSaveChanges: Button

    private lateinit var myAccountSignOut: CardView

    private val galleryLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) {
        val galleryUri = it
        try {
            // Get a reference to the Firebase Storage instance.
            val storage = FirebaseStorage.getInstance()
            val storageRef = storage.reference

            val imageName = currentUser.uid + ".jpg"
            val imageRef = storageRef.child("users/$imageName")

            val uploadTask = galleryUri?.let { it1 -> imageRef.putFile(it1) }
            uploadTask?.addOnProgressListener { _: UploadTask.TaskSnapshot ->
                if (!dialog.isShowing) dialog.show()
            }?.addOnSuccessListener { _: UploadTask.TaskSnapshot? ->
                imageRef.downloadUrl.addOnSuccessListener { uri: Uri ->
                    val profileUpdates = userProfileChangeRequest {
                        photoUri = Uri.parse(uri.toString())
                    }
                    currentUser.updateProfile(profileUpdates).addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            myAccountImg.setImageURI(galleryUri)
                            Toast.makeText(
                                this, getString(R.string.done), Toast.LENGTH_LONG
                            ).show()
                        } else {
                            Toast.makeText(
                                this,
                                getString(R.string.we_apologize_an_error_occurred),
                                Toast.LENGTH_LONG
                            ).show()
                        }
                        if (dialog.isShowing) dialog.dismiss()
                    }
                }
            }?.addOnFailureListener { e: java.lang.Exception? ->
                if (dialog.isShowing) dialog.dismiss()
                Toast.makeText(
                    this, getString(R.string.we_apologize_an_error_occurred), Toast.LENGTH_LONG
                ).show()
                Log.d("firebase", "Error:$e")
            }

            if (dialog.isShowing) dialog.dismiss()
        } catch (_: Exception) {
            dialog.dismiss()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_my_account)

        topAppBar = findViewById(R.id.my_accountAppBar)
        topAppBar.setNavigationOnClickListener {
            val i = Intent(
                this, MainActivity::class.java
            )
            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            finish()
            startActivity(i)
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

            myAccountPhone = findViewById(R.id.my_account_phone)
            myAccountDateOfBirth = findViewById(R.id.my_account_date_of_birth)
            myAccountSchool = findViewById(R.id.my_account_school)
            myAccountClassroom = findViewById(R.id.my_account_classroom)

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
                                        this@MyAccountActivity, ContactUsActivity::class.java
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
                        myAccountPhone.setText(userModel.phone.toString())
                        myAccountDateOfBirth.setText(userModel.dateOfBirth.toString())
                        myAccountSchool.setText(userModel.school.toString())
                        myAccountClassroom.setText(userModel.schoolClass.toString())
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
                                    this@MyAccountActivity, ContactUsActivity::class.java
                                )
                            )
                        }.show()
                }

            myAccountLinearlayout = findViewById(R.id.my_account_linearLayout)

            myAccountId = findViewById(R.id.my_account_id)
            myAccountId.text = currentUser.uid
            myAccountId.setOnClickListener {
                val clipboard: ClipboardManager =
                    getSystemService(CLIPBOARD_SERVICE) as ClipboardManager
                val clip = ClipData.newPlainText("User uid", currentUser.uid)
                clipboard.setPrimaryClip(clip)
                Snackbar.make(
                    myAccountLinearlayout,
                    getString(R.string.successfully_copied_to_clipboard),
                    Snackbar.LENGTH_SHORT
                ).show()
            }

            myAccountImgChange = findViewById(R.id.my_account_img_change)
            myAccountImgChange.setOnClickListener {
                galleryLauncher.launch("image/*")
            }

            myAccountImg = findViewById(R.id.my_account_img)
            myAccountName = findViewById(R.id.my_account_name)
            myAccountEmail = findViewById(R.id.my_account_email)

            Glide.with(this).load(currentUser.photoUrl).apply(
                RequestOptions().placeholder(R.drawable.ic_downloading) // Placeholder image
                    .error(R.drawable.ic_user_vector) // Error image in case of loading failure
            ).into(myAccountImg)
            myAccountName.text = currentUser.displayName
            myAccountEmail.text = currentUser.email

            myAccountFullName = findViewById(R.id.my_account_full_name)
            myAccountFullName.setText(currentUser.displayName)


            myAccountSaveChanges = findViewById(R.id.my_account_save_changes)
            myAccountSaveChanges.setOnClickListener {
                hideKeyboard(this)
                dialog.show()
                userModel.phone = myAccountPhone.editableText.toString()
                userModel.dateOfBirth = myAccountDateOfBirth.editableText.toString()
                userModel.school = myAccountSchool.editableText.toString()
                userModel.schoolClass = myAccountClassroom.editableText.toString()
                if (userModel.uid != currentUser.uid) {
                    dialog.dismiss()
                    MaterialAlertDialogBuilder(this).setTitle(getString(R.string.we_apologize_an_error_occurred))
                        .setMessage(getString(R.string.authentication_error)).setCancelable(false)
                        .setNegativeButton(getString(R.string.try_again)) { _, _ ->
                            val i = intent
                            finish()
                            startActivity(i)
                        }.setPositiveButton(getString(R.string.contact_us)) { _, _ ->
                            startActivity(
                                Intent(
                                    this@MyAccountActivity, ContactUsActivity::class.java
                                )
                            )
                        }.show()
                    return@setOnClickListener
                }
                val user = hashMapOf(
                    "uid" to currentUser.uid,
                    "role" to userModel.role,
                    "phone" to userModel.phone,
                    "dateOfBirth" to userModel.dateOfBirth,
                    "school" to userModel.school,
                    "class" to userModel.schoolClass,
                    "createDate" to userModel.createDate,
                    "updateDate" to Date(),
                    "lastSign" to userModel.lastSign,
                    "lastActive" to Date(),
                    "isSignedInAnyDevice" to true,
                )
                db.collection("users").document(currentUser.uid).set(user).addOnSuccessListener {
                    dialog.dismiss()
                    Snackbar.make(
                        myAccountLinearlayout, getString(R.string.done), Snackbar.LENGTH_LONG
                    ).show()
                }.addOnFailureListener { e ->
                    MaterialAlertDialogBuilder(this).setTitle(getString(R.string.we_apologize_an_error_occurred))
                        .setMessage(e.message).setCancelable(false)
                        .setNegativeButton(getString(R.string.try_again)) { _, _ ->
                            val i = intent
                            finish()
                            startActivity(i)
                        }.setPositiveButton(getString(R.string.contact_us)) { _, _ ->
                            startActivity(
                                Intent(
                                    this@MyAccountActivity, ContactUsActivity::class.java
                                )
                            )
                        }.show()
                }
            }

            myAccountSignOut = findViewById(R.id.my_account_sign_out)
            myAccountSignOut.setOnClickListener {
                MaterialAlertDialogBuilder(this).setTitle(getString(R.string.log_out_of_the_account))
                    .setMessage(getString(R.string.are_you_sure_about_that))
                    .setNeutralButton(getString(R.string.cancel_it)) { dialoggg, _ ->
                        dialoggg.dismiss()
                    }.setPositiveButton(getString(R.string.i_m_sure_about_that)) { dialoggg, _ ->
                        FirebaseAuth.getInstance().signOut()
                        val i = Intent(
                            this, MainActivity::class.java
                        )
                        i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                        i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
                        dialoggg.dismiss()
                        finish()
                        startActivity(i)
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
                            this@MyAccountActivity, ContactUsActivity::class.java
                        )
                    )
                }.show()
        }
    }

    override fun onBackPressed() {
        val i = Intent(
            this, MainActivity::class.java
        )
        i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
        i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        finish()
        startActivity(i)
        if (false) (super.onBackPressed())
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
        }
    }
}
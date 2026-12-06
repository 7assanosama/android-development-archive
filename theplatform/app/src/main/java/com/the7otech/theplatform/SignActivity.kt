package com.the7otech.theplatform

import android.app.Activity
import android.app.Dialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Bundle
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.util.Patterns
import android.view.View
import android.view.WindowManager
import android.view.animation.Animation
import android.view.animation.Animation.AnimationListener
import android.view.animation.AnimationUtils
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.auth.userProfileChangeRequest
import com.google.firebase.firestore.FirebaseFirestoreSettings
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import java.net.URLEncoder
import java.util.regex.Pattern


class SignActivity : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth

    private lateinit var fadeIn: Animation
    private lateinit var fadeOut: Animation

    private lateinit var signLayout: LinearLayout
    private lateinit var signInLayout: LinearLayout
    private lateinit var signUpLayout: LinearLayout

    private lateinit var signLayoutSignIn: Button
    private lateinit var signLayoutCreateANewAccount: Button
    private lateinit var support: Button

    private lateinit var signUpLayoutSignIn: Button
    private lateinit var signInLayoutSignUp: Button

    private lateinit var signUpLayoutFullName: EditText
    private lateinit var signUpLayoutEmail: EditText
    private lateinit var signUpLayoutShowPassword: ImageView
    private lateinit var signUpLayoutPassword: EditText
    private lateinit var signUpLayoutShowConfirmPassword: ImageView
    private lateinit var signUpLayoutConfirmPassword: EditText
    private lateinit var signUpLayoutCreateANewAccount: Button

    private lateinit var signInLayoutEmail: EditText
    private lateinit var signInLayoutShowPassword: ImageView
    private lateinit var signInLayoutPassword: EditText
    private lateinit var signInLayoutSignIn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.setFlags(
            WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE
        )
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign)

        try {
            FirebaseApp.initializeApp(this)
            // Initialize Firebase Auth
            auth = Firebase.auth


            val db = Firebase.firestore
            val settings = FirebaseFirestoreSettings.Builder().setPersistenceEnabled(false).build()
            db.firestoreSettings = settings

            // Animation
            fadeIn = AnimationUtils.loadAnimation(this, android.R.anim.fade_in)
            fadeOut = AnimationUtils.loadAnimation(this, android.R.anim.fade_out)

            // All linear layouts
            signLayout = findViewById(R.id.sign_layout)
            signInLayout = findViewById(R.id.sign_in_layout)
            signUpLayout = findViewById(R.id.sign_up_layout)

            // signLayout
            signLayoutSignIn = findViewById(R.id.sign_layout_sign_in)
            signLayoutSignIn.setOnClickListener {
                refreshSignViews(signInLayout)
            }
            signLayoutCreateANewAccount = findViewById(R.id.sign_layout_create_a_new_account)
            signLayoutCreateANewAccount.setOnClickListener {
                refreshSignViews(signUpLayout)
            }
            support = findViewById(R.id.support)
            support.setOnClickListener {
                val dialog = Dialog(this@SignActivity, R.style.WideDialog)
                dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT));
                dialog.setContentView(R.layout.support_dialog)

                dialog.findViewById<CardView>(R.id.support_email).setOnClickListener {
                    val i = Intent(Intent.ACTION_VIEW)
                    val data =
                        Uri.parse("mailto:7otechnologycenter@gmail.com?subject=${getString(R.string.app_name)}&body=")
                    i.setData(data)
                    startActivity(i)
                }
                dialog.findViewById<CardView>(R.id.support_phone_call).setOnClickListener {
                    val i = Intent(Intent.ACTION_DIAL)
                    i.setData(Uri.parse("tel:+201029231051"))
                    startActivity(i)
                }
                dialog.findViewById<CardView>(R.id.support_whatsapp).setOnClickListener {
                    try {
                        val i = Intent(Intent.ACTION_VIEW)
                        i.setData(
                            Uri.parse(
                                "whatsapp://send?phone=" + "+201029231051" + "&text=" + URLEncoder.encode(
                                    getString(R.string.app_name) + "\n", "UTF-8"
                                )
                            )
                        )
                        this@SignActivity.startActivity(i)
                    } catch (e: Exception) {
                        Toast.makeText(
                            this@SignActivity,
                            getString(R.string.whatsapp_not_installed),
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }

                dialog.setCancelable(true)
                dialog.show()
            }

            // signUpLayout
            signUpLayoutSignIn = findViewById(R.id.sign_up_layout_sign_in)
            signUpLayoutSignIn.setOnClickListener {
                refreshSignViews(signInLayout)
            }

            signUpLayoutFullName = findViewById(R.id.sign_up_layout_full_name)
            signUpLayoutEmail = findViewById(R.id.sign_up_layout_email)
            signUpLayoutPassword = findViewById(R.id.sign_up_layout_password)
            signUpLayoutShowPassword = findViewById(R.id.sign_up_layout_show_password)
            signUpLayoutShowPassword.setOnClickListener {
                if (signUpLayoutPassword.transformationMethod != null) {
                    signUpLayoutPassword.transformationMethod = null
                    signUpLayoutShowPassword.setImageResource(R.drawable.ic_eye_show)
                } else {
                    signUpLayoutPassword.transformationMethod =
                        PasswordTransformationMethod.getInstance()
                    signUpLayoutShowPassword.setImageResource(R.drawable.ic_eye_hide)
                }
            }
            signUpLayoutConfirmPassword = findViewById(R.id.sign_up_layout_confirm_password)
            signUpLayoutShowConfirmPassword =
                findViewById(R.id.sign_up_layout_show_confirm_password)
            signUpLayoutShowConfirmPassword.setOnClickListener {
                if (signUpLayoutConfirmPassword.transformationMethod != null) {
                    signUpLayoutConfirmPassword.transformationMethod = null
                    signUpLayoutShowConfirmPassword.setImageResource(R.drawable.ic_eye_show)
                } else {
                    signUpLayoutConfirmPassword.transformationMethod =
                        PasswordTransformationMethod.getInstance()
                    signUpLayoutShowConfirmPassword.setImageResource(R.drawable.ic_eye_hide)
                }
            }
            signUpLayoutCreateANewAccount = findViewById(R.id.sign_up_layout_create_a_new_account)
            signUpLayoutCreateANewAccount.setOnClickListener {
                hideKeyboard(this)
                val fullName: String = signUpLayoutFullName.editableText.toString()
                if (fullName.isBlank()) {
                    Snackbar.make(
                        signUpLayout, getString(R.string.full_name_empty), Snackbar.LENGTH_SHORT
                    ).show()
                    return@setOnClickListener
                }
                val email: String = signUpLayoutEmail.editableText.toString()
                if (email.isBlank() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    Snackbar.make(
                        signUpLayout, getString(R.string.email_is_incorrect), Snackbar.LENGTH_SHORT
                    ).show()
                    return@setOnClickListener
                }
                val password: String = signUpLayoutPassword.editableText.toString()
                val pattern =
                    Pattern.compile("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#\$%^&+=])(?=\\S+\$).{8,}\$")
                val matcher = pattern.matcher(password)
                if (password.isBlank() || !matcher.matches()) {
                    Snackbar.make(
                        signUpLayout, getString(R.string.password_polivcy), Snackbar.LENGTH_LONG
                    ).show()
                    return@setOnClickListener
                }
                val confirmPassword: String = signUpLayoutConfirmPassword.editableText.toString()
                if (password != confirmPassword) {
                    Snackbar.make(
                        signUpLayout, getString(R.string.confirmYourPassword), Snackbar.LENGTH_SHORT
                    ).show()
                    return@setOnClickListener
                }
                auth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(this) { task ->
                        if (task.isSuccessful) {
                            val user = auth.currentUser
                            val profileUpdates = userProfileChangeRequest {
                                displayName = fullName
                            }
                            user!!.updateProfile(profileUpdates)
                            Toast.makeText(
                                this,
                                getString(R.string.congratulations_you_have_been_successfully_registered),
                                Toast.LENGTH_LONG
                            ).show()
                            startActivity(Intent(this, MainActivity::class.java))
                            finish()
                        } else {
                            // If sign in fails, display a message to the user.
                            Snackbar.make(
                                signUpLayout,
                                getString(R.string.we_apologize_an_error_occurred),
                                Snackbar.LENGTH_SHORT
                            ).show()
                        }
                    }
            }

            // signInLayout
            signInLayoutSignUp = findViewById(R.id.sign_in_layout_sign_up)
            signInLayoutSignUp.setOnClickListener {
                refreshSignViews(signUpLayout)
            }

            signInLayoutEmail = findViewById(R.id.sign_in_layout_email)
            signInLayoutPassword = findViewById(R.id.sign_in_layout_password)
            signInLayoutShowPassword = findViewById(R.id.sign_in_layout_show_password)
            signInLayoutShowPassword.setOnClickListener {
                if (signInLayoutPassword.transformationMethod != null) {
                    signInLayoutPassword.transformationMethod = null
                    signInLayoutShowPassword.setImageResource(R.drawable.ic_eye_show)
                } else {
                    signInLayoutPassword.transformationMethod =
                        PasswordTransformationMethod.getInstance()
                    signInLayoutShowPassword.setImageResource(R.drawable.ic_eye_hide)
                }
            }
            signInLayoutSignIn = findViewById(R.id.sign_in_layout_sign_in)
            signInLayoutSignIn.setOnClickListener {
                hideKeyboard(this)
                val email: String = signInLayoutEmail.editableText.toString()
                if (email.isBlank() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    Snackbar.make(
                        signInLayout, getString(R.string.email_is_incorrect), Snackbar.LENGTH_SHORT
                    ).show()
                    return@setOnClickListener
                }
                val password: String = signInLayoutPassword.editableText.toString()
                if (password.isBlank()) {
                    Snackbar.make(
                        signInLayout, getString(R.string.password_blank), Snackbar.LENGTH_SHORT
                    ).show()
                    return@setOnClickListener
                }
                auth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener(this) { task ->
                        if (task.isSuccessful) {
                            val i = Intent(this, MainActivity::class.java)
                            i.putExtra("login", true)
                            startActivity(i)
                            finish()
                        } else {
                            Snackbar.make(
                                signInLayout,
                                getString(R.string.sign_in_failed),
                                Snackbar.LENGTH_SHORT
                            ).show()
                        }
                    }
            }

            refreshSignViews(signLayout)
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
                            this@SignActivity, ContactUsActivity::class.java
                        )
                    )
                }.show()
        }
    }

    private fun refreshSignViews(linearLayout: LinearLayout) {
        try {
            if (signLayout.visibility == View.VISIBLE) {
                fadeOut.setAnimationListener(object : AnimationListener {
                    override fun onAnimationStart(animation: Animation) {}
                    override fun onAnimationRepeat(animation: Animation) {}
                    override fun onAnimationEnd(animation: Animation) {
                        signLayout.visibility = View.GONE
                        signInLayout.visibility = View.GONE
                        signUpLayout.visibility = View.GONE
                    }
                })
                signLayout.startAnimation(fadeOut)
            }
            if (signInLayout.visibility == View.VISIBLE) {
                fadeOut.setAnimationListener(object : AnimationListener {
                    override fun onAnimationStart(animation: Animation) {}
                    override fun onAnimationRepeat(animation: Animation) {}
                    override fun onAnimationEnd(animation: Animation) {
                        signLayout.visibility = View.GONE
                        signInLayout.visibility = View.GONE
                        signUpLayout.visibility = View.GONE
                    }
                })
                signInLayout.startAnimation(fadeOut)
            }
            if (signUpLayout.visibility == View.VISIBLE) {
                fadeOut.setAnimationListener(object : AnimationListener {
                    override fun onAnimationStart(animation: Animation) {}
                    override fun onAnimationRepeat(animation: Animation) {}
                    override fun onAnimationEnd(animation: Animation) {
                        signLayout.visibility = View.GONE
                        signInLayout.visibility = View.GONE
                        signUpLayout.visibility = View.GONE
                    }
                })
                signUpLayout.startAnimation(fadeOut)
            }
            fadeIn.setAnimationListener(object : AnimationListener {
                override fun onAnimationStart(animation: Animation) {
                    linearLayout.visibility = View.VISIBLE
                }

                override fun onAnimationRepeat(animation: Animation) {}
                override fun onAnimationEnd(animation: Animation) {
                    linearLayout.visibility = View.VISIBLE
                }
            })
            linearLayout.startAnimation(fadeIn)
        } catch (e: Exception) {
            Log.d("osos", "onCreate: ${e.message}")
        }
    }

    override fun onBackPressed() {
        hideKeyboard(this)
        refreshSignViews(signLayout)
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
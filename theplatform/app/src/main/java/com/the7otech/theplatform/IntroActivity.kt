package com.the7otech.theplatform

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.util.Log
import android.view.View
import android.view.animation.Animation
import android.view.animation.Animation.AnimationListener
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.dialog.MaterialAlertDialogBuilder


class IntroActivity : AppCompatActivity() {
    // Val
    private val FIRST_TIME_KEY = "isFirstTime"

    // Var code
    private var pos: Int = 0
    private var introDataArrayList: ArrayList<IntroModel> = ArrayList()

    // Var views
    private lateinit var introLinearLayout: LinearLayout
    private lateinit var introDots: LinearLayout
    private lateinit var introImg: ImageView
    private lateinit var introTitle: TextView
    private lateinit var introDesc: TextView
    private lateinit var skipIntroButton: Button
    private lateinit var nextIntroButton: ImageView
    private lateinit var previousIntroButton: ImageView

    private lateinit var animIn: Animation
    private lateinit var animOut: Animation
    private lateinit var slideInRight: Animation
    private lateinit var slideInLeft: Animation
    private lateinit var slideOutRight: Animation
    private lateinit var slideOutLeft: Animation
    private lateinit var fadeIn: Animation
    private lateinit var fadeOut: Animation

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_intro)

        try {
            try {
                val sharedPref = this.getPreferences(Context.MODE_PRIVATE)
                val isFirstTime = sharedPref.getBoolean(FIRST_TIME_KEY, true)
                if (!isFirstTime) {
                    startActivity(Intent(this, SplashActivity::class.java))
                    finish()
                }
            } catch (_: Exception) {
                startActivity(Intent(this, SplashActivity::class.java))
                finish()
            }

            fadeIn = AnimationUtils.loadAnimation(this, android.R.anim.fade_in)
            fadeOut = AnimationUtils.loadAnimation(this, android.R.anim.fade_out)
            slideInRight = AnimationUtils.loadAnimation(this, R.anim.slide_in_right)
            slideInLeft = AnimationUtils.loadAnimation(this, R.anim.slide_in_left)
            slideOutRight = AnimationUtils.loadAnimation(this, R.anim.slide_out_right)
            slideOutLeft = AnimationUtils.loadAnimation(this, R.anim.slide_out_left)

            animIn = slideInRight
            animOut = slideOutRight

            addData()

            introLinearLayout = findViewById(R.id.introLinearLayout)
            introDots = findViewById(R.id.introDots)

            introImg = findViewById(R.id.introImg)
            introTitle = findViewById(R.id.introTitle)
            introDesc = findViewById(R.id.introDesc)

            skipIntroButton = findViewById(R.id.skipIntro)
            skipIntroButton.setOnClickListener {
                animIn = slideInRight
                animOut = slideOutRight
                if (pos + 1 < introDataArrayList.size) {
                    pos = introDataArrayList.size - 1
                    updateUI()

                    skipIntroButton.isEnabled = false
                    nextIntroButton.isEnabled = false
                    previousIntroButton.isEnabled = false

                    makeIsNotFirstTime()

                    Handler().postDelayed(kotlinx.coroutines.Runnable {
                        startActivity(Intent(this, MainActivity::class.java))
                        finish()
                    }, 1000)
                }
            }

            nextIntroButton = findViewById(R.id.nextIntro)
            nextIntroButton.setOnClickListener {
                animIn = slideInRight
                animOut = slideOutRight
                if (pos + 1 < introDataArrayList.size) {
                    pos += 1
                    updateUI()
                } else {
                    makeIsNotFirstTime()
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                }
            }

            previousIntroButton = findViewById(R.id.previousIntro)
            previousIntroButton.setOnClickListener {
                animIn = slideInLeft
                animOut = slideOutLeft
                if (pos - 1 >= 0) {
                    pos -= 1
                    updateUI()
                }
            }

            updateUI()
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
                            this@IntroActivity, ContactUsActivity::class.java
                        )
                    )
                }.show()
        }
    }

    private fun makeIsNotFirstTime() {
        try {
            val sharedPref = this@IntroActivity.getPreferences(Context.MODE_PRIVATE) ?: return
            with(sharedPref.edit()) {
                putBoolean(FIRST_TIME_KEY, false)
                apply()
            }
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
                            this@IntroActivity, ContactUsActivity::class.java
                        )
                    )
                }.show()
        }
    }

    private fun addData() {
        try {
            introDataArrayList.add(
                IntroModel(
                    0,
                    Color.parseColor("#008080"),
                    R.drawable.make_it_simple,
                    getString(R.string.we_made_it_easy),
                    getString(R.string.we_made_it_easy_desc)
                )
            )
            introDataArrayList.add(
                IntroModel(
                    1,
                    Color.parseColor("#E0A800"),
                    R.drawable.all_in_one,
                    getString(R.string.everything_you_want_in_one_place),
                    getString(R.string.everything_you_want_in_one_place_desc)
                )
            )
            introDataArrayList.add(
                IntroModel(
                    2,
                    Color.parseColor("#683068"),
                    R.drawable.beautiful_design,
                    getString(R.string.comfortable_modern_design),
                    getString(R.string.comfortable_modern_design_desc)
                )
            )
            introDataArrayList.add(
                IntroModel(
                    3,
                    Color.parseColor("#2A3439"),
                    R.drawable.modern_technology,
                    getString(R.string.modern_technology_and_high_performance),
                    getString(R.string.modern_technology_and_high_performance_desc)
                )
            )
            introDataArrayList.add(
                IntroModel(
                    4,
                    Color.parseColor("#1F305E"),
                    R.drawable.scan_and_play,
                    getString(R.string.scan_the_qr_code_add_the_course_watch_the_lecture),
                    getString(R.string.scan_the_qr_code_add_the_course_watch_the_lecture_desc)
                )
            )
            introDataArrayList.add(
                IntroModel(
                    5,
                    Color.parseColor("#3EB489"),
                    R.drawable.exams,
                    getString(R.string.exams),
                    getString(R.string.exams_desc)
                )
            )
            introDataArrayList.add(
                IntroModel(
                    6,
                    Color.parseColor("#F94D00"),
                    R.drawable.files,
                    getString(R.string.documents_photos_and_all_types_of_files),
                    getString(R.string.documents_photos_and_all_types_of_files_desc)
                )
            )
            introDataArrayList.add(
                IntroModel(
                    7,
                    Color.parseColor("#2A3439"),
                    R.drawable.support,
                    getString(R.string.support_and_assistance),
                    getString(R.string.support_and_assistance_desc)
                )
            )
            introDataArrayList.add(
                IntroModel(
                    8,
                    Color.parseColor("#8B0000"),
                    R.drawable.updates,
                    getString(R.string.continuous_updates),
                    getString(R.string.continuous_updates_desc)
                )
            )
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
                            this@IntroActivity, ContactUsActivity::class.java
                        )
                    )
                }.show()
        }
    }

    private fun updateUI() {
        try {
            updateButtons()
            introLinearLayout.setBackgroundColor(introDataArrayList[pos].bgColor)
            animOut.setAnimationListener(object : AnimationListener {
                override fun onAnimationStart(animation: Animation) {
                    skipIntroButton.isEnabled = false
                    nextIntroButton.isEnabled = false
                    previousIntroButton.isEnabled = false
                }

                override fun onAnimationRepeat(animation: Animation) {}
                override fun onAnimationEnd(animation: Animation) {
                    skipIntroButton.isEnabled = true
                    nextIntroButton.isEnabled = true
                    previousIntroButton.isEnabled = true
                    introImg.setImageResource(introDataArrayList[pos].drawableRes)
                    introTitle.text = introDataArrayList[pos].title
                    introDesc.text = introDataArrayList[pos].description
                    introImg.startAnimation(animIn)
                    introTitle.startAnimation(animIn)
                    introDesc.startAnimation(animIn)
                    if (pos == 0) {
                        previousIntroButton.startAnimation(fadeOut)
                        fadeOut.setAnimationListener(object : AnimationListener {
                            override fun onAnimationStart(animation: Animation?) {
                            }

                            override fun onAnimationEnd(animation: Animation?) {
                                previousIntroButton.visibility = View.INVISIBLE
                            }

                            override fun onAnimationRepeat(animation: Animation?) {
                            }

                        })
                    }
                }
            })
            introImg.startAnimation(animOut)
            introTitle.startAnimation(animOut)
            introDesc.startAnimation(animOut)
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
                            this@IntroActivity, ContactUsActivity::class.java
                        )
                    )
                }.show()
        }
    }

    private fun updateButtons() {
        try {
            introDots.removeAllViews()
            for (i in introDataArrayList) {
                val imageView = ImageView(this@IntroActivity)
                val layoutParams = LinearLayout.LayoutParams(32, 32)
                layoutParams.marginEnd = 9
                imageView.layoutParams = layoutParams
                imageView.setImageResource(R.drawable.ic_circle_unactive)
                if (i.id == pos) imageView.setImageResource(R.drawable.ic_circle_active)
                introDots.addView(imageView)
                if (i.id != pos) imageView.setOnClickListener {
                    animIn = slideInRight
                    animOut = slideOutRight
                    pos = i.id
                    updateUI()
                }
            }
            if (pos == 0) {
                nextIntroButton.visibility = View.VISIBLE
            } else {
                nextIntroButton.visibility = View.VISIBLE
                previousIntroButton.visibility = View.VISIBLE
            }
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
                            this@IntroActivity, ContactUsActivity::class.java
                        )
                    )
                }.show()
        }
    }

    data class IntroModel(
        val id: Int,
        val bgColor: Int,
        val drawableRes: Int,
        val title: String,
        val description: String
    )
}
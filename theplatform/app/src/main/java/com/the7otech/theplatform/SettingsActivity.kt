package com.the7otech.theplatform

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.content.res.Configuration
import android.content.res.Resources
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.WindowManager
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.RadioGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.cardview.widget.CardView
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import com.the7otech.theplatform.code.PrefMange
import java.util.Locale

class SettingsActivity : AppCompatActivity() {

    private lateinit var sharedPref: PrefMange
    private lateinit var language: String
    private lateinit var dark_mode: String

    private lateinit var settingsLinearLayout: LinearLayout

    private lateinit var topAppBar: MaterialToolbar

    private lateinit var languageRadioGroup: RadioGroup
    private lateinit var english: RadioButton
    private lateinit var arabic: RadioButton

    private lateinit var darkRadioGroup: RadioGroup
    private lateinit var dark_default: RadioButton
    private lateinit var dark_on: RadioButton
    private lateinit var dark_off: RadioButton

    private lateinit var contact_us_settings: CardView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_settings)

        try {
            topAppBar = findViewById(R.id.settingsAppBar)
            topAppBar.setNavigationOnClickListener {
                val i = Intent(
                    this, MainActivity::class.java
                )
                i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
                finish()
                startActivity(i)
            }

            settingsLinearLayout = findViewById(R.id.settingsLinearLayout)

            sharedPref = PrefMange(this)
            language = sharedPref.language
            dark_mode = sharedPref.darkMode

            languageRadioGroup = findViewById(R.id.languageRadioGroup)
            english = findViewById(R.id.english)
            arabic = findViewById(R.id.arabic)

            if (language == "ar") {
                arabic.isChecked = true
            } else {
                english.isChecked = true
            }

            languageRadioGroup.setOnCheckedChangeListener { group, checkedId ->
                if (checkedId == R.id.english) {
                    sharedPref.language = "en"

                    val locale = Locale("en")
                    Locale.setDefault(locale)
                    val resources: Resources = getResources()
                    val config: Configuration = resources.configuration
                    config.setLocale(locale)
                    resources.updateConfiguration(config, resources.displayMetrics)
                    Snackbar.make(
                        settingsLinearLayout, getString(R.string.done), Snackbar.LENGTH_LONG
                    ).show()

                    val i = intent
                    startActivity(i)
                    finish()
                } else if (checkedId == R.id.arabic) {
                    sharedPref.language = "ar"

                    val locale = Locale("ar")
                    Locale.setDefault(locale)
                    val resources: Resources = getResources()
                    val config: Configuration = resources.configuration
                    config.setLocale(locale)
                    resources.updateConfiguration(config, resources.displayMetrics)
                    Snackbar.make(
                        settingsLinearLayout, getString(R.string.done), Snackbar.LENGTH_LONG
                    ).show()

                    val i = intent
                    startActivity(i)
                    finish()
                }
            }

            darkRadioGroup = findViewById(R.id.darkRadioGroup)
            dark_default = findViewById(R.id.dark_default)
            dark_on = findViewById(R.id.dark_on)
            dark_off = findViewById(R.id.dark_off)

            when (dark_mode) {
                "default" -> {
                    dark_default.isChecked = true
                }

                "on" -> {
                    dark_on.isChecked = true
                }

                else -> {
                    dark_off.isChecked = true
                }
            }

            darkRadioGroup.setOnCheckedChangeListener { group, checkedId ->
                when (checkedId) {
                    R.id.dark_default -> {
                        sharedPref.darkMode = "default"
                        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
                        Snackbar.make(
                            settingsLinearLayout, getString(R.string.done), Snackbar.LENGTH_LONG
                        ).show()
                    }

                    R.id.dark_on -> {
                        sharedPref.darkMode = "on"
                        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                        Snackbar.make(
                            settingsLinearLayout, getString(R.string.done), Snackbar.LENGTH_LONG
                        ).show()
                    }

                    R.id.dark_off -> {
                        sharedPref.darkMode = "off"
                        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                        Snackbar.make(
                            settingsLinearLayout, getString(R.string.done), Snackbar.LENGTH_LONG
                        ).show()
                    }
                }
            }

            contact_us_settings = findViewById(R.id.contact_us_settings)
            contact_us_settings.setOnClickListener {
                startActivity(Intent(this@SettingsActivity, ContactUsActivity::class.java))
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
                            this@SettingsActivity, ContactUsActivity::class.java
                        )
                    )
                }.show()
        }
    }

    override fun onBackPressed() {
        try {
            val i = Intent(
                this, MainActivity::class.java
            )
            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            finish()
            startActivity(i)
        } catch (e: Exception) {
            Log.d("osos", "onCreate: ${e.message}")
        }
        if (false) (super.onBackPressed())
    }
}
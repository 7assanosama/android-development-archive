package com.hodan_lil_motaqueen.android

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import com.hodan_lil_motaqueen.android.mangers.SharedPreferencesManger


class WelcomeActivity : AppCompatActivity() {
    private lateinit var sharedPreferencesManger: SharedPreferencesManger

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        sharedPreferencesManger = SharedPreferencesManger(this)
        AppCompatDelegate.setApplicationLocales(
            LocaleListCompat.forLanguageTags(
                sharedPreferencesManger.lang
            )
        )

        if (sharedPreferencesManger.showWelcomeScreen == "no") {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        sharedPreferencesManger.showWelcomeScreen = "no"

        hideStatusBar()
        setContentView(R.layout.activity_welcome)

        findViewById<Button>(R.id.ar).setOnClickListener {
            sharedPreferencesManger.lang = "ar"
            val i = intent
            finish()
            startActivity(i)
        }

        findViewById<Button>(R.id.en).setOnClickListener {
            sharedPreferencesManger.lang = "en"
            val i = intent
            finish()
            startActivity(i)
        }

        findViewById<Button>(R.id.next).setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }

    private fun hideStatusBar() {
        requestWindowFeature(Window.FEATURE_NO_TITLE)
        window.setFlags(
            WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN
        );
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_IMMERSIVE
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            window.setFlags(
                WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
                WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS
            );
            window.attributes.layoutInDisplayCutoutMode =
                WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES;
        }
    }
}
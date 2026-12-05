package com.the7otech.theplatform

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

class The7oServicesActivity : AppCompatActivity() {
    private lateinit var topAppBar: MaterialToolbar
    private lateinit var contact_us_our_services: CardView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_the7o_services)
        topAppBar = findViewById(R.id.the7o_servicesAppBar)
        topAppBar.setNavigationOnClickListener {
            finish()
        }

        contact_us_our_services = findViewById(R.id.contact_us_our_services)
        contact_us_our_services.setOnClickListener {
            startActivity(Intent(this@The7oServicesActivity, ContactUsActivity::class.java))
        }
    }
}
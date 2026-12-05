package com.the7otech.theplatform

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.android.material.appbar.MaterialToolbar

class ComingSoonActivity : AppCompatActivity() {
    private lateinit var topAppBar: MaterialToolbar

    private lateinit var comingSoonSupportAndAssistance: CardView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_coming_soon)

        topAppBar = findViewById(R.id.coming_soonAppBar)
        topAppBar.setNavigationOnClickListener {
            finish()
        }

        comingSoonSupportAndAssistance = findViewById(R.id.coming_soon_support_and_assistance)
        comingSoonSupportAndAssistance.setOnClickListener {
            startActivity(
                Intent(
                    this@ComingSoonActivity, ContactUsActivity::class.java
                )
            )
        }
    }
}
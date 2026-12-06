package com.the7otech.theplatform

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.WindowManager
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import java.net.URLEncoder

class ContactUsActivity : AppCompatActivity() {
    private lateinit var topAppBar: MaterialToolbar

    private lateinit var the7oContactUsGmail: CardView
    private lateinit var the7oContactUsPhone: CardView
    private lateinit var the7oContactUsFacebook: CardView
    private lateinit var the7oContactUsWhatsapp: CardView
    private lateinit var the7oContactUsTelegram: CardView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_contact_us)
        topAppBar = findViewById(R.id.the7o_contact_usAppBar)
        topAppBar.setNavigationOnClickListener {
            finish()
        }

        try {
            the7oContactUsGmail = findViewById(R.id.the7o_contact_us_gmail)
            the7oContactUsPhone = findViewById(R.id.the7o_contact_us_phone)
            the7oContactUsFacebook = findViewById(R.id.the7o_contact_us_facebook)
            the7oContactUsWhatsapp = findViewById(R.id.the7o_contact_us_whatsapp)
            the7oContactUsTelegram = findViewById(R.id.the7o_contact_us_telegram)

            the7oContactUsGmail.setOnClickListener {
                val intent = Intent(Intent.ACTION_VIEW)
                val data =
                    Uri.parse("mailto:7otechnologycenter@gmail.com?subject=${getString(R.string.app_name)}&body=")
                intent.setData(data)
                startActivity(intent)
            }
            the7oContactUsPhone.setOnClickListener {
                val intent = Intent(Intent.ACTION_DIAL)
                intent.setData(Uri.parse("tel:+201029231051"))
                startActivity(intent)
            }
            the7oContactUsFacebook.setOnClickListener {
                try {
                    startActivity(
                        Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse("https://www.facebook.com/groups/7assanosama")
                        )
                    )
                } catch (e: java.lang.Exception) {
                    Toast.makeText(this@ContactUsActivity, e.message, Toast.LENGTH_LONG).show()
                }
            }
            the7oContactUsWhatsapp.setOnClickListener {
                try {
                    val i = Intent(Intent.ACTION_VIEW)
                    i.setData(
                        Uri.parse(
                            "whatsapp://send?phone=" + "+201029231051" + "&text=" + URLEncoder.encode(
                                getString(R.string.app_name) + "\n", "UTF-8"
                            )
                        )
                    )
                    this@ContactUsActivity.startActivity(i)
                } catch (e: Exception) {
                    Toast.makeText(
                        this@ContactUsActivity,
                        getString(R.string.whatsapp_not_installed),
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
            the7oContactUsTelegram.setOnClickListener {
                try {
                    startActivity(
                        Intent(
                            Intent.ACTION_VIEW, Uri.parse("https://t.me/the7otech")
                        )
                    )
                } catch (e: java.lang.Exception) {
                    Toast.makeText(this@ContactUsActivity, e.message, Toast.LENGTH_LONG).show()
                }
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
                            this@ContactUsActivity, ContactUsActivity::class.java
                        )
                    )
                }.show()
        }
    }
}
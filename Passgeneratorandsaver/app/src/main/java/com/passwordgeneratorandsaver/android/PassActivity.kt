package com.passwordgeneratorandsaver.android

import android.app.Dialog
import android.content.ClipData
import android.content.ClipboardManager
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.slider.Slider
import kotlin.random.Random


class PassActivity : AppCompatActivity() {


    private lateinit var dbHelper: DBHelper
    private lateinit var passwords: ArrayList<PasswordModel>

    private lateinit var titleTextView: TextView
    private lateinit var passTextView: TextView

    private lateinit var lenSlide: Slider

    private lateinit var regen: Button
    private lateinit var copyPass: Button
    private lateinit var save: Button
    private lateinit var del: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pass)

        dbHelper = DBHelper(this)
        passwords = intent.extras?.getString("id")?.let { dbHelper.readPassword(it) }!!
        if (passwords.isEmpty())
            finish()

        titleTextView = findViewById(R.id.titleTextView)
        passTextView = findViewById(R.id.passTextView)
        lenSlide = findViewById(R.id.lenSlide)
        regen = findViewById(R.id.regen)
        copyPass = findViewById(R.id.copyPass)
        save = findViewById(R.id.save)
        del = findViewById(R.id.del)

        titleTextView.setOnClickListener {
            val dialog = Dialog(this, R.style.WideDialog)
            dialog.setContentView(R.layout.change_title_dialog)
            dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            val titleEditText: EditText = dialog.findViewById(R.id.titleEditText)
            titleEditText.hint = titleTextView.editableText.toString()
            dialog.findViewById<Button>(R.id.change_title).setOnClickListener(View.OnClickListener {
                titleTextView.text = titleEditText.editableText.toString()
            })
            dialog.show()
        }

        lenSlide.addOnSliderTouchListener(object : Slider.OnSliderTouchListener {
            override fun onStartTrackingTouch(slider: Slider) {}
            override fun onStopTrackingTouch(slider: Slider) {
                val dialog = Dialog(this@PassActivity, R.style.WideDialog)
                dialog.setContentView(R.layout.confirm_dialog)
                dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
                dialog.findViewById<Button>(R.id.confirm).setOnClickListener(View.OnClickListener {
                    generatePass(slider.value.toInt())
                    dialog.dismiss()
                })
                dialog.setOnDismissListener {
                    lenSlide.value = (passTextView.text.length).toFloat()
                }
                dialog.show()
            }
        })

        regen.setOnClickListener {
            val dialog = Dialog(this, R.style.WideDialog)
            dialog.setContentView(R.layout.confirm_dialog)
            dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            dialog.findViewById<Button>(R.id.confirm).setOnClickListener(View.OnClickListener {
                generatePass(lenSlide.value.toInt())
                dialog.dismiss()
            })
            dialog.show()
        }

        copyPass.setOnClickListener {
            setClipboard(passTextView.text.toString())
        }

        save.setOnClickListener {
            val dialog = Dialog(this, R.style.WideDialog)
            dialog.setContentView(R.layout.confirm_dialog)
            dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            dialog.findViewById<Button>(R.id.confirm).setOnClickListener(View.OnClickListener {
                dbHelper.updatePassword(passwords[0])
                dialog.dismiss()
            })
            dialog.show()
        }

        del.setOnClickListener {
            val dialog = Dialog(this, R.style.WideDialog)
            dialog.setContentView(R.layout.confirm_dialog)
            dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            dialog.findViewById<Button>(R.id.confirm).setOnClickListener(View.OnClickListener {
                dbHelper.deletePassword(passwords[0].id)
                dialog.dismiss()
                finish()
            })
            dialog.show()
        }

        titleTextView.text = passwords[0].title
        passTextView.text = passwords[0].pass
        lenSlide.value = (passTextView.text.length).toFloat()
    }

    private fun generatePass(len: Int) {
        val chars = listOf(
            "A",
            "B",
            "C",
            "D",
            "E",
            "F",
            "G",
            "H",
            "I",
            "J",
            "K",
            "L",
            "M",
            "N",
            "O",
            "P",
            "Q",
            "R",
            "S",
            "T",
            "U",
            "V",
            "W",
            "X",
            "Y",
            "Z",
            "a",
            "b",
            "c",
            "d",
            "e",
            "f",
            "g",
            "h",
            "i",
            "j",
            "k",
            "l",
            "m",
            "n",
            "o",
            "p",
            "q",
            "r",
            "s",
            "t",
            "u",
            "v",
            "w",
            "x",
            "y",
            "z",
            "1",
            "2",
            "3",
            "4",
            "5",
            "6",
            "7",
            "8",
            "9",
            "0",
            "!",
            "@",
            "#",
            "$",
            "%",
            "^",
            "&",
            "*",
            "(",
            ")",
            "_",
            "-",
            "=",
            "/",
            "+",
            ".",
            "[",
            "]",
            "?",
            "|",
            "<",
            ">"
        )
        val stringBuilder = StringBuilder()
        for (i in 1..len) {
            stringBuilder.append(chars[Random.nextInt(chars.size)])
        }
        passwords[0].pass=stringBuilder.toString()
        passTextView.text = passwords[0].pass
    }

    private fun setClipboard(text: String) {
        try {
            val clipboard = getSystemService(CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText(text, text)
            clipboard.setPrimaryClip(clip)
            Toast.makeText(this, getString(R.string.copyDone), Toast.LENGTH_SHORT).show()
        } catch (e: java.lang.Exception) {
            Toast.makeText(this, e.message, Toast.LENGTH_SHORT).show()
        }
    }

    override fun onBackPressed() {
        val dialog = Dialog(this, R.style.WideDialog)
        dialog.setContentView(R.layout.exit_dialog)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.findViewById<Button>(R.id.exit).setOnClickListener(View.OnClickListener {
            super.onBackPressed()
        })
        dialog.findViewById<Button>(R.id.cancel)
            .setOnClickListener(View.OnClickListener { dialog.dismiss() })
        dialog.show()
    }
}

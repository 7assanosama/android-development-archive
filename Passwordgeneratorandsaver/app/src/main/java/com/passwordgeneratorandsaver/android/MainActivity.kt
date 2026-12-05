package com.passwordgeneratorandsaver.android

import android.app.Dialog
import android.content.*
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.slider.Slider
import java.util.*
import kotlin.random.Random


class MainActivity : AppCompatActivity(), PassAdapter.OnClick {

    private lateinit var dbHelper: DBHelper
    private lateinit var passwords: ArrayList<PasswordModel>

    private lateinit var generatedPassTextView: TextView
    private lateinit var lengthSlider: Slider
    private lateinit var passRec: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (!verifyInstallerId(this)) {
            val dialog = Dialog(this, R.style.WideDialog)
            dialog.setContentView(R.layout.not_instaled_from_google)
            dialog.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            dialog.setCancelable(false)
            dialog.findViewById<View>(R.id.store).setOnClickListener {
                val appPackageName = packageName
                try {
                    startActivity(
                        Intent(
                            Intent.ACTION_VIEW, Uri.parse("market://details?id=$appPackageName")
                        )
                    )
                } catch (e: ActivityNotFoundException) {
                    startActivity(
                        Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse("https://play.google.com/store/apps/details?id=$appPackageName")
                        )
                    )
                }
            }
            dialog.show()
        }

        generatedPassTextView = findViewById(R.id.generatedPassTextView)
        lengthSlider = findViewById(R.id.lengthSlider)

        generatePass(lengthSlider.value.toInt())

        lengthSlider.addOnChangeListener(Slider.OnChangeListener { _, value, _ -> generatePass(value.toInt()) })

        findViewById<ImageView>(R.id.drawer).setOnClickListener {
            val popupMenu = PopupMenu(this, it)
            val menuInflater = popupMenu.menuInflater
            menuInflater.inflate(R.menu.appmenu, popupMenu.menu)
            popupMenu.show()
        }

        findViewById<Button>(R.id.regenerate).setOnClickListener {
            generatePass(lengthSlider.value.toInt())
        }
        findViewById<Button>(R.id.copyGeneratedPass).setOnClickListener {
            setClipboard(generatedPassTextView.text.toString())
        }
        findViewById<Button>(R.id.savepassword).setOnClickListener {
            val dialog = Dialog(this, R.style.WideDialog)
            dialog.setContentView(R.layout.save_dialog)
            dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            dialog.findViewById<Button>(R.id.save_pass).setOnClickListener(View.OnClickListener {
                    if (dialog.findViewById<TextView>(R.id.save_title).text.toString()
                            .replace(" ", "") != ""
                    ) {
                        dbHelper.insertPassword(
                            PasswordModel(
                                (passwords.size + 1).toString(),
                                dialog.findViewById<TextView>(R.id.save_title).text.toString(),
                                generatedPassTextView.text.toString()
                            )
                        )
                        val intent = intent
                        finish()
                        startActivity(intent)
                    } else {
                        Toast.makeText(this, "Add title to save", Toast.LENGTH_LONG).show()
                    }
                })
            dialog.findViewById<Button>(R.id.cancel_pass)
                .setOnClickListener(View.OnClickListener { dialog.dismiss() })
            dialog.show()
        }

        dbHelper = DBHelper(this)

        passwords = dbHelper.readAllPasswords()


        if (passwords.isEmpty()) {
            findViewById<RecyclerView>(R.id.passRec).visibility = View.GONE
            findViewById<LinearLayout>(R.id.noPassFound).visibility = View.VISIBLE
        } else {
            passRec = findViewById(R.id.passRec)
            passRec.layoutManager = LinearLayoutManager(this, RecyclerView.VERTICAL, false)
            passRec.adapter = PassAdapter(passwords, this)
        }
    }

    private fun verifyInstallerId(context: Context): Boolean {
        // A list with valid installers package name
        val validInstallers: List<String> =
            ArrayList(listOf("com.android.vending", "com.google.android.feedback"))

        // The package name of the app that has installed your app
        val installer = context.packageManager.getInstallerPackageName(context.packageName)

        // true if your app has been downloaded from Play Store
        return installer != null && validInstallers.contains(installer)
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
        generatedPassTextView.text = stringBuilder.toString()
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

    override fun onClick(id: String) {
        val i = Intent(this, PassActivity::class.java)
        i.putExtra("id", id)
        startActivity(i)
    }

    private fun rate() {
        val appPackageName = packageName
        try {
            startActivity(
                Intent(
                    Intent.ACTION_VIEW, Uri.parse("market://details?id=$appPackageName")
                )
            )
        } catch (e: ActivityNotFoundException) {
            startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://play.google.com/store/apps/details?id=$appPackageName")
                )
            )
        }
    }

    private fun shareApp() {
        val appPackageName = packageName
        try {
            val shareIntent = Intent(Intent.ACTION_SEND)
            shareIntent.type = "text/plain"
            shareIntent.putExtra(
                Intent.EXTRA_TEXT, "https://play.google.com/store/apps/details?id=$appPackageName"
            )
            startActivity(Intent.createChooser(shareIntent, getString(R.string.chose_any_app)))
        } catch (ignored: Exception) {
        }
    }

    private fun moreApps() {
        startActivity(
            Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://play.google.com/store/apps/dev?id=8448260368742725932")
            )
        )
    }

    private fun support() {
        try {
            startActivity(
                Intent(
                    Intent.ACTION_VIEW, Uri.parse("https://www.facebook.com/groups/7assanosama")
                )
            )
        } catch (e: Exception) {
            Toast.makeText(this@MainActivity, e.message, Toast.LENGTH_LONG).show()
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.rateApp -> {
                rate()
            }

            R.id.shareApp -> {
                shareApp()
            }

            R.id.moreApps -> {
                moreApps()
            }

            R.id.support -> {
                support()
            }
        }
        return super.onOptionsItemSelected(item)
    }

    @Deprecated("Deprecated in Java")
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

package com.quran_for_phone.android

import android.app.ActivityManager
import android.app.Dialog
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.pm.ActivityInfo
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.graphics.pdf.PdfRenderer
import android.graphics.pdf.PdfRenderer.Page
import android.net.Uri
import android.os.*
import android.util.Log
import android.view.MenuItem
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.slider.Slider
import com.google.android.material.switchmaterial.SwitchMaterial
import java.io.File
import java.io.FileOutputStream
import java.util.*
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors


class MainActivity : AppCompatActivity(), IndexAdapter.OnClick, BookmarksAdapter.ItemClickListener {
    private lateinit var drawerLayout: DrawerLayout
    private lateinit var dialog: Dialog
    private val fileName = "q.pdf"
    private lateinit var pdfRenderer: PdfRenderer
    private lateinit var pdfPage: Page
    private lateinit var rec: RecyclerView
    private var pages: ArrayList<File> = ArrayList()
    private val soura = listOf(
        Soura("الفاتحة", 1),
        Soura("البقرة", 2),
        Soura("آل عمران", 45),
        Soura("النساء", 69),
        Soura("المائدة", 95),
        Soura("الأنعام", 115),
        Soura("الأعراف", 136),
        Soura("الأنفال", 160),
        Soura("التوبة", 169),
        Soura("يونس", 187),
        Soura("هود", 199),
        Soura("يوسف", 212),
        Soura("الرعد", 225),
        Soura("إبراهيم", 231),
        Soura("الحجر", 237),
        Soura("النحل", 242),
        Soura("الإسراء", 255),
        Soura("الكهف", 266),
        Soura("مريم", 277),
        Soura("طه", 284),
        Soura("الأنبياء", 294),
        Soura("الحج", 303),
        Soura("المؤمنون", 311),
        Soura("النور", 319),
        Soura("الفرقان", 329),
        Soura("الشعراء", 335),
        Soura("النمل", 345),
        Soura("القصص", 354),
        Soura("العنكبوت", 364),
        Soura("الروم", 371),
        Soura("لقمان", 377),
        Soura("السجدة", 381),
        Soura("الأحزاب", 383),
        Soura("سبأ", 393),
        Soura("فاطر", 399),
        Soura("يس", 404),
        Soura("الصافات", 410),
        Soura("ص", 417),
        Soura("الزمر", 422),
        Soura("غافر", 431),
        Soura("فصلت", 439),
        Soura("الشورى", 445),
        Soura("الزخرف", 451),
        Soura("الدخان", 457),
        Soura("الجاثية", 460),
        Soura("الأحقاف", 464),
        Soura("محمد", 468),
        Soura("الفتح", 472),
        Soura("الحجرات", 477),
        Soura("ق", 479),
        Soura("الذاريات", 482),
        Soura("الطور", 485),
        Soura("النجم", 487),
        Soura("القمر", 490),
        Soura("الرحمن", 493),
        Soura("الواقعة", 496),
        Soura("الحديد", 500),
        Soura("المجادلة", 504),
        Soura("الحشر", 507),
        Soura("الممتحنة", 510),
        Soura("الصف", 513),
        Soura("الجمعة", 515),
        Soura("المنافقون", 516),
        Soura("التغابن", 518),
        Soura("الطلاق", 520),
        Soura("التحريم", 522),
        Soura("الملك", 524),
        Soura("القلم", 526),
        Soura("الحاقة", 529),
        Soura("المعارج", 531),
        Soura("نوح", 533),
        Soura("الجن", 535),
        Soura("المزّمِّل", 537),
        Soura("المدّثر", 538),
        Soura("القيامة", 540),
        Soura("الإنسان", 542),
        Soura("المرسلات", 544),
        Soura("النبأ", 545),
        Soura("النازعات", 547),
        Soura("عبس", 549),
        Soura("التكوير", 550),
        Soura("الإنفطار", 551),
        Soura("المطففين", 552),
        Soura("الانشقاق", 553),
        Soura("البروج", 554),
        Soura("الطارق", 555),
        Soura("الأعلى", 556),
        Soura("الغاشية", 557),
        Soura("الفجر", 557),
        Soura("البلد", 559),
        Soura("الشمس", 559),
        Soura("الليل", 560),
        Soura("الضحى", 561),
        Soura("الشرح", 561),
        Soura("التين", 562),
        Soura("العلق", 562),
        Soura("القدر", 563),
        Soura("البينة", 563),
        Soura("الزلزلة", 564),
        Soura("العاديات", 564),
        Soura("القارعة", 565),
        Soura("التكاثر", 565),
        Soura("العصر", 566),
        Soura("الهُمَزَة", 566),
        Soura("الفيل", 566),
        Soura("قريش", 567),
        Soura("الماعون", 567),
        Soura("الكوثر", 567),
        Soura("الكافرون", 568),
        Soura("النصر", 568),
        Soura("المسد", 568),
        Soura("الإخلاص", 569),
        Soura("الفلق", 569),
        Soura("الناس", 569)
    )
    private val goozaa = listOf(
        Soura("الجزء الأول", 1),
        Soura("الجزء الثاني", 20),
        Soura("الجزء الثالث", 38),
        Soura("الجزء الرابع", 56),
        Soura("الجزء الخامس", 73),
        Soura("الجزء السادس", 91),
        Soura("الجزء السابع", 109),
        Soura("الجزء الثامن", 128),
        Soura("الجزء التاسع", 146),
        Soura("الجزء العاشر", 164),
        Soura("الجزء الحادي عشر", 181),
        Soura("الجزء الثاني عشر", 200),
        Soura("الجزء الثالث عشر", 219),
        Soura("الجزء الرابع عشر", 237),
        Soura("الجزء الخامس عشر", 255),
        Soura("الجزء السادس عشر", 274),
        Soura("الجزء السابع عشر", 294),
        Soura("الجزء الثامن عشر", 311),
        Soura("الجزء التاسع عشر", 331),
        Soura("الجزء العشرون", 350),
        Soura("الجزء الحادى والعشرون", 368),
        Soura("الجزء الثاني والعشرون", 387),
        Soura("الجزء الثالث والعشرون", 406),
        Soura("الجزء الرابع والعشرون", 426),
        Soura("الجزء الخامس والعشرون", 444),
        Soura("الجزء السادس والعشرون", 464),
        Soura("الجزء السابع والعشرون", 483),
        Soura("الجزء الثامن والعشرون", 504),
        Soura("الجزء التاسع والعشرون", 524),
        Soura("الجزء الثلاثون", 545)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.decorView.layoutDirection = View.LAYOUT_DIRECTION_RTL
        supportRequestWindowFeature(Window.FEATURE_NO_TITLE)
        window.setFlags(
            WindowManager.LayoutParams.FLAG_FULLSCREEN,
            WindowManager.LayoutParams.FLAG_FULLSCREEN
        )
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_IMMERSIVE
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            window.setFlags(
                WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
                WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS
            )
            window.attributes.layoutInDisplayCutoutMode =
                WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES
        }
        setContentView(R.layout.activity_main)

        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)

        drawerLayout = findViewById(R.id.drawer_layout)
        findViewById<FloatingActionButton>(R.id.fab).setOnClickListener {
            drawerLayout.openDrawer(
                GravityCompat.START
            )
        }

        rec = findViewById(R.id.rec)

        // dialog
        dialog = Dialog(this)
        dialog.setContentView(R.layout.load_dialog)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.setCancelable(false)
        dialog.show()

        val executor: ExecutorService = Executors.newSingleThreadExecutor()
        val handler = Handler(Looper.getMainLooper())
        executor.execute {
            val cacheFile = File(cacheDir, fileName)
            if (!cacheFile.exists()) {
                val input = resources.openRawResource(R.raw.quran)
                val output = FileOutputStream(cacheFile)
                val buffer = ByteArray(1024)
                var size: Int
                while (input.read(buffer).also { size = it } != -1) {
                    output.write(buffer, 0, size)
                }
                input.close()
                output.close()
            }
            val parcelFileDescriptor =
                ParcelFileDescriptor.open(
                    cacheFile,
                    ParcelFileDescriptor.MODE_READ_ONLY
                )
            pdfRenderer = PdfRenderer(parcelFileDescriptor)
            // get PDF
            try {
                pages.clear()
                val imgs: File = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                    File(
                        dataDir.absolutePath + "/imgs/"
                    )
                } else {
                    File(
                        filesDir.absolutePath + "/imgs/"
                    )
                }
                if (imgs.exists()) {
                    imgs.listFiles { _, name ->
                        name.lowercase(java.util.Locale.getDefault()).endsWith(".png")
                    }?.let {
                        if (it.size == pdfRenderer.pageCount) {
                            for (i in 0 until pdfRenderer.pageCount) {
                                val file = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                                    File(
                                        dataDir,
                                        "/imgs/$i.png"
                                    )
                                } else {
                                    File(
                                        filesDir,
                                        "/imgs/$i.png"
                                    )
                                }
                                pages.add(file)
                            }
                        } else {
                            for (element in it) {
                                element.delete()
                            }
                            imgs.delete()
                            val i = intent
                            startActivity(i)
                            finish()
                        }
                    }
                } else {
                    if (imgs.exists()) if (imgs.isDirectory) {
                        val children = imgs.list()
                        for (element in children!!) {
                            File(element).delete()
                        }
                    }
                    imgs.mkdirs()
                    for (i in 0 until pdfRenderer.pageCount) {
                        pdfPage = pdfRenderer.openPage(i)
                        val bitmap =
                            Bitmap.createBitmap(
                                pdfPage.width,
                                pdfPage.height,
                                Bitmap.Config.ARGB_8888
                            )
                        pdfPage.render(bitmap, null, null, Page.RENDER_MODE_FOR_DISPLAY)
                        val file = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                            File(
                                dataDir,
                                "/imgs/$i.png"
                            )
                        } else {
                            File(
                                filesDir,
                                "/imgs/$i.png"
                            )
                        }
                        val out = FileOutputStream(file)
                        bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
                        pages.add(file)
                        pdfPage.close()
                    }
                }
            } catch (e: java.lang.Exception) {
                Log.d("osos", "onCreate: " + e.message)
            }


            handler.post {
                dialog.dismiss()
                if (PrefManger(this).getViewType() == 2) {
                    rec.layoutManager =
                        LinearLayoutManager(this, RecyclerView.HORIZONTAL, false)
                    rec.adapter = MyAdapter(pages)
                    (rec.layoutManager as LinearLayoutManager).scrollToPositionWithOffset(
                        PrefManger(
                            this
                        ).getLastPage(), 99
                    )
                } else {
                    rec.layoutManager = LinearLayoutManager(this, RecyclerView.VERTICAL, false)
                    rec.adapter = MyAdapter(pages)
                    (rec.layoutManager as LinearLayoutManager).scrollToPositionWithOffset(
                        PrefManger(
                            this
                        ).getLastPage(), 99
                    )
                }
            }
        }
    }

    private fun tafseer() {
        try {
            startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("market://details?id=com.tafser_mousar.android")
                )
            )
        } catch (e: ActivityNotFoundException) {
            startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://play.google.com/store/apps/details?id=com.tafser_mousar.android")
                )
            )
        }
    }

    private fun support() {
        try {
            startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://www.facebook.com/groups/7assanosama")
                )
            )
        } catch (e: java.lang.Exception) {
            Toast.makeText(this@MainActivity, e.message, Toast.LENGTH_LONG).show()
        }
    }

    private fun shareApp() {
        try {
            val shareIntent = Intent(Intent.ACTION_SEND)
            shareIntent.type = "text/plain"
            shareIntent.putExtra(
                Intent.EXTRA_TEXT,
                "https://play.google.com/store/apps/details?id=$packageName"
            )
            startActivity(Intent.createChooser(shareIntent, getString(R.string.chose_any_app)))
        } catch (ignored: Exception) {
        }
    }

    private fun rate() {
        try {
            startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("market://details?id=$packageName")
                )
            )
        } catch (e: ActivityNotFoundException) {
            startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://play.google.com/store/apps/details?id=$packageName")
                )
            )
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.sebhaa -> {
                startActivity(Intent(this, SebhaaActivity::class.java))
            }
            R.id.add_bookmark -> {
                val layoutManager = rec.layoutManager as LinearLayoutManager
                val p = layoutManager.findFirstVisibleItemPosition()
                // dialog
                val dialog = Dialog(this, R.style.WideDialog)
                dialog.setContentView(R.layout.load_dialog)
                dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
                dialog.setCancelable(false)
                dialog.show()

                val prefMange = PrefManger(this)
                val values: String? = prefMange.getBookmarks()
                val st = StringTokenizer(values, ",")
                var signed = false
                val integers = IntArray(st.countTokens())
                for (i in integers.indices) {
                    integers[i] = st.nextToken().toInt()
                }
                for (i in integers) {
                    if (i == p) {
                        signed = true
                        break
                    }
                }
                if (signed) {
                    Toast.makeText(this, "موجوده بالفعل", Toast.LENGTH_SHORT).show()
                } else {
                    if (values == "") prefMange.setBookmarks("$p,") else prefMange.setBookmarks("$values$p,")
                    Toast.makeText(this, "تمت الأضافه بنجاح", Toast.LENGTH_SHORT).show()
                }

                dialog.dismiss()
            }
            R.id.bookmarks -> {
                dialog = Dialog(this, R.style.WideDialog)
                dialog.setContentView(R.layout.bookmarks_dialog)
                dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
                val bookmarksRecyclerView =
                    dialog.findViewById<RecyclerView>(R.id.bookmarksRecyclerView)

                val prefMange = PrefManger(this)
                val values: String? = prefMange.getBookmarks()
                val st = StringTokenizer(values, ",")
                val integers: ArrayList<Int> = ArrayList()
                try {
                    while (true) {
                        integers.add(st.nextToken().toInt())
                    }
                } catch (ignored: java.lang.Exception) {
                }
                if (integers.size == 0) {
                    bookmarksRecyclerView.visibility = View.GONE
                    dialog.findViewById<TextView>(R.id.no_bookmarks_found).visibility =
                        View.VISIBLE
                } else {
                    bookmarksRecyclerView.layoutManager =
                        LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
                    val adapter = BookmarksAdapter(this, getBookmarksBitmaps(integers), integers)
                    adapter.setClickListener(this)
                    bookmarksRecyclerView.adapter = adapter
                }
                dialog.show()
            }
            R.id.index -> {
                // dialog
                dialog = Dialog(this, R.style.WideDialog)
                dialog.setContentView(R.layout.index_dialog)
                dialog.setCancelable(true)
                dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
                val index_rec = dialog.findViewById<RecyclerView>(R.id.index_rec)
                index_rec.layoutManager = LinearLayoutManager(this, RecyclerView.VERTICAL, false)
                index_rec.adapter = IndexAdapter(soura, this)
                dialog.show()
            }
            R.id.elagzzaa -> {
                // dialog
                dialog = Dialog(this, R.style.WideDialog)
                dialog.setContentView(R.layout.index_dialog)
                dialog.setCancelable(true)
                dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
                val index_rec = dialog.findViewById<RecyclerView>(R.id.index_rec)
                index_rec.layoutManager = LinearLayoutManager(this, RecyclerView.VERTICAL, false)
                index_rec.adapter = IndexAdapter(goozaa, this)
                dialog.show()
            }
            R.id.view_type -> {
                // dialog
                val dialog = Dialog(this, R.style.WideDialog)
                dialog.setContentView(R.layout.display_settings_dialog)
                dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
                dialog.findViewById<Button>(R.id.verView)
                    .setOnClickListener {
                        PrefManger(this).setViewType(1)
                        dialog.dismiss()
                        val i = intent
                        startActivity(i)
                        finish()
                    }
                dialog.findViewById<Button>(R.id.horizView)
                    .setOnClickListener {
                        PrefManger(this).setViewType(2)
                        dialog.dismiss()
                        val i = intent
                        startActivity(i)
                        finish()
                    }
                dialog.show()
            }
            R.id.rotate -> {
                requestedOrientation =
                    if (requestedOrientation == ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE)
                        ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
                    else
                        ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
            }
            R.id.notify -> {
                val prefMange = PrefManger(this)
                dialog = Dialog(this, R.style.WideDialog)
                dialog.setContentView(R.layout.zekr_dialog)
                dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
                val z1 = dialog.findViewById<SwitchMaterial>(R.id.z1)
                z1.isChecked = prefMange.getZ1()
                z1.setOnCheckedChangeListener { _, isChecked ->
                    prefMange.setZ1(isChecked)
                    if (!isMyServiceRunning(AzkarService::class.java)) Toast.makeText(
                        this,
                        "لتطبيق التغييرات اعد تشغل التطبيق",
                        Toast.LENGTH_SHORT
                    ).show()
                }
                val z2 = dialog.findViewById<SwitchMaterial>(R.id.z2)
                z2.isChecked = prefMange.getZ2()
                z2.setOnCheckedChangeListener { _, isChecked ->
                    prefMange.setZ2(isChecked)
                    if (!isMyServiceRunning(AzkarService::class.java)) Toast.makeText(
                        this,
                        "لتطبيق التغييرات اعد تشغل التطبيق",
                        Toast.LENGTH_SHORT
                    ).show()
                }
                val z3 = dialog.findViewById<SwitchMaterial>(R.id.z3)
                z3.isChecked = prefMange.getZ3()
                z3.setOnCheckedChangeListener { _, isChecked ->
                    prefMange.setZ3(isChecked)
                    if (!isMyServiceRunning(AzkarService::class.java)) Toast.makeText(
                        this,
                        "لتطبيق التغييرات اعد تشغل التطبيق",
                        Toast.LENGTH_SHORT
                    ).show()
                }
                val z4 = dialog.findViewById<SwitchMaterial>(R.id.z4)
                z4.isChecked = prefMange.getZ4()
                z4.setOnCheckedChangeListener { _, isChecked ->
                    prefMange.setZ4(isChecked)
                    if (!isMyServiceRunning(AzkarService::class.java)) Toast.makeText(
                        this,
                        "لتطبيق التغييرات اعد تشغل التطبيق",
                        Toast.LENGTH_SHORT
                    ).show()
                }
                val time = dialog.findViewById<Slider>(R.id.timeSlider)
                time.value = prefMange.getTime()
                time.addOnChangeListener { _, value, _ -> prefMange.setTime(value) }
                dialog.show()
            }
            R.id.tafseer -> {
                tafseer()
            }
            R.id.support -> {
                support()
            }
            R.id.shareApp -> {
                shareApp()
            }
            R.id.rateApp -> {
                rate()
            }
        }
        return super.onOptionsItemSelected(item)
    }

    private fun isMyServiceRunning(serviceClass: Class<*>): Boolean {
        val manager = getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        for (service in manager.getRunningServices(Int.MAX_VALUE)) {
            if (serviceClass.name == service.service.className) {
                return true
            }
        }
        return false
    }

    data class Soura(val title: String, val pageNum: Int)

    override fun onClick(position: Int) {
        dialog.dismiss()
        drawerLayout.close()
        (rec.layoutManager as LinearLayoutManager).scrollToPositionWithOffset(
            position, 99
        )
    }

    override fun onItemClick(view: View?, position: Int, remove: Boolean) {
        val prefMange = PrefManger(this)
        val values: String? = prefMange.getBookmarks()
        val st = StringTokenizer(values, ",")
        val integers: ArrayList<Int> = ArrayList()
        try {
            while (true) {
                integers.add(st.nextToken().toInt())
            }
        } catch (ignored: java.lang.Exception) {
        }
        if (remove) {
            integers.removeAt(position)
            prefMange.setBookmarks("")
            val value = StringBuilder()
            for (i in integers) {
                value.append(i).append(",")
            }
            prefMange.setBookmarks(value.toString())
            dialog.dismiss()
            drawerLayout.close()
            Toast.makeText(this, "تمت ازاله العلامه المرجعيه", Toast.LENGTH_SHORT).show()
        } else {
            (rec.layoutManager as LinearLayoutManager).scrollToPositionWithOffset(
                integers.get(position), 99
            )
            dialog.dismiss()
            drawerLayout.close()
        }
    }

    private fun getBookmarksBitmaps(integers: ArrayList<Int>): ArrayList<Bitmap> {
        val bitmaps: ArrayList<Bitmap> = ArrayList()
        for (p in integers) {
            bitmaps.add(BitmapFactory.decodeFile(pages[p].absolutePath))
        }
        return bitmaps
    }

    override fun onDestroy() {
        val layoutManager = rec.layoutManager as LinearLayoutManager
        PrefManger(this).setLastPage(layoutManager.findFirstVisibleItemPosition())
        super.onDestroy()
    }

    override fun onBackPressed() {
        dialog = Dialog(this, R.style.WideDialog)
        dialog.setContentView(R.layout.exit_dialog)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.findViewById<Button>(R.id.cancel).setOnClickListener {
            dialog.dismiss()
        }
        dialog.findViewById<Button>(R.id.exit).setOnClickListener {
            dialog.dismiss()
            super.onBackPressed()
        }
        dialog.show()
    }
}

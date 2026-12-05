package com.tafser_mousar.android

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
        Soura("الفاتحة", 16),
        Soura("البقرة", 17),
        Soura("آل عمران", 65),
        Soura("النساء", 92),
        Soura("المائدة", 121),
        Soura("الأنعام", 143),
        Soura("الأعراف", 166),
        Soura("الأنفال", 192),
        Soura("التوبة", 202),
        Soura("يونس", 223),
        Soura("هود", 236),
        Soura("يوسف", 250),
        Soura("الرعد", 264),
        Soura("إبراهيم", 270),
        Soura("الحجر", 277),
        Soura("النحل", 282),
        Soura("الإسراء", 297),
        Soura("الكهف", 308),
        Soura("مريم", 320),
        Soura("طه", 327),
        Soura("الأنبياء", 337),
        Soura("الحج", 346),
        Soura("المؤمنون", 357),
        Soura("النور", 365),
        Soura("الفرقان", 374),
        Soura("الشعراء", 382),
        Soura("النمل", 392),
        Soura("القصص", 400),
        Soura("العنكبوت", 411),
        Soura("الروم", 419),
        Soura("لقمان", 426),
        Soura("السجدة", 430),
        Soura("الأحزاب", 433),
        Soura("سبأ", 443),
        Soura("فاطر", 449),
        Soura("يس", 455),
        Soura("الصافات", 461),
        Soura("ص", 468),
        Soura("الزمر", 473),
        Soura("غافر", 482),
        Soura("فصلت", 492),
        Soura("الشورى", 498),
        Soura("الزخرف", 504),
        Soura("الدخان", 511),
        Soura("الجاثية", 514),
        Soura("الأحقاف", 517),
        Soura("محمد", 522),
        Soura("الفتح", 526),
        Soura("الحجرات", 530),
        Soura("ق", 533),
        Soura("الذاريات", 535),
        Soura("الطور", 538),
        Soura("النجم", 540),
        Soura("القمر", 543),
        Soura("الرحمن", 546),
        Soura("الواقعة", 549),
        Soura("الحديد", 552),
        Soura("المجادلة", 557),
        Soura("الحشر", 560),
        Soura("الممتحنة", 564),
        Soura("الصف", 566),
        Soura("الجمعة", 568),
        Soura("المنافقون", 569),
        Soura("التغابن", 571),
        Soura("الطلاق", 573),
        Soura("التحريم", 575),
        Soura("الملك", 577),
        Soura("القلم", 579),
        Soura("الحاقة", 581),
        Soura("المعارج", 583),
        Soura("نوح", 585),
        Soura("الجن", 587),
        Soura("المزّمِّل", 589),
        Soura("المدّثر", 590),
        Soura("القيامة", 592),
        Soura("الإنسان", 593),
        Soura("المرسلات", 595),
        Soura("النبأ", 597),
        Soura("النازعات", 598),
        Soura("عبس", 600),
        Soura("التكوير", 601),
        Soura("الإنفطار", 602),
        Soura("المطففين", 602),
        Soura("الانشقاق", 604),
        Soura("البروج", 605),
        Soura("الطارق", 606),
        Soura("الأعلى", 606),
        Soura("الغاشية", 607),
        Soura("الفجر", 608),
        Soura("البلد", 609),
        Soura("الشمس", 610),
        Soura("الليل", 610),
        Soura("الضحى", 611),
        Soura("الشرح", 611),
        Soura("التين", 612),
        Soura("العلق", 612),
        Soura("القدر", 613),
        Soura("البينة", 613),
        Soura("الزلزلة", 614),
        Soura("العاديات", 614),
        Soura("القارعة", 615),
        Soura("التكاثر", 615),
        Soura("العصر", 616),
        Soura("الهُمَزَة", 616),
        Soura("الفيل", 616),
        Soura("قريش", 617),
        Soura("الماعون", 617),
        Soura("الكوثر", 617),
        Soura("الكافرون", 618),
        Soura("النصر", 618),
        Soura("المسد", 618),
        Soura("الإخلاص", 619),
        Soura("الفلق", 619),
        Soura("الناس", 619)
    )
    private val goozaa = listOf(
        Soura("الجزء الأول", 16),
        Soura("الجزء الثاني", 37),
        Soura("الجزء الثالث", 57),
        Soura("الجزء الرابع", 77),
        Soura("الجزء الخامس", 97),
        Soura("الجزء السادس", 117),
        Soura("الجزء السابع", 136),
        Soura("الجزء الثامن", 157),
        Soura("الجزء التاسع", 177),
        Soura("الجزء العاشر", 197),
        Soura("الجزء الحادي عشر", 216),
        Soura("الجزء الثاني عشر", 237),
        Soura("الجزء الثالث عشر", 257),
        Soura("الجزء الرابع عشر", 277),
        Soura("الجزء الخامس عشر", 297),
        Soura("الجزء السادس عشر", 317),
        Soura("الجزء السابع عشر", 337),
        Soura("الجزء الثامن عشر", 357),
        Soura("الجزء التاسع عشر", 377),
        Soura("الجزء العشرون", 397),
        Soura("الجزء الحادى والعشرون", 417),
        Soura("الجزء الثاني والعشرون", 437),
        Soura("الجزء الثالث والعشرون", 457),
        Soura("الجزء الرابع والعشرون", 477),
        Soura("الجزء الخامس والعشرون", 497),
        Soura("الجزء السادس والعشرون", 517),
        Soura("الجزء السابع والعشرون", 537),
        Soura("الجزء الثامن والعشرون", 557),
        Soura("الجزء التاسع والعشرون", 577),
        Soura("الجزء الثلاثون", 597)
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
                    Uri.parse("market://details?id=com.quran_for_phone.android")
                )
            )
        } catch (e: ActivityNotFoundException) {
            startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://play.google.com/store/apps/details?id=com.quran_for_phone.android")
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

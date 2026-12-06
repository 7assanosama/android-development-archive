package com.the7otech.theplatform

import android.app.Dialog
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.updateLayoutParams
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.VideoSize
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.firestore.FirebaseFirestoreSettings
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.google.firebase.storage.ktx.storage
import com.the7otech.theplatform.adapters.LocationsAdapter
import com.the7otech.theplatform.adapters.TeacherSocialLinkAdapter
import com.the7otech.theplatform.model.LocationItemModel
import com.the7otech.theplatform.model.TeacherSocialLinkItemModel


class TeacherActivity : AppCompatActivity() {
    private var linksData = ArrayList<TeacherSocialLinkItemModel>()
    private lateinit var teacherSocialLinkAdapter: TeacherSocialLinkAdapter
    private var locationsData = ArrayList<LocationItemModel>()
    private lateinit var locationsAdapter: LocationsAdapter

    private lateinit var topAppBar: MaterialToolbar

    private lateinit var teacherLinearLayout: LinearLayout

    private lateinit var teacherImg: ImageView
    private lateinit var teacherName: TextView
    private lateinit var teacherBio: TextView
    private lateinit var teacherContent: TextView

    private lateinit var teacherVideoCard: CardView
    private lateinit var teacherVideo: PlayerView

    private lateinit var teacherEmailCard: CardView
    private lateinit var teacherEmailText: TextView

    private lateinit var teacherPhoneCard: CardView
    private lateinit var teacherPhoneText: TextView

    private lateinit var teacherLinks: LinearLayout
    private lateinit var teacherLinksRec: RecyclerView

    private lateinit var teacherLocations: LinearLayout
    private lateinit var teacherLocationsRec: RecyclerView

    private lateinit var dialog: Dialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_teacher)
        topAppBar = findViewById(R.id.teacherAppBar)
        topAppBar.setNavigationOnClickListener {
            finish()
        }

        dialog = Dialog(this, R.style.WideDialog)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT));
        dialog.setContentView(R.layout.loading_dialog)
        dialog.setCancelable(false)
        dialog.show()

        try {
            val db = Firebase.firestore
            val settings = FirebaseFirestoreSettings.Builder().setPersistenceEnabled(false).build()
            db.firestoreSettings = settings

            if (intent.extras == null) finish()
            if (intent.extras!!.getString("uid") == null) finish()
            if (intent.extras!!.getString("uid") == "") finish()

            teacherLinearLayout = findViewById(R.id.teacherLinearLayout)
            teacherImg = findViewById(R.id.teacher_img)
            teacherName = findViewById(R.id.teacher_name)
            teacherBio = findViewById(R.id.teacher_bio)
            teacherContent = findViewById(R.id.teacher_content)
            teacherVideoCard = findViewById(R.id.teacher_video_card)
            teacherVideo = findViewById(R.id.teacher_video)
            teacherEmailCard = findViewById(R.id.teacher_email_card)
            teacherEmailText = findViewById(R.id.teacher_email_text)
            teacherPhoneCard = findViewById(R.id.teacher_phone_card)
            teacherPhoneText = findViewById(R.id.teacher_phone_text)
            teacherLinks = findViewById(R.id.teacher_links)
            teacherLinksRec = findViewById(R.id.teacher_links_rec)
            teacherLocations = findViewById(R.id.teacher_locations)
            teacherLocationsRec = findViewById(R.id.teacher_locations_rec)

            db.collection("portfolio").document(intent.extras!!.getString("uid")!!).get()
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val document = task.result

                        teacherImg.setImageResource(R.drawable.ic_logo)

                        if (document.get("portfolioPicture").toString() != "") {
                            val requestOptions = RequestOptions()
                            requestOptions.placeholder(R.drawable.ic_downloading)
                            requestOptions.error(R.drawable.ic_user_vector)

                            val storageRef = Firebase.storage.reference.child(
                                document.get("portfolioPicture").toString()
                            )

                            storageRef.downloadUrl.addOnSuccessListener { uri ->
                                Glide.with(this).load(uri).apply(requestOptions).into(teacherImg)
                            }.addOnFailureListener {
                                teacherImg.setImageResource(R.drawable.ic_user_vector)
                            }
                        }

                        topAppBar.title = document.get("portfolioName").toString()

                        teacherName.text = document.get("portfolioName").toString()
                        teacherBio.text = document.get("portfolioBio").toString()
                        teacherContent.text = document.get("portfolioContent").toString()

                        if (document.get("portfolioVideo").toString() != "") {
                            val storageRef = Firebase.storage.reference.child(
                                document.get("portfolioVideo").toString()
                            )

                            storageRef.downloadUrl.addOnSuccessListener { uri ->
                                val player = ExoPlayer.Builder(this).build()
                                teacherVideo.player = player
                                val mediaItem = MediaItem.fromUri(uri)
                                player.setMediaItem(mediaItem)
                                player.prepare()
                                player.addListener(object : Player.Listener {
                                    override fun onPlaybackStateChanged(@Player.State state: Int) {
                                        if (state == Player.STATE_READY) {

                                            teacherVideoCard.visibility = View.VISIBLE
                                        }
                                    }

                                    override fun onVideoSizeChanged(videoSize: VideoSize) {
                                        super.onVideoSizeChanged(videoSize)
                                        teacherVideo.updateLayoutParams {
                                            height =
                                                (teacherVideo.measuredWidth * videoSize.height) / videoSize.width
                                        }
                                        if (linksData.size != 0) {
                                            teacherLinksRec.updateLayoutParams {
                                                height = teacherLinksRec.measuredHeight
                                            }
                                        }
                                        if (locationsData.size != 0) {
                                            teacherLocationsRec.updateLayoutParams {
                                                height = teacherLocationsRec.measuredHeight
                                            }
                                        }
                                    }
                                })
                            }
                        }

                        if (document.get("portfolioEmail").toString() != "") {
                            teacherEmailCard.visibility = View.VISIBLE
                            teacherEmailText.text = document.get("portfolioEmail").toString()
                            teacherEmailCard.setOnClickListener {
                                val clipboard: ClipboardManager =
                                    getSystemService(CLIPBOARD_SERVICE) as ClipboardManager
                                val clip = ClipData.newPlainText(
                                    "portfolioEmail", document.get("portfolioEmail").toString()
                                )
                                clipboard.setPrimaryClip(clip)
                                Snackbar.make(
                                    teacherLinearLayout,
                                    getString(R.string.successfully_copied_to_clipboard),
                                    Snackbar.LENGTH_SHORT
                                ).show()
                            }
                        }

                        if (document.get("portfolioPhone").toString() != "") {
                            teacherPhoneCard.visibility = View.VISIBLE
                            teacherPhoneText.text = document.get("portfolioPhone").toString()
                            teacherPhoneCard.setOnClickListener {
                                val clipboard: ClipboardManager =
                                    getSystemService(CLIPBOARD_SERVICE) as ClipboardManager
                                val clip = ClipData.newPlainText(
                                    "portfolioPhone", document.get("portfolioPhone").toString()
                                )
                                clipboard.setPrimaryClip(clip)
                                Snackbar.make(
                                    teacherLinearLayout,
                                    getString(R.string.successfully_copied_to_clipboard),
                                    Snackbar.LENGTH_SHORT
                                ).show()
                            }
                        }

                        try {
                            val portfolioSocialLinks: ArrayList<HashMap<*, *>> =
                                document.get("portfolioSocialLinks") as ArrayList<HashMap<*, *>>

                            for (i in portfolioSocialLinks) {
                                linksData.add(
                                    TeacherSocialLinkItemModel(
                                        link = i["link"].toString(), title = i["title"].toString()
                                    )
                                )
                            }

                            teacherLinksRec.layoutManager = LinearLayoutManager(this)
                            teacherSocialLinkAdapter =
                                TeacherSocialLinkAdapter(this@TeacherActivity, linksData)
                            teacherLinksRec.adapter = teacherSocialLinkAdapter
                            if (portfolioSocialLinks.isNotEmpty()) {
                                teacherLinks.visibility = View.VISIBLE
                            }
                        } catch (_: Exception) {
                        }

                        try {
                            val portfolioLocations: ArrayList<HashMap<*, *>> =
                                document.get("portfolioLocations") as ArrayList<HashMap<*, *>>

                            for (i in portfolioLocations) {
                                locationsData.add(
                                    LocationItemModel(
                                        location = i["location"].toString(),
                                        workTime = i["workTime"].toString()
                                    )
                                )
                            }

                            teacherLocationsRec.layoutManager = LinearLayoutManager(this)
                            locationsAdapter = LocationsAdapter(this@TeacherActivity, locationsData)
                            teacherLocationsRec.adapter = locationsAdapter

                            if (portfolioLocations.isNotEmpty()) {
                                teacherLocations.visibility = View.VISIBLE
                            }
                        } catch (_: Exception) {
                        }

                        dialog.dismiss()
                    } else {
                        dialog.dismiss()
                        MaterialAlertDialogBuilder(this).setTitle(getString(R.string.we_apologize_an_error_occurred))
                            .setMessage(getString(R.string.noDataFound)).setCancelable(false)
                            .setNegativeButton(getString(R.string.exit)) { _, _ ->
                                finish()
                            }.setPositiveButton(getString(R.string.contact_us)) { _, _ ->
                                startActivity(
                                    Intent(
                                        this@TeacherActivity, ContactUsActivity::class.java
                                    )
                                )
                            }.show()
                    }
                }
        } catch (e: Exception) {
            Log.d("osos", "onCreate: ${e.message}")
            dialog.dismiss()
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
                            this@TeacherActivity, ContactUsActivity::class.java
                        )
                    )
                }.show()
        }
    }
}
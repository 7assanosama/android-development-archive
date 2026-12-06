package com.the7otech.theplatform

import android.app.Dialog
import android.content.Intent
import android.content.pm.ActivityInfo
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.webkit.URLUtil
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import com.bumptech.glide.Glide
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreSettings
import com.google.firebase.firestore.QuerySnapshot
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.google.firebase.storage.ktx.storage
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView
import java.net.URL
import java.util.regex.Matcher
import java.util.regex.Pattern


class LessonActivity : AppCompatActivity() {
    private lateinit var topAppBar: MaterialToolbar

    private lateinit var auth: FirebaseAuth
    private lateinit var currentUser: FirebaseUser
    private lateinit var db: FirebaseFirestore

    private lateinit var lessonLinearLayout: LinearLayout
    private lateinit var lessonNoDataFound: LinearLayout
    private lateinit var lessonLayout: LinearLayout
    private lateinit var videoLayout: LinearLayout

    private lateinit var playVideo: PlayerView
    private lateinit var player: ExoPlayer
    private lateinit var screenRotation: ImageView
    private lateinit var screenRotation2: ImageView

    private lateinit var playYoutubeButton: Button
    private lateinit var lessonYoutubePlay: LinearLayout
    private lateinit var youTubePlayerView: YouTubePlayerView
    private lateinit var lessonVideoPlay: CardView
    private lateinit var lessonThumbnail: ImageView
    private lateinit var lessTitle: TextView
    private lateinit var lessShortDesc: TextView
    private lateinit var lessDesc: TextView
    private lateinit var filesLinearLayout: LinearLayout
    private lateinit var openExamLinearLayout: LinearLayout

    private lateinit var openExam: Button
    private lateinit var addToStarred: Button
    private lateinit var removeFromStarred: Button

    private lateinit var dialog: Dialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lesson)

        dialog = Dialog(this, R.style.WideDialog)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT));
        dialog.setContentView(R.layout.loading_dialog)
        dialog.setCancelable(false)
        dialog.show()

        try {
            lessonLinearLayout = findViewById(R.id.lessonLinearLayout)
            playYoutubeButton = findViewById(R.id.playYoutubeButton)
            lessonNoDataFound = findViewById(R.id.lesson_no_data_found)
            lessonLayout = findViewById(R.id.lesson_layout)
            videoLayout = findViewById(R.id.video_layout)
            playVideo = findViewById(R.id.play_video)
            screenRotation = findViewById(R.id.screen_rotation)
            screenRotation2 = findViewById(R.id.screen_rotation2)
            lessonYoutubePlay = findViewById(R.id.lesson_youtube_play)
            youTubePlayerView = findViewById(R.id.youtube_player_view)
            lessonVideoPlay = findViewById(R.id.lesson_video_play)
            lessonThumbnail = findViewById(R.id.lesson_thumbnail)
            lessTitle = findViewById(R.id.less_title)
            lessShortDesc = findViewById(R.id.less_short_desc)
            lessDesc = findViewById(R.id.less_desc)
            filesLinearLayout = findViewById(R.id.filesLinearLayout)
            openExamLinearLayout = findViewById(R.id.openExamLinearLayout)

            openExam = findViewById(R.id.openExam)
            addToStarred = findViewById(R.id.add_to_starred)
            removeFromStarred = findViewById(R.id.remove_from_starred)

            topAppBar = findViewById(R.id.lessonAppBar)
            topAppBar.setNavigationOnClickListener {
                finish()
            }

            screenRotation.setOnClickListener {
                if (requestedOrientation == ActivityInfo.SCREEN_ORIENTATION_PORTRAIT) requestedOrientation =
                    ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE else requestedOrientation =
                    ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
            }
            screenRotation2.setOnClickListener {
                if (requestedOrientation == ActivityInfo.SCREEN_ORIENTATION_PORTRAIT) requestedOrientation =
                    ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE else requestedOrientation =
                    ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
            }

            if (intent.extras?.getString("lesson") == null) {
                topAppBar.title = getString(R.string.my_courses)
                lessonLinearLayout.visibility = View.GONE
                lessonNoDataFound.visibility = View.VISIBLE
                dialog.dismiss()
                return
            }

            if (intent.extras?.getString("lesson") == "") {
                topAppBar.title = getString(R.string.my_courses)
                lessonLinearLayout.visibility = View.GONE
                lessonNoDataFound.visibility = View.VISIBLE
                dialog.dismiss()
                return
            }

            FirebaseApp.initializeApp(this)
            // Initialize Firebase Auth
            auth = Firebase.auth
            if (auth.currentUser == null) {
                startActivity(Intent(this, SignActivity::class.java))
                finish()
            }
            currentUser = auth.currentUser!!

            db = Firebase.firestore
            val settings = FirebaseFirestoreSettings.Builder().setPersistenceEnabled(false).build()
            db.firestoreSettings = settings

            db.collection("lessons").document(intent.extras?.getString("lesson").toString()).get()
                .addOnSuccessListener { document ->
                    if (!document.exists()) {
                        topAppBar.title = getString(R.string.my_courses)
                        lessonLinearLayout.visibility = View.GONE
                        lessonNoDataFound.visibility = View.VISIBLE
                        dialog.dismiss()
                    } else {
                        topAppBar.title = document.get("title").toString()
                        if (document.get("enable") == false) {
                            lessonLinearLayout.visibility = View.GONE
                            lessonNoDataFound.visibility = View.VISIBLE
                            dialog.dismiss()
                        } else {
                            db.collection("readedQr")
                                .whereEqualTo("lesson", document.get("linkID").toString())
                                .whereEqualTo("user", currentUser.uid).get()
                                .addOnSuccessListener { qr ->
                                    if (qr.size() != 0) {
                                        var isEnded = true
                                        for (x in qr.documents) {
                                            if (x.get("currentViews").toString()
                                                    .toInt() < x.get("numberOfViews").toString()
                                                    .toInt()
                                            ) {
                                                isEnded = false
                                            }
                                        }
                                        if (isEnded) {
                                            lessonLinearLayout.visibility = View.GONE
                                            lessonNoDataFound.visibility = View.VISIBLE
                                            dialog.dismiss()
                                        } else {
                                            setupLessonView(document, qr)
                                        }
                                    } else {
                                        db.collection("readedQr").whereEqualTo(
                                            "lesson", document.get("course").toString()
                                        ).whereEqualTo("user", currentUser.uid).get()
                                            .addOnSuccessListener { qrc ->
                                                if (qrc.size() != 0) {
                                                    var isEnded = true
                                                    for (x in qrc.documents) {
                                                        if (x.get("currentViews").toString()
                                                                .toInt() < x.get("numberOfViews")
                                                                .toString().toInt()
                                                        ) {
                                                            isEnded = false
                                                        }
                                                    }
                                                    if (isEnded) {
                                                        lessonLinearLayout.visibility = View.GONE
                                                        lessonNoDataFound.visibility = View.VISIBLE
                                                        dialog.dismiss()
                                                    } else {
                                                        setupLessonView(document, qrc)
                                                    }
                                                } else {
                                                    lessonLinearLayout.visibility = View.GONE
                                                    lessonNoDataFound.visibility = View.VISIBLE
                                                    dialog.dismiss()
                                                }
                                            }.addOnFailureListener { exception ->
                                                dialog.dismiss()
                                                MaterialAlertDialogBuilder(this).setTitle(
                                                    getString(
                                                        R.string.we_apologize_an_error_occurred
                                                    )
                                                ).setMessage(exception.message).setCancelable(false)
                                                    .setNegativeButton(getString(R.string.try_again)) { _, _ ->
                                                        val i = intent
                                                        finish()
                                                        startActivity(i)
                                                    }
                                                    .setPositiveButton(getString(R.string.contact_us)) { _, _ ->
                                                        startActivity(
                                                            Intent(
                                                                this@LessonActivity,
                                                                ContactUsActivity::class.java
                                                            )
                                                        )
                                                    }.show()
                                            }
                                    }
                                }.addOnFailureListener { exception ->
                                    dialog.dismiss()
                                    MaterialAlertDialogBuilder(this).setTitle(getString(R.string.we_apologize_an_error_occurred))
                                        .setMessage(exception.message).setCancelable(false)
                                        .setNegativeButton(getString(R.string.try_again)) { _, _ ->
                                            val i = intent
                                            finish()
                                            startActivity(i)
                                        }
                                        .setPositiveButton(getString(R.string.contact_us)) { _, _ ->
                                            startActivity(
                                                Intent(
                                                    this@LessonActivity,
                                                    ContactUsActivity::class.java
                                                )
                                            )
                                        }.show()
                                }
                        }
                    }
                }.addOnFailureListener { exception ->
                    dialog.dismiss()
                    MaterialAlertDialogBuilder(this).setTitle(getString(R.string.we_apologize_an_error_occurred))
                        .setMessage(exception.message).setCancelable(false)
                        .setNegativeButton(getString(R.string.try_again)) { _, _ ->
                            val i = intent
                            finish()
                            startActivity(i)
                        }.setPositiveButton(getString(R.string.contact_us)) { _, _ ->
                            startActivity(
                                Intent(
                                    this@LessonActivity, ContactUsActivity::class.java
                                )
                            )
                        }.show()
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
                            this@LessonActivity, ContactUsActivity::class.java
                        )
                    )
                }.show()
        }
    }

    private fun setupLessonView(data: DocumentSnapshot, qr: QuerySnapshot) {
        player = ExoPlayer.Builder(this).build()
        if (data.get("video").toString() != "") {
            if (checkURL(data.get("video").toString())) {
                try {
                    playYoutubeButton.visibility = View.VISIBLE
                    playYoutubeButton.setOnClickListener {
                        dialog.show()
                        var documentTitle = ""
                        var currentViews = 0
                        for (d in qr.documents) {
                            if (d.get("currentViews").toString().toInt() < d.get("numberOfViews")
                                    .toString().toInt()
                            ) {
                                documentTitle = d.get("code").toString()
                                currentViews = d.get("currentViews").toString().toInt() + 1
                            }
                        }
                        if (documentTitle != "") {
                            db.collection("readedQr").document(documentTitle)
                                .update("currentViews", currentViews)
                                .addOnFailureListener { exception ->
                                    dialog.dismiss()
                                    MaterialAlertDialogBuilder(this).setTitle(getString(R.string.we_apologize_an_error_occurred))
                                        .setMessage(exception.message).setCancelable(false)
                                        .setNegativeButton(getString(R.string.try_again)) { _, _ ->
                                            val i = intent
                                            finish()
                                            startActivity(i)
                                        }
                                        .setPositiveButton(getString(R.string.contact_us)) { _, _ ->
                                            startActivity(
                                                Intent(
                                                    this@LessonActivity,
                                                    ContactUsActivity::class.java
                                                )
                                            )
                                        }.show()
                                }

                            lifecycle.addObserver(youTubePlayerView)
                            youTubePlayerView.addYouTubePlayerListener(object :
                                AbstractYouTubePlayerListener() {
                                override fun onReady(youTubePlayer: YouTubePlayer) {
                                    var videoId = ""

                                    val pattern = Pattern.compile(
                                        "http(?:s)?:\\/\\/(?:m.)?(?:www\\.)?youtu(?:\\.be\\/|(?:be-nocookie|be)\\.com\\/(?:watch|[\\w]+\\?(?:feature=[\\w]+.[\\w]+\\&)?v=|v\\/|e\\/|embed\\/|user\\/(?:[\\w#]+\\/)+))([^&#?\\n]+)",
                                        Pattern.CASE_INSENSITIVE
                                    )

                                    val matcher = pattern.matcher(data.get("video").toString())
                                    if (matcher.find()) {
                                        videoId = matcher.group(1)!!.toString()
                                    }

                                    youTubePlayer.loadVideo(videoId, 0f)
                                    lessonLayout.visibility = View.GONE
                                    lessonYoutubePlay.visibility = View.VISIBLE
                                    dialog.dismiss()
                                }
                            })
                        } else {
                            dialog.dismiss()
                            MaterialAlertDialogBuilder(this).setTitle(getString(R.string.we_apologize_an_error_occurred))
                                .setMessage(getString(R.string.you_have_exceeded_the_number_of_views_allowed))
                                .setCancelable(false)
                                .setNegativeButton(getString(R.string.exit)) { _, _ ->
                                    finish()
                                }.setPositiveButton(getString(R.string.contact_us)) { _, _ ->
                                    startActivity(
                                        Intent(
                                            this@LessonActivity, ContactUsActivity::class.java
                                        )
                                    )
                                }.show()
                        }
                    }
                } catch (e: Exception) {
                    Log.d("osos", "setupLessonView: ${e.message}")
                }
            } else {
                if (data.get("videoThumbnail").toString() != "") {
                    val storageRef =
                        Firebase.storage.reference.child(data.get("videoThumbnail").toString())
                    storageRef.downloadUrl.addOnSuccessListener { uri ->
                        Glide.with(this).load(uri).into(lessonThumbnail)
                    }
                }
                lessonVideoPlay.setOnClickListener {
                    dialog.show()
                    var documentTitle = ""
                    var currentViews = 0
                    for (d in qr.documents) {
                        if (d.get("currentViews").toString().toInt() < d.get("numberOfViews")
                                .toString().toInt()
                        ) {
                            documentTitle = d.get("code").toString()
                            currentViews = d.get("currentViews").toString().toInt() + 1
                        }
                    }
                    if (documentTitle != "") {
                        db.collection("readedQr").document(documentTitle)
                            .update("currentViews", currentViews)
                            .addOnFailureListener { exception ->
                                dialog.dismiss()
                                MaterialAlertDialogBuilder(this).setTitle(getString(R.string.we_apologize_an_error_occurred))
                                    .setMessage(exception.message).setCancelable(false)
                                    .setNegativeButton(getString(R.string.try_again)) { _, _ ->
                                        val i = intent
                                        finish()
                                        startActivity(i)
                                    }.setPositiveButton(getString(R.string.contact_us)) { _, _ ->
                                        startActivity(
                                            Intent(
                                                this@LessonActivity, ContactUsActivity::class.java
                                            )
                                        )
                                    }.show()
                            }
                        Firebase.storage.reference.child(
                            data.get("video").toString()
                        ).downloadUrl.addOnSuccessListener { uri ->
                            playVideo.player = player
                            player.setMediaItem(MediaItem.fromUri(uri))
                            player.prepare()
                            player.addListener(object : Player.Listener {
                                override fun onPlaybackStateChanged(@Player.State state: Int) {
                                    if (state == Player.STATE_READY) {
                                        player.play()
                                        lessonLayout.visibility = View.GONE
                                        videoLayout.visibility = View.VISIBLE
                                        dialog.dismiss()
                                    }
                                }
                            })
                        }.addOnFailureListener {
                            dialog.dismiss()
                            MaterialAlertDialogBuilder(this).setTitle(getString(R.string.we_apologize_an_error_occurred))
                                .setMessage(getString(R.string.noDataFound)).setCancelable(false)
                                .setNegativeButton(getString(R.string.exit)) { _, _ ->
                                    finish()
                                }.setPositiveButton(getString(R.string.contact_us)) { _, _ ->
                                    startActivity(
                                        Intent(
                                            this@LessonActivity, ContactUsActivity::class.java
                                        )
                                    )
                                }.show()
                        }
                    } else {
                        dialog.dismiss()
                        MaterialAlertDialogBuilder(this).setTitle(getString(R.string.we_apologize_an_error_occurred))
                            .setMessage(getString(R.string.you_have_exceeded_the_number_of_views_allowed))
                            .setCancelable(false)
                            .setNegativeButton(getString(R.string.exit)) { _, _ ->
                                finish()
                            }.setPositiveButton(getString(R.string.contact_us)) { _, _ ->
                                startActivity(
                                    Intent(
                                        this@LessonActivity, ContactUsActivity::class.java
                                    )
                                )
                            }.show()
                    }
                }
                lessonVideoPlay.visibility = View.VISIBLE
            }
        } else {
            lessonVideoPlay.visibility = View.GONE
        }

        lessTitle.text = data.get("title").toString()
        lessShortDesc.text = data.get("shortDescription").toString()
        lessDesc.text = data.get("description").toString()

        if (data.get("examId") != "") {
            if (URLUtil.isValidUrl(data.get("examId").toString())) {
                openExam.setOnClickListener {
                    val i = Intent(Intent.ACTION_VIEW)
                    i.setData(Uri.parse(data.get("examId").toString()))
                    startActivity(i)
                }
            } else {
                openExam.setOnClickListener {
                    val i = Intent(this, ExamActivity::class.java)
                    i.putExtra("exam", data.get("examId").toString())
                    startActivity(i)
                }
            }
            openExamLinearLayout.visibility = View.VISIBLE
        }

        val files = data.get("files") as ArrayList<*>

        if (files.size != 0) {
            filesLinearLayout.visibility = View.VISIBLE
            for (file in files) {
                val btn = MaterialButton(this)
                btn.layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
                )
                btn.text = file.toString().substringAfter("files/").substringAfter("0Z")
                btn.setOnClickListener {
                    dialog.show()
                    Firebase.storage.reference.child(
                        file.toString()
                    ).downloadUrl.addOnSuccessListener { uri ->
                        dialog.dismiss()
                        startActivity(
                            Intent(
                                Intent.ACTION_VIEW, uri
                            )
                        )
                    }.addOnFailureListener {
                        dialog.dismiss()
                        MaterialAlertDialogBuilder(this).setTitle(getString(R.string.we_apologize_an_error_occurred))
                            .setMessage(getString(R.string.noDataFound)).setCancelable(false)
                            .setNegativeButton(getString(R.string.exit)) { _, _ ->
                                finish()
                            }.setPositiveButton(getString(R.string.contact_us)) { _, _ ->
                                startActivity(
                                    Intent(
                                        this@LessonActivity, ContactUsActivity::class.java
                                    )
                                )
                            }.show()
                    }
                }
                filesLinearLayout.addView(btn)
            }
        }

        db.collection("starred").document(currentUser.uid).get().addOnSuccessListener { doc ->
            if (doc.exists()) {
                val starredArray = doc.get("starredArray") as ArrayList<*>
                if (starredArray.contains(
                        data.get("linkID").toString()
                    )
                ) {
                    removeFromStarred.visibility = View.VISIBLE
                } else {
                    addToStarred.visibility = View.VISIBLE
                }
            } else {
                addToStarred.visibility = View.VISIBLE
            }
        }

        addToStarred.setOnClickListener {
            dialog.show()
            try {
                db.collection("starred").document(currentUser.uid).get()
                    .addOnSuccessListener { doc ->
                        if (doc.exists()) {
                            db.collection("starred").document(currentUser.uid).update(
                                "starredArray", FieldValue.arrayUnion(
                                    data.get("linkID").toString()
                                )
                            ).addOnSuccessListener {
                                dialog.dismiss()
                                addToStarred.visibility = View.GONE
                                removeFromStarred.visibility = View.VISIBLE
                            }.addOnFailureListener { exception ->
                                dialog.dismiss()
                                MaterialAlertDialogBuilder(this).setTitle(getString(R.string.we_apologize_an_error_occurred))
                                    .setMessage(exception.message).setCancelable(false)
                                    .setNegativeButton(getString(R.string.try_again)) { _, _ ->
                                        val i = intent
                                        finish()
                                        startActivity(i)
                                    }.setPositiveButton(getString(R.string.contact_us)) { _, _ ->
                                        startActivity(
                                            Intent(
                                                this@LessonActivity, ContactUsActivity::class.java
                                            )
                                        )
                                    }.show()
                            }
                        } else {
                            Log.d("osos", "setupLessonView: hi")
                            val al = ArrayList<String>()
                            al.add(data.get("linkID").toString())
                            val hashMapData: MutableMap<String, Any> = HashMap()
                            hashMapData["starredArray"] = al
                            db.collection("starred").document(currentUser.uid).set(hashMapData)
                                .addOnSuccessListener {
                                    dialog.dismiss()
                                    addToStarred.visibility = View.GONE
                                    removeFromStarred.visibility = View.VISIBLE
                                }.addOnFailureListener { exception ->
                                    dialog.dismiss()
                                    MaterialAlertDialogBuilder(this).setTitle(getString(R.string.we_apologize_an_error_occurred))
                                        .setMessage(exception.message).setCancelable(false)
                                        .setNegativeButton(getString(R.string.try_again)) { _, _ ->
                                            val i = intent
                                            finish()
                                            startActivity(i)
                                        }
                                        .setPositiveButton(getString(R.string.contact_us)) { _, _ ->
                                            startActivity(
                                                Intent(
                                                    this@LessonActivity,
                                                    ContactUsActivity::class.java
                                                )
                                            )
                                        }.show()
                                }
                        }
                    }.addOnFailureListener { exception ->
                        dialog.dismiss()
                        MaterialAlertDialogBuilder(this).setTitle(getString(R.string.we_apologize_an_error_occurred))
                            .setMessage(exception.message).setCancelable(false)
                            .setNegativeButton(getString(R.string.try_again)) { _, _ ->
                                val i = intent
                                finish()
                                startActivity(i)
                            }.setPositiveButton(getString(R.string.contact_us)) { _, _ ->
                                startActivity(
                                    Intent(
                                        this@LessonActivity, ContactUsActivity::class.java
                                    )
                                )
                            }.show()
                    }
            } catch (e: Exception) {
                dialog.dismiss()
                Log.d("osos", "setupLessonView: ${e.message}")
            }

        }

        removeFromStarred.setOnClickListener {
            dialog.show()
            db.collection("starred").document(currentUser.uid).update(
                "starredArray", FieldValue.arrayRemove(
                    data.get("linkID").toString()
                )
            ).addOnSuccessListener {
                dialog.dismiss()
                addToStarred.visibility = View.VISIBLE
                removeFromStarred.visibility = View.GONE
            }.addOnFailureListener {
                dialog.dismiss()
                addToStarred.visibility = View.VISIBLE
                removeFromStarred.visibility = View.GONE
            }
        }

        lessonLinearLayout.visibility = View.VISIBLE
        dialog.dismiss()
    }

    fun checkURL(str: String?): Boolean {
        try {
            URL(str).toURI()
            return true
        } catch (e: java.lang.Exception) {
            return false
        }
    }

    override fun onBackPressed() {
        if (lessonYoutubePlay.visibility != View.VISIBLE) {
            if (player.isPlaying) {
                player.pause()
            } else {
                if (requestedOrientation == ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE) requestedOrientation =
                    ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
                if (videoLayout.visibility == View.VISIBLE) {
                    videoLayout.visibility = View.GONE
                    lessonLayout.visibility = View.VISIBLE
                } else {
                    super.onBackPressed()
                }
            }
        } else {
            try {
                youTubePlayerView.release()
                if (requestedOrientation == ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE) requestedOrientation =
                    ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
                if (lessonYoutubePlay.visibility == View.VISIBLE) {
                    lessonYoutubePlay.visibility = View.GONE
                    lessonLayout.visibility = View.VISIBLE
                } else {
                    super.onBackPressed()
                }
            } catch (_: Exception) {
            }
        }
    }

    public override fun onDestroy() {
        super.onDestroy()
        try {
            youTubePlayerView.release()
        } catch (_: Exception) {
        }
    }
}
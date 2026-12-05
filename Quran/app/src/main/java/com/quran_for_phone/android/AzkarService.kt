package com.quran_for_phone.android

import android.app.*
import android.content.Intent
import android.media.MediaPlayer
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import androidx.core.app.NotificationCompat
import kotlin.random.Random


class AzkarService : Service() {
    val CHANNEL_ID = "ForegroundServiceChannel"
    var mediaPlayer: MediaPlayer = MediaPlayer()

    override fun onStartCommand(init: Intent, flag: Int, startId: Int): Int {
        val pref = PrefManger(this)

        createNotificationChannel()

        val pendingIntent: PendingIntent = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            PendingIntent.getActivity(
                this,
                0, Intent(this, javaClass).addFlags(
                    Intent.FLAG_ACTIVITY_SINGLE_TOP
                ),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_MUTABLE
            )
        } else {
            PendingIntent.getActivity(
                this,
                0, Intent(this, javaClass).addFlags(
                    Intent.FLAG_ACTIVITY_SINGLE_TOP
                ),
                PendingIntent.FLAG_UPDATE_CURRENT
            )
        }

        val notification: Notification = NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle(getString(R.string.app_name))
            .setContentText(getString(R.string.notif_desc))
            .setSmallIcon(R.drawable.ic_icon)
            .setContentIntent(pendingIntent)
            .build()

        startForeground(1, notification)

        val mainHandler = Handler(Looper.getMainLooper())
        Handler(Looper.getMainLooper()).postDelayed(Runnable {
            mainHandler.post(object : Runnable {
                override fun run() {
                    val azkars = java.util.ArrayList<Int>()
                    if (pref.getZ1()) {
                        azkars.add(R.raw.saallee1)
                        azkars.add(R.raw.saallee2)
                        azkars.add(R.raw.saallee3)
                        azkars.add(R.raw.saallee4)
                        azkars.add(R.raw.saallee5)
                        azkars.add(R.raw.saallee6)
                        azkars.add(R.raw.saallee7)
                        azkars.add(R.raw.saallee8)
                        azkars.add(R.raw.saallee9)
                    }
                    if (pref.getZ4()) {
                        azkars.add(R.raw.zekralah)
                    }
                    if (pref.getZ2()) {
                        azkars.add(R.raw.korseeverse1)
                        azkars.add(R.raw.korseeverse2)
                        azkars.add(R.raw.korseeverse3)
                        azkars.add(R.raw.korseeverse4)
                        azkars.add(R.raw.korseeverse5)
                        azkars.add(R.raw.korseeverse6)
                    }
                    if (pref.getZ3()) {
                        azkars.add(R.raw.amanelraasoul1)
                        azkars.add(R.raw.amanelraasoul2)
                        azkars.add(R.raw.amanelraasoul3)
                        azkars.add(R.raw.amanelraasoul4)
                    }
                    if (azkars.size == 0) return
                    if (!mediaPlayer.isPlaying) {
                        mediaPlayer =
                            MediaPlayer.create(
                                this@AzkarService,
                                azkars[Random.nextInt(azkars.size)]
                            )
                        mediaPlayer.start()
                    }
                    mainHandler.postDelayed(this, ((pref.getTime() * 60) * 1000).toLong())
                }
            })
        }, ((pref.getTime() * 60) * 1000).toLong())

        return START_STICKY
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val serviceChannel = NotificationChannel(
                CHANNEL_ID,
                "Foreground Service Channel",
                NotificationManager.IMPORTANCE_DEFAULT
            )
            val manager = getSystemService(
                NotificationManager::class.java
            )
            manager.createNotificationChannel(serviceChannel)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        val broadcastIntent = Intent()
        broadcastIntent.action = "restartservice"
        broadcastIntent.setClass(this, Restarter::class.java)
        this.sendBroadcast(broadcastIntent)
    }


    override fun onBind(p0: Intent?): IBinder? {
        return null
    }
}

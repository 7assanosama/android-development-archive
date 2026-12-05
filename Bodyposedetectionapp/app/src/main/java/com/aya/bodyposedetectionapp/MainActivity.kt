package com.aya.bodyposedetectionapp

import android.content.Intent
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val youtubeWebView =
            findViewById<WebView>(R.id.youtube_web_view) //todo find or bind web view
        val myVideoYoutubeId = "riD8Xt8r1MQ"
        youtubeWebView?.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView, url: String): Boolean {
                return false
            }
        }
        val webSettings = youtubeWebView.settings
        webSettings.javaScriptEnabled = true
        webSettings.loadWithOverviewMode = true
        webSettings.useWideViewPort = true
        youtubeWebView.loadUrl("https://www.youtube.com/embed/$myVideoYoutubeId")

        val youtubeWebView2 =
            findViewById<WebView>(R.id.youtube_web_view2) //todo find or bind web view
        val myVideoYoutubeId2 = "5R54QoUbbow"
        youtubeWebView2?.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView, url: String): Boolean {
                return false
            }
        }
        val webSettings2 = youtubeWebView2.settings
        webSettings2.javaScriptEnabled = true
        webSettings2.loadWithOverviewMode = true
        webSettings2.useWideViewPort = true
        youtubeWebView2.loadUrl("https://www.youtube.com/embed/$myVideoYoutubeId2")


        findViewById<Button>(R.id.start).setOnClickListener {
            startActivity(
                Intent(
                    this@MainActivity, CameraActivity::class.java
                )
            )
        }

        findViewById<Button>(R.id.exit).setOnClickListener { finish() }

    }
}
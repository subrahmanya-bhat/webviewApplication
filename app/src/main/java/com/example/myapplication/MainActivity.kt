package com.example.myapplication

import android.os.Bundle
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R

class MainActivity : AppCompatActivity() {

    private lateinit var myWebView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        myWebView = findViewById(R.id.webview)

        // Enable WebView debugging
        WebView.setWebContentsDebuggingEnabled(true)

        // Configure settings
        val webSettings: WebSettings = myWebView.settings
        webSettings.javaScriptEnabled = true

        // Load a URL
        myWebView.webViewClient = WebViewClient()
        myWebView.loadUrl("https://www.example.com")
    }
}

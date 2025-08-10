package com.minigames.collection

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.ImageButton
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class GameActivity : AppCompatActivity() {
    
    private lateinit var gameWebView: WebView
    private lateinit var gameTitle: TextView
    private lateinit var backButton: ImageButton
    private lateinit var restartButton: ImageButton
    private lateinit var loadingProgress: ProgressBar
    
    private var gameHtmlFile: String = ""
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game)
        
        initViews()
        setupWebView()
        loadGame()
    }
    
    private fun initViews() {
        gameWebView = findViewById(R.id.gameWebView)
        gameTitle = findViewById(R.id.gameTitle)
        backButton = findViewById(R.id.backButton)
        restartButton = findViewById(R.id.restartButton)
        loadingProgress = findViewById(R.id.loadingProgress)
        
        val title = intent.getStringExtra("game_title") ?: "游戏"
        gameHtmlFile = intent.getStringExtra("game_html") ?: ""
        
        gameTitle.text = title
        
        backButton.setOnClickListener {
            finish()
        }
        
        restartButton.setOnClickListener {
            gameWebView.reload()
        }
    }
    
    @SuppressLint("SetJavaScriptEnabled")
    private fun setupWebView() {
        gameWebView.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            allowFileAccess = true
            allowContentAccess = true
            setSupportZoom(false)
            builtInZoomControls = false
            displayZoomControls = false
            useWideViewPort = true
            loadWithOverviewMode = true
            cacheMode = WebSettings.LOAD_DEFAULT
        }
        
        gameWebView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                loadingProgress.visibility = View.GONE
            }
        }
        
        gameWebView.webChromeClient = object : WebChromeClient() {
            override fun onProgressChanged(view: WebView?, newProgress: Int) {
                super.onProgressChanged(view, newProgress)
                if (newProgress < 100) {
                    loadingProgress.visibility = View.VISIBLE
                } else {
                    loadingProgress.visibility = View.GONE
                }
            }
        }
    }
    
    private fun loadGame() {
        if (gameHtmlFile.isNotEmpty()) {
            loadingProgress.visibility = View.VISIBLE
            gameWebView.loadUrl("file:///android_asset/games/$gameHtmlFile")
        }
    }
    
    override fun onBackPressed() {
        if (gameWebView.canGoBack()) {
            gameWebView.goBack()
        } else {
            super.onBackPressed()
        }
    }
    
    override fun onDestroy() {
        gameWebView.destroy()
        super.onDestroy()
    }
}
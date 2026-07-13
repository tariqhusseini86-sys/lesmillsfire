package com.lesmillsfire

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.KeyEvent
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.FrameLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.webkit.WebSettingsCompat
import androidx.webkit.WebViewFeature

class MainActivity : AppCompatActivity() {

    private lateinit var webView: WebView
    private lateinit var loadingScreen: FrameLayout
    private lateinit var errorScreen: FrameLayout
    private lateinit var errorMessage: TextView
    private lateinit var retryButton: Button

    private val websiteUrl = "https://lesmillsondemand.com/en-gb/"

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Hide system UI for immersive experience
        hideSystemUI()

        // Initialize views
        webView = findViewById(R.id.webview)
        loadingScreen = findViewById(R.id.loading_screen)
        errorScreen = findViewById(R.id.error_screen)
        errorMessage = findViewById(R.id.error_message)
        retryButton = findViewById(R.id.retry_button)

        // Configure WebView
        configureWebView()

        // Set up retry button
        retryButton.setOnClickListener {
            errorScreen.visibility = View.GONE
            loadingScreen.visibility = View.VISIBLE
            webView.loadUrl(websiteUrl)
        }

        // Load the website
        if (savedInstanceState == null) {
            webView.loadUrl(websiteUrl)
        } else {
            webView.restoreState(savedInstanceState)
        }

        // Keep screen awake during playback
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun configureWebView() {
        val settings = webView.settings

        // JavaScript and DOM Storage
        settings.javaScriptEnabled = true
        settings.domStorageEnabled = true
        settings.databaseEnabled = true

        // Cookies and Session
        settings.mixedContentMode = android.webkit.WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
        android.webkit.CookieManager.getInstance().setAcceptCookie(true)
        android.webkit.CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true)

        // Video and Media
        settings.mediaPlaybackRequiresUserGesture = false
        settings.setNeedInitialFocus(true)

        // Local Storage and Session Storage
        settings.allowFileAccess = true
        settings.allowContentAccess = true

        // User Agent (optional, can be customized for compatibility)
        settings.userAgentString = buildUserAgent()

        // WebView Client for error handling and fullscreen support
        webView.webViewClient = LesMillsWebViewClient(this)

        // Chromium Client for fullscreen video support
        webView.webChromeClient = LesMillsWebChromeClient(this)

        // Focus handling for remote control
        webView.isFocusable = true
        webView.isFocusableInTouchMode = true
    }

    private fun buildUserAgent(): String {
        val defaultUserAgent = android.webkit.WebSettings.getDefaultUserAgent(this)
        // Optionally add custom identifier, but preserve standard UA
        return defaultUserAgent
    }

    private fun hideSystemUI() {
        window.decorView.systemUiVisibility = (
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_FULLSCREEN
        )
    }

    override fun onResume() {
        super.onResume()
        hideSystemUI()
        webView.onResume()
    }

    override fun onPause() {
        webView.onPause()
        super.onPause()
    }

    override fun onDestroy() {
        webView.destroy()
        super.onDestroy()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        webView.saveState(outState)
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        // Handle Back button
        if (keyCode == KeyEvent.KEYCODE_BACK) {
            if (webView.canGoBack()) {
                webView.goBack()
                return true
            }
        }

        // Handle DPAD navigation explicitly for WebView
        if (keyCode == KeyEvent.KEYCODE_DPAD_LEFT ||
            keyCode == KeyEvent.KEYCODE_DPAD_RIGHT ||
            keyCode == KeyEvent.KEYCODE_DPAD_UP ||
            keyCode == KeyEvent.KEYCODE_DPAD_DOWN ||
            keyCode == KeyEvent.KEYCODE_ENTER ||
            keyCode == KeyEvent.KEYCODE_DPAD_CENTER
        ) {
            return webView.dispatchKeyEvent(event ?: return super.onKeyDown(keyCode, event))
        }

        return super.onKeyDown(keyCode, event)
    }

    override fun dispatchKeyEvent(event: KeyEvent?): Boolean {
        event ?: return super.dispatchKeyEvent(event)
        if (event.keyCode == KeyEvent.KEYCODE_DPAD_UP ||
            event.keyCode == KeyEvent.KEYCODE_DPAD_DOWN ||
            event.keyCode == KeyEvent.KEYCODE_DPAD_LEFT ||
            event.keyCode == KeyEvent.KEYCODE_DPAD_RIGHT ||
            event.keyCode == KeyEvent.KEYCODE_DPAD_CENTER ||
            event.keyCode == KeyEvent.KEYCODE_ENTER
        ) {
            return webView.dispatchKeyEvent(event)
        }
        return super.dispatchKeyEvent(event)
    }

    override fun onTouchEvent(event: MotionEvent?): Boolean {
        // Don't require touch - Fire TV remote should work via focus
        return super.onTouchEvent(event)
    }

    fun showError(message: String) {
        errorMessage.text = message
        errorScreen.visibility = View.VISIBLE
        loadingScreen.visibility = View.GONE
    }

    fun hideLoading() {
        loadingScreen.visibility = View.GONE
    }
}

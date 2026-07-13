package com.lesmillsfire

import android.view.View
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.widget.FrameLayout

class LesMillsWebChromeClient(private val activity: MainActivity) : WebChromeClient() {

    private var customView: View? = null
    private var originalSystemUiVisibility = 0
    private var customViewCallback: CustomViewCallback? = null

    override fun onShowCustomView(
        view: View?,
        callback: CustomViewCallback?
    ) {
        // Handle fullscreen video
        if (customView != null) {
            onHideCustomView()
        }

        customView = view
        customViewCallback = callback
        originalSystemUiVisibility = activity.window.decorView.systemUiVisibility

        // Hide navigation and status bars
        activity.window.decorView.systemUiVisibility = (
            View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_FULLSCREEN
                or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        )

        // Add custom view to root container
        val container = activity.findViewById<FrameLayout>(R.id.container)
        val params = FrameLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
        )
        container.addView(customView, params)
    }

    override fun onHideCustomView() {
        if (customView == null) {
            return
        }

        // Remove fullscreen view
        val container = activity.findViewById<FrameLayout>(R.id.container)
        container.removeView(customView)
        customView = null

        // Restore system UI
        activity.window.decorView.systemUiVisibility = originalSystemUiVisibility

        // Call callback to complete fullscreen exit
        customViewCallback?.onCustomViewHidden()
        customViewCallback = null
    }

    override fun onProgressChanged(view: WebView?, newProgress: Int) {
        super.onProgressChanged(view, newProgress)
        // Could be used for progress indication if needed
    }
}

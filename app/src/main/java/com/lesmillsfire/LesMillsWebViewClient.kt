package com.lesmillsfire

import android.content.Intent
import android.net.Uri
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient

class LesMillsWebViewClient(private val activity: MainActivity) : WebViewClient() {

    override fun onPageFinished(view: WebView?, url: String?) {
        super.onPageFinished(view, url)
        // Hide loading screen when page finishes
        activity.hideLoading()
    }

    override fun onReceivedError(
        view: WebView?,
        request: WebResourceRequest?,
        error: WebResourceError?
    ) {
        super.onReceivedError(view, request, error)
        
        // Only show error for main frame
        if (request?.isForMainFrame == true) {
            val errorMessage = when (error?.errorCode) {
                -1 -> "Network Error"
                -2 -> "No Internet Connection"
                -3 -> "Server Not Found"
                -5 -> "Connection Reset"
                -10 -> "Too Many Requests"
                else -> error?.description?.toString() ?: "Page Failed to Load"
            }
            
            activity.showError(errorMessage)
        }
    }

    override fun shouldOverrideUrlLoading(
        view: WebView?,
        request: WebResourceRequest?
    ): Boolean {
        val url = request?.url?.toString() ?: return false

        // Allow all navigation within Les Mills domain
        if (url.contains("lesmillsondemand.com")) {
            view?.loadUrl(url)
            return true
        }

        // Allow navigation to common domains (Google login, etc.)
        if (isAllowedDomain(url)) {
            return false
        }

        // External links - open in browser
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            activity.startActivity(intent)
            return true
        } catch (e: Exception) {
            return false
        }
    }

    private fun isAllowedDomain(url: String): Boolean {
        return url.startsWith("https://") && (
            url.contains("google.com") ||
            url.contains("facebook.com") ||
            url.contains("apple.com") ||
            url.contains("twitter.com")
        )
    }
}

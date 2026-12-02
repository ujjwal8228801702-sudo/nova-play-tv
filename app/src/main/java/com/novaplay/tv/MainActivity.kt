package com.novaplay.tv

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient

class MainActivity : Activity() {
    private val bg = Color.rgb(8, 10, 22)
    private val accent = Color.rgb(126, 87, 255)
    private val panel = 0xFF171B30.toInt()

    private val liveChannels = listOf(
        "DD National", "DD News", "DD Sports", "DD Kisan",
        "DD Bharati", "DD Bangla", "DD Bihar", "DD Jharkhand",
        "DD UP", "DD Madhya Pradesh", "DD Assam", "DD Punjabi",
        "DD Rajasthan", "Sansad TV 1", "Sansad TV 2",
        "Zee Cinema", "Sony MAX", "Sony Entertainment Television"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        showHome()
    }

    private fun showHome() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 22, 28, 26)
            setBackgroundColor(bg)
        }
        val brand = TextView(this).apply {
            text = "NOVA PLAY"
            textSize = 29f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            letterSpacing = .12f
        }
        root.addView(brand)

        val heading = TextView(this).apply {
            text = "LIVE CHANNELS"
            textSize = 15f
            setTextColor(0xFFB8A8FF.toInt())
            typeface = Typeface.DEFAULT_BOLD
            setPadding(2, 8, 2, 14)
        }
        root.addView(heading)

        liveChannels.chunked(2).forEach { pair ->
            val row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
            pair.forEach { channel ->
                val tile = TextView(this).apply {
                    text = "▶  $channel"
                    textSize = 16f
                    setTextColor(Color.WHITE)
                    gravity = Gravity.CENTER
                    maxLines = 2
                    includeFontPadding = true
                    minHeight = 88
                    isFocusable = true
                    isFocusableInTouchMode = true
                    setPadding(12, 12, 12, 12)
                    background = rounded(panel, 14)
                    setOnFocusChangeListener { v, focused ->
                        v.background = rounded(if (focused) accent else panel, 14)
                    }
                    setOnClickListener { openOfficialLivePage(channel) }
                }
                val params = LinearLayout.LayoutParams(0, -2, 1f)
                params.setMargins(5, 5, 5, 5)
                row.addView(tile, params)
            }
            if (pair.size == 1) row.addView(TextView(this), LinearLayout.LayoutParams(0, 1, 1f))
            root.addView(row, LinearLayout.LayoutParams(-1, -2))
        }

        val note = TextView(this).apply {
            text = "Only official live feeds can play. A channel name does not guarantee an internet stream is available."
            textSize = 11f
            setTextColor(0xFF9299B0.toInt())
            gravity = Gravity.CENTER
            setPadding(4, 14, 4, 4)
        }
        root.addView(note)
        setScrollableContent(root)
        if (root.childCount > 2) {
            (root.getChildAt(2) as LinearLayout).getChildAt(0).requestFocus()
        }
    }

    private fun openOfficialLivePage(channelName: String) {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 12, 18, 18)
            setBackgroundColor(bg)
        }
        val title = TextView(this).apply {
            text = "LIVE  •  $channelName"
            textSize = 21f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.WHITE)
            setPadding(0, 0, 0, 10)
        }
        root.addView(title)
        val web = WebView(this).apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.mediaPlaybackRequiresUserGesture = false
            webChromeClient = WebChromeClient()
            webViewClient = WebViewClient()
            setBackgroundColor(Color.BLACK)
            loadUrl("https://prasarbharati.gov.in/live-tv/")
        }
        root.addView(web, LinearLayout.LayoutParams(-1, 0, 1f))
        val back = TextView(this).apply {
            text = "‹  BACK TO LIVE CHANNELS"
            textSize = 15f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            isFocusable = true
            setPadding(24, 12, 24, 12)
            background = rounded(accent, 12)
            setOnClickListener {
                web.stopLoading()
                web.destroy()
                showHome()
            }
        }
        root.addView(back)
        setContentView(root)
        back.requestFocus()
    }

    @Suppress("DEPRECATION")
    override fun onBackPressed() {
        showHome()
    }

    private fun setScrollableContent(content: LinearLayout) {
        val scroll = ScrollView(this).apply {
            isFillViewport = true
            clipToPadding = false
            setPadding(0, 0, 0, 36)
            overScrollMode = ScrollView.OVER_SCROLL_IF_CONTENT_SCROLLS
            addView(content, android.view.ViewGroup.LayoutParams(-1, -2))
        }
        setContentView(scroll)
    }

    private fun rounded(color: Int, radius: Int): GradientDrawable =
        GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius.toFloat()
        }
}

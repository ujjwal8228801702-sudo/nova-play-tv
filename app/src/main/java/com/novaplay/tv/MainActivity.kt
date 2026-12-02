package com.novaplay.tv

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.KeyEvent
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private val bg = Color.rgb(8, 10, 22)
    private val accent = Color.rgb(126, 87, 255)
    private val panel = 0xFF171B30.toInt()
    private var liveWebView: WebView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        showHome()
    }

    private fun showHome() {
        liveWebView = null
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(36, 24, 36, 20)
            setBackgroundColor(bg)
        }
        val brand = TextView(this).apply {
            text = "NOVA PLAY"
            textSize = 30f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            letterSpacing = .12f
        }
        root.addView(brand)
        val subtitle = TextView(this).apply {
            text = "HINDI  •  BHOJPURI  •  BANGLA"
            textSize = 12f
            setTextColor(0xFFB8A8FF.toInt())
            letterSpacing = .10f
            setPadding(2, 5, 0, 18)
        }
        root.addView(subtitle)
        val hero = TextView(this).apply {
            text = "LIVE TV\n\nFree and officially available live channels. No in-app payment required."
            textSize = 21f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER_VERTICAL
            setPadding(26, 18, 26, 18)
            background = rounded(0xFF211B43.toInt(), 22)
            minHeight = 138
            isFocusable = true
            setOnClickListener { showOfficialLive() }
        }
        root.addView(hero)
        val heading = TextView(this).apply {
            text = "BROWSE BY LANGUAGE"
            textSize = 13f
            setTextColor(0xFFB8A8FF.toInt())
            typeface = Typeface.DEFAULT_BOLD
            setPadding(2, 18, 0, 9)
        }
        root.addView(heading)
        addTileRow(root, listOf("Hindi", "Bhojpuri", "Bangla"))
        val providerHeading = TextView(this).apply {
            text = "CHANNEL COLLECTIONS"
            textSize = 13f
            setTextColor(0xFFB8A8FF.toInt())
            typeface = Typeface.DEFAULT_BOLD
            setPadding(2, 18, 0, 9)
        }
        root.addView(providerHeading)
        addTileRow(root, listOf("Free Live TV", "Sony", "Zee"))
        addTileRow(root, listOf("Sports", "Movies", "Kids"))
        val foot = TextView(this).apply {
            text = "FREE / LICENSED STREAMS ONLY  •  PAID CHANNELS NEED VALID SUBSCRIPTION"
            textSize = 10f
            setTextColor(0xFF7D8298.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 16, 0, 0)
        }
        root.addView(foot)
        setContentView(root)
        hero.requestFocus()
    }

    private fun addTileRow(root: LinearLayout, labels: List<String>) {
        val row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        labels.forEachIndexed { index, name ->
            val tile = TextView(this).apply {
                text = name
                textSize = 15f
                gravity = Gravity.CENTER
                setTextColor(Color.WHITE)
                isFocusable = true
                isFocusableInTouchMode = true
                setPadding(10, 17, 10, 17)
                background = rounded(if (index == 0) accent else panel, 14)
                setOnClickListener { openCategory(name) }
                setOnFocusChangeListener { v, focused ->
                    v.alpha = if (focused) 1f else .88f
                    v.background = rounded(if (focused) accent else panel, 14)
                }
            }
            val lp = LinearLayout.LayoutParams(0, 68, 1f)
            lp.setMargins(4, 0, 4, 0)
            row.addView(tile, lp)
        }
        val params = LinearLayout.LayoutParams(-1, -2)
        params.bottomMargin = 7
        root.addView(row, params)
    }

    private fun openCategory(name: String) {
        val items = when (name) {
            "Sony" -> listOf("Sony Entertainment Television", "Sony SAB", "Sony MAX", "Sony MAX 2", "Sony PIX", "Sony PAL")
            "Zee" -> listOf("Zee TV", "Zee Anmol", "Zee Cinema", "Zee Action", "&TV", "Zee News")
            "Sports" -> listOf("DD Sports", "Cricket", "Football", "Hockey", "Tennis", "Badminton", "Other Sports")
            "Hindi" -> listOf("DD National", "DD News", "DD Bihar", "DD Jharkhand")
            "Bhojpuri" -> listOf("Bhojpuri programmes (when available on official platform)")
            "Bangla" -> listOf("DD Bangla")
            "Free Live TV" -> listOf("DD National", "DD News", "DD Sports", "DD Bangla", "DD Bihar", "DD Jharkhand")
            else -> listOf("Hindi", "Bhojpuri", "Bangla")
        }
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(38, 24, 38, 24)
            setBackgroundColor(bg)
        }
        val title = TextView(this).apply {
            text = name.uppercase()
            textSize = 29f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.WHITE)
            setPadding(0, 0, 0, 8)
        }
        root.addView(title)
        val language = TextView(this).apply {
            text = "LANGUAGES: HINDI  •  BHOJPURI  •  BANGLA ONLY"
            textSize = 11f
            setTextColor(0xFFB8A8FF.toInt())
            setPadding(0, 0, 0, 16)
        }
        root.addView(language)
        items.forEach { item ->
            val row = TextView(this).apply {
                text = "▶   $item"
                textSize = 17f
                setTextColor(Color.WHITE)
                isFocusable = true
                setPadding(18, 14, 18, 14)
                background = rounded(panel, 12)
                setOnClickListener {
                    if (name == "Free Live TV" || name == "Hindi" || name == "Bangla" || name == "Sports") {
                        showOfficialLive()
                    } else {
                        showInfo("This channel needs an authorised broadcaster stream or subscription. It is not unlocked by NOVA PLAY.")
                    }
                }
            }
            val lp = LinearLayout.LayoutParams(-1, -2)
            lp.bottomMargin = 7
            root.addView(row, lp)
        }
        val note = TextView(this).apply {
            text = "Tap a free channel to open the official Prasar Bharati WAVES live platform. Sony/Zee and other paid channels need valid provider access. Channel listing does not mean a stream is included."
            textSize = 12f
            setTextColor(0xFFB8BED0.toInt())
            setPadding(2, 12, 2, 18)
        }
        root.addView(note)
        val back = TextView(this).apply {
            text = "‹  BACK TO HOME"
            textSize = 14f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            isFocusable = true
            setPadding(24, 14, 24, 14)
            background = rounded(accent, 12)
            setOnClickListener { showHome() }
        }
        root.addView(back)
        setContentView(root)
        back.requestFocus()
    }

    private fun showOfficialLive() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
        }
        val bar = TextView(this).apply {
            text = "‹  BACK        OFFICIAL WAVES LIVE TV"
            textSize = 16f
            setTextColor(Color.WHITE)
            setPadding(22, 16, 22, 16)
            gravity = Gravity.CENTER_VERTICAL
            isFocusable = true
            background = rounded(accent, 10)
            setOnClickListener { showHome() }
        }
        root.addView(bar)
        val web = WebView(this)
        liveWebView = web
        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true
        web.settings.mediaPlaybackRequiresUserGesture = false
        web.settings.loadsImagesAutomatically = true
        web.webChromeClient = WebChromeClient()
        web.webViewClient = WebViewClient()
        web.loadUrl("https://wavespb.com/")
        root.addView(web, LinearLayout.LayoutParams(-1, 0, 1f))
        setContentView(root)
        bar.requestFocus()
    }

    private fun showInfo(message: String) {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(40, 30, 40, 30)
            setBackgroundColor(bg)
        }
        val info = TextView(this).apply {
            text = message
            textSize = 18f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }
        root.addView(info)
        val back = TextView(this).apply {
            text = "BACK"
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            isFocusable = true
            setPadding(30, 16, 30, 16)
            background = rounded(accent, 12)
            setOnClickListener { showHome() }
        }
        root.addView(back)
        setContentView(root)
        back.requestFocus()
    }

    @Suppress("DEPRECATION")
    override fun onBackPressed() {
        val web = liveWebView
        if (web != null && web.canGoBack()) {
            web.goBack()
        } else {
            showHome()
        }
    }

    override fun onDestroy() {
        liveWebView?.destroy()
        liveWebView = null
        super.onDestroy()
    }

    private fun rounded(color: Int, radius: Int): GradientDrawable =
        GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius.toFloat()
        }
}

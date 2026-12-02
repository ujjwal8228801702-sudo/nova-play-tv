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
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView

class MainActivity : Activity() {
    private val bg = Color.rgb(8, 10, 22)
    private val accent = Color.rgb(126, 87, 255)
    private val panel = 0xFF171B30.toInt()
    private var exoPlayer: ExoPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        showHome()
    }

    private fun showHome() {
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
            textSize = 11f
            setTextColor(0xFFB8A8FF.toInt())
            letterSpacing = .06f
            maxLines = 2
            includeFontPadding = false
            setPadding(2, 5, 2, 18)
        }
        root.addView(subtitle)
        val hero = TextView(this).apply {
            text = "LIVE TV\n\nFree channel section — no WAVES login."
            textSize = 21f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER_VERTICAL
            setPadding(26, 18, 26, 18)
            background = rounded(0xFF211B43.toInt(), 22)
            minHeight = 138
            isFocusable = true
            setOnClickListener { showFreeLiveInfo() }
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
        addTileRow(root, listOf("Free-to-Air", "Sony", "Zee"))
        addTileRow(root, listOf("Sports", "Movies", "Kids"))
        val foot = TextView(this).apply {
            text = "FREE / LICENSED STREAMS ONLY  •  PAID CHANNELS NEED VALID SUBSCRIPTION"
            textSize = 10f
            setTextColor(0xFF7D8298.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 16, 0, 0)
        }
        root.addView(foot)
        setScrollableContent(root)
        hero.requestFocus()
    }

    private fun addTileRow(root: LinearLayout, labels: List<String>) {
        val row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        labels.forEachIndexed { index, name ->
            val tile = TextView(this).apply {
                text = name
                textSize = 14f
                gravity = Gravity.CENTER
                maxLines = 2
                includeFontPadding = false
                minHeight = 76
                setTextColor(Color.WHITE)
                isFocusable = true
                isFocusableInTouchMode = true
                setPadding(5, 8, 5, 8)
                background = rounded(if (index == 0) accent else panel, 14)
                setOnClickListener { openCategory(name) }
                setOnFocusChangeListener { v, focused ->
                    v.alpha = if (focused) 1f else .88f
                    v.background = rounded(if (focused) accent else panel, 14)
                }
            }
            val lp = LinearLayout.LayoutParams(0, 76, 1f)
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
            "Bhojpuri" -> listOf("Bhojpuri programmes (when available)")
            "Bangla" -> listOf("DD Bangla")
            "Free-to-Air" -> listOf("DD National", "DD News", "DD Sports", "DD Kisan", "DD Bharati", "DD Bangla", "DD Bihar", "DD Jharkhand", "DD UP", "DD MP", "DD Assam", "DD Punjabi", "DD Rajasthan", "Sansad TV 1", "Sansad TV 2", "B4U Bhojpuri", "Bhojpuri Cinema", "Epic Bhojpuri", "B4U Music", "ABP News", "Aaj Tak", "Zee News", "Sony Pal", "Shemaroo TV", "Dangal", "Star Utsav", "Manoranjan TV", "Goldmines", "Satsang")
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
            textSize = 10f
            setTextColor(0xFFB8A8FF.toInt())
            maxLines = 2
            includeFontPadding = false
            setPadding(0, 0, 0, 16)
        }
        root.addView(language)
        // TV-friendly two-column channel grid: channels sit side by side.
        items.chunked(2).forEach { pair ->
            val channelRow = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
            }
            pair.forEach { item ->
                val tile = TextView(this).apply {
                    text = "▶  $item"
                    textSize = 15f
                    setTextColor(Color.WHITE)
                    gravity = Gravity.CENTER
                    maxLines = 3
                    includeFontPadding = true
                    minHeight = 92
                    isFocusable = true
                    isFocusableInTouchMode = true
                    setPadding(12, 12, 12, 12)
                    background = rounded(panel, 14)
                    setOnFocusChangeListener { v, focused ->
                        v.background = rounded(if (focused) accent else panel, 14)
                    }
                    setOnClickListener {
                        if (name == "Free-to-Air" || name == "Hindi" || name == "Bangla" || name == "Sports") {
                            openOfficialLivePage(item)
                        } else {
                            showInfo("This channel needs an authorised broadcaster stream or subscription. It is not unlocked by NOVA PLAY.")
                        }
                    }
                }
                val tileParams = LinearLayout.LayoutParams(0, -2, 1f)
                tileParams.setMargins(5, 5, 5, 5)
                channelRow.addView(tile, tileParams)
            }
            if (pair.size == 1) {
                val spacer = TextView(this)
                channelRow.addView(spacer, LinearLayout.LayoutParams(0, 1, 1f))
            }
            root.addView(channelRow, LinearLayout.LayoutParams(-1, -2))
        }
        val note = TextView(this).apply {
            text = "WAVES login redirect has been removed. These are channel listings only; playable free streams still need an authorised stream source."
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

    private fun openOfficialLivePage(channelName: String) {
        exoPlayer?.release()
        exoPlayer = null
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 12, 18, 18)
            setBackgroundColor(bg)
        }
        val title = TextView(this).apply {
            text = "NOVA PLAY  •  " + channelName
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
        val message = TextView(this).apply {
            text = "Official Prasar Bharati live page. Available live feeds appear here; not every DD Free Dish channel has an internet stream."
            textSize = 12f
            setTextColor(0xFFB8BED0.toInt())
            setPadding(2, 8, 2, 8)
        }
        root.addView(message)
        val back = TextView(this).apply {
            text = "‹  BACK TO CHANNELS"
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

    override fun onDestroy() {
        exoPlayer?.release()
        exoPlayer = null
        super.onDestroy()
    }

    private fun showFreeLiveInfo() {
        showInfo("NOVA PLAY LIVE TV\n\nWAVES has been removed. No login will be requested.\n\nFree live channel streams are not connected yet. Channel names shown in the app are listings, not playable streams. We will add only authorised free streams. Sony and Zee channels require valid provider access.")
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

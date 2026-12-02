package com.novaplay.tv

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val bg = Color.rgb(8, 10, 22)
    private val accent = Color.rgb(126, 87, 255)
    private val panel = 0xFF171B30.toInt()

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
            textSize = 12f
            setTextColor(0xFFB8A8FF.toInt())
            letterSpacing = .10f
            setPadding(2, 5, 0, 18)
        }
        root.addView(subtitle)

        val hero = TextView(this).apply {
            text = "FREE ENTERTAINMENT\n\nWatch free and officially available content. No in-app payment required."
            textSize = 21f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER_VERTICAL
            setPadding(26, 18, 26, 18)
            background = rounded(0xFF211B43.toInt(), 22)
            minHeight = 138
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
            text = "NO MANDATORY PAYMENT  •  FREE / LICENSED STREAMS ONLY"
            textSize = 10f
            setTextColor(0xFF7D8298.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 16, 0, 0)
        }
        root.addView(foot)
        setContentView(root)
        root.getChildAt(2).requestFocus()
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
            "Sony" -> listOf(
                "Sony Entertainment Television", "Sony SAB", "Sony MAX",
                "Sony MAX 2", "Sony PIX", "Sony PAL"
            )
            "Zee" -> listOf(
                "Zee TV", "Zee Anmol", "Zee Cinema", "Zee Action",
                "&TV", "Zee News"
            )
            "Sports" -> listOf(
                "Cricket", "Football", "Hockey", "Tennis",
                "Badminton", "Other Sports"
            )
            "Hindi" -> listOf("Hindi channels")
            "Bhojpuri" -> listOf("Bhojpuri channels")
            "Bangla" -> listOf("Bangla channels")
            "Free Live TV" -> listOf("Free-to-air channels")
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
                setPadding(18, 14, 18, 14)
                background = rounded(panel, 12)
            }
            val lp = LinearLayout.LayoutParams(-1, -2)
            lp.bottomMargin = 7
            root.addView(row, lp)
        }

        val note = TextView(this).apply {
            text = "Channel names are listed for the app catalogue. Live playback will be enabled only for free-to-air or officially licensed streams in Hindi, Bhojpuri or Bangla. Paid channels require the broadcaster's valid subscription."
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

    private fun rounded(color: Int, radius: Int): GradientDrawable =
        GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius.toFloat()
        }
}

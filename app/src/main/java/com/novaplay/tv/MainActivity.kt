package com.novaplay.tv

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val bg = Color.rgb(8, 10, 22)
    private val accent = Color.rgb(126, 87, 255)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        showHome()
    }

    private fun showHome() {
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(42, 28, 42, 24); setBackgroundColor(bg) }
        val brand = TextView(this).apply { text = "NOVA PLAY"; textSize = 30f; setTextColor(Color.WHITE); typeface = Typeface.DEFAULT_BOLD; letterSpacing = .12f }
        root.addView(brand)
        val subtitle = TextView(this).apply { text = "ENTERTAINMENT, YOUR WAY"; textSize = 11f; setTextColor(Color.LTGRAY); letterSpacing = .18f; setPadding(2, 4, 0, 20) }
        root.addView(subtitle)
        val hero = TextView(this).apply { text = "Welcome to a universe of entertainment\n\nDiscover movies, live channels, sports and more."; textSize = 22f; setTextColor(Color.WHITE); gravity = Gravity.CENTER_VERTICAL; setPadding(28, 18, 28, 18); background = rounded(0xFF211B43.toInt(), 22); minHeight = 145 }
        root.addView(hero, LinearLayout.LayoutParams(-1, 0, 1f))
        val heading = TextView(this).apply { text = "EXPLORE"; textSize = 13f; setTextColor(0xFFB8A8FF.toInt()); typeface = Typeface.DEFAULT_BOLD; setPadding(2, 18, 0, 10) }
        root.addView(heading)
        val row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        val categories = listOf("Movies", "Live TV", "News", "Sports", "Music", "Kids", "Favorites", "Settings")
        categories.forEachIndexed { index, name ->
            val tile = TextView(this).apply {
                text = name; textSize = 15f; gravity = Gravity.CENTER; setTextColor(Color.WHITE); isFocusable = true; isFocusableInTouchMode = true
                setPadding(14, 18, 14, 18); background = rounded(if (index == 0) accent else 0xFF171B30.toInt(), 14)
                setOnClickListener { openCategory(name) }
                setOnFocusChangeListener { v, focused -> v.alpha = if (focused) 1f else .82f; if (focused) v.setBackground(rounded(accent, 14)) else v.setBackground(rounded(if (index == 0) accent else 0xFF171B30.toInt(), 14)) }
            }
            val lp = LinearLayout.LayoutParams(0, 78, 1f); lp.setMargins(4, 0, 4, 0); row.addView(tile, lp)
        }
        root.addView(row)
        val foot = TextView(this).apply { text = "NOVA PLAY  •  Free and licensed content only"; textSize = 10f; setTextColor(0xFF7D8298.toInt()); gravity = Gravity.END; setPadding(0, 14, 2, 0) }
        root.addView(foot)
        setContentView(root)
        root.post { if (row.childCount > 0) row.getChildAt(0).requestFocus() }
    }

    private fun openCategory(name: String) {
        if (name == "Settings") {
            Toast.makeText(this, "Settings screen coming soon", Toast.LENGTH_SHORT).show(); return
        }
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER; setPadding(40, 30, 40, 30); setBackgroundColor(bg) }
        val title = TextView(this).apply { text = name; textSize = 32f; typeface = Typeface.DEFAULT_BOLD; setTextColor(Color.WHITE); gravity = Gravity.CENTER }
        root.addView(title)
        val note = TextView(this).apply { text = "Your $name collection will appear here. Add only content you own or are licensed to stream."; textSize = 16f; setTextColor(0xFFB8BED0.toInt()); gravity = Gravity.CENTER; setPadding(0, 18, 0, 26) }
        root.addView(note)
        val back = TextView(this).apply { text = "‹  BACK TO HOME"; textSize = 14f; setTextColor(Color.WHITE); gravity = Gravity.CENTER; isFocusable = true; setPadding(24, 14, 24, 14); background = rounded(accent, 12); setOnClickListener { showHome() } }
        root.addView(back); setContentView(root); back.requestFocus()
    }

    private fun rounded(color: Int, radius: Int): android.graphics.drawable.GradientDrawable = android.graphics.drawable.GradientDrawable().apply { setColor(color); cornerRadius = radius.toFloat() }
}

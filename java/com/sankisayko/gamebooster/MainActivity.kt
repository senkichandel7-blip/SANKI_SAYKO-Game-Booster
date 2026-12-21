
package com.sankisayko.gamebooster

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import android.app.ActivityManager

class MainActivity : Activity() {
    private val bg = Color.rgb(13, 18, 32)
    private val panel = Color.rgb(28, 38, 58)
    private val green = Color.rgb(32, 205, 125)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(22, 25, 22, 20)
            setBackgroundColor(bg)
        }

        fun heading(text: String, size: Float, color: Int = Color.WHITE) {
            page.addView(TextView(this).apply {
                this.text = text
                textSize = size
                setTextColor(color)
                gravity = Gravity.CENTER
                setPadding(4, 8, 4, 8)
            })
        }

        fun button(text: String, action: () -> Unit) {
            val b = Button(this).apply {
                this.text = text
                setOnClickListener { action() }
            }
            page.addView(b, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { setMargins(0, 6, 0, 6) })
        }

        heading("SANKI_SAYKO", 29f, green)
        heading("GAME BOOSTER", 20f)
        heading("GAMING CONTROL CENTER", 12f, Color.LTGRAY)

        val am = getSystemService(ACTIVITY_SERVICE) as ActivityManager
        val mem = ActivityManager.MemoryInfo()
        am.getMemoryInfo(mem)

        heading("DEVICE: ${android.os.Build.MODEL}", 14f)
        heading("ANDROID: ${android.os.Build.VERSION.RELEASE}", 14f)
        heading("TOTAL RAM: ${mem.totalMem / (1024 * 1024 * 1024)} GB", 14f)

        button("START FREE FIRE") {
            val games = listOf("com.dts.freefireth", "com.dts.freefiremax")
            val launch = games.firstNotNullOfOrNull {
                packageManager.getLaunchIntentForPackage(it)
            }
            if (launch != null) startActivity(launch)
            else Toast.makeText(this, "Free Fire not found", Toast.LENGTH_LONG).show()
        }

        button("STORAGE SETTINGS") {
            startActivity(Intent(Settings.ACTION_INTERNAL_STORAGE_SETTINGS))
        }

        button("NETWORK SETTINGS") {
            startActivity(Intent(Settings.ACTION_WIRELESS_SETTINGS))
        }

        button("BATTERY SETTINGS") {
            startActivity(Intent(Settings.ACTION_BATTERY_SAVER_SETTINGS))
        }

        button("ABOUT BOOSTER") {
            Toast.makeText(
                this,
                "This app opens useful settings. It cannot magically increase RAM or internet speed.",
                Toast.LENGTH_LONG
            ).show()
        }

        heading("Play smoothly. Keep your phone cool.", 12f, Color.LTGRAY)
        setContentView(page)
    }
}

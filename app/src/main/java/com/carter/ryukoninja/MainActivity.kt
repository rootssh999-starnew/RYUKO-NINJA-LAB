package com.carter.ryukoninja

import android.app.Activity
import android.os.Bundle
import android.content.Context
import android.graphics.Color
import android.widget.*

class MainActivity : Activity() {
    private val bg = Color.rgb(12, 13, 18)
    private val panel = Color.rgb(28, 30, 39)
    private val red = Color.rgb(220, 35, 58)
    private val prefs by lazy { getSharedPreferences("ryuko_notes", Context.MODE_PRIVATE) }

    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); home() }

    private fun page(title: String, subtitle: String): LinearLayout {
        val p = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 24, 20, 20)
            setBackgroundColor(bg)
        }
        p.addView(TextView(this).apply { text = "RYUKO  /  NINJA LAB"; textSize = 12f; setTextColor(red) })
        p.addView(TextView(this).apply { text = title; textSize = 26f; setTextColor(Color.WHITE); setPadding(0, 10, 0, 3) })
        p.addView(TextView(this).apply { text = subtitle; textSize = 13f; setTextColor(Color.LTGRAY); setPadding(0, 0, 0, 16) })
        return p
    }

    private fun button(label: String, run: () -> Unit) = Button(this).apply {
        text = label
        setTextColor(Color.WHITE)
        setBackgroundTintList(android.content.res.ColorStateList.valueOf(panel))
        setOnClickListener { run() }
    }

    private fun tile(title: String, detail: String, run: () -> Unit): LinearLayout {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(14, 10, 14, 8)
            setBackgroundColor(panel)
            addView(TextView(this@MainActivity).apply { text = title; textSize = 16f; setTextColor(red) })
            addView(TextView(this@MainActivity).apply { text = detail; textSize = 12f; setTextColor(Color.LTGRAY) })
            addView(button("OPEN", run))
        }
        box.layoutParams = LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = 10 }
        return box
    }

    private fun show(content: LinearLayout) { setContentView(ScrollView(this).apply { addView(content) }) }

    private fun home() {
        val p = page("Command dashboard", "Companion tools • game reference version 1.5.3")
        p.addView(tile("PLAYER PROFILE", "Record your level, health and energy.") { profile() })
        p.addView(tile("CURRENCY TRACKER", "Record coins, DC and other displayed currency.") { currency() })
        p.addView(tile("UPGRADE PLANNER", "Plan equipment upgrades and estimated costs.") { upgrades() })
        p.addView(tile("ABILITY NOTES", "Keep skill, elixir and strategy notes.") { abilities() })
        p.addView(tile("DEVICE CHECK", "View basic Android device information.") { device() })
        p.addView(TextView(this).apply {
            text = "This companion app does not access or change the game's private data."
            textSize = 11f; setTextColor(Color.GRAY); setPadding(0, 12, 0, 0)
        })
        show(p)
    }

    private fun field(p: LinearLayout, label: String, key: String, initial: String = "") {
        p.addView(TextView(this).apply { text = label; textSize = 14f; setTextColor(Color.WHITE) })
        val input = EditText(this).apply {
            setText(prefs.getString(key, initial))
            setTextColor(Color.WHITE); setHintTextColor(Color.GRAY)
            hint = "Enter $label"; setSingleLine(true)
        }
        p.addView(input)
        p.addView(button("SAVE") {
            prefs.edit().putString(key, input.text.toString()).apply()
            Toast.makeText(this, "$label saved", Toast.LENGTH_SHORT).show()
        })
    }

    private fun profile() {
        val p = page("Player profile", "Manually record values visible in your game.")
        field(p, "Character level", "level", "10")
        field(p, "Health", "health", "100/100")
        field(p, "Energy", "energy", "10/300")
        p.addView(button("BACK") { home() }); show(p)
    }

    private fun currency() {
        val p = page("Currency tracker", "Personal notes only; not written into the game.")
        field(p, "Coins", "coins", "200")
        field(p, "DC", "dc", "0")
        field(p, "Other currency", "other", "150")
        p.addView(button("BACK") { home() }); show(p)
    }

    private fun upgrades() {
        val p = page("Upgrade planner", "Plan upgrades before spending in-game resources.")
        field(p, "Current weapon", "weapon")
        field(p, "Planned upgrade", "upgrade")
        field(p, "Estimated cost", "cost")
        field(p, "Priority / notes", "priority")
        p.addView(button("BACK") { home() }); show(p)
    }

    private fun abilities() {
        val p = page("Ability notes", "Keep personal notes about skills, elixirs and tactics.")
        field(p, "Skill name", "skill")
        field(p, "Elixir notes", "elixir")
        field(p, "Strategy notes", "strategy")
        p.addView(button("BACK") { home() }); show(p)
    }

    private fun device() {
        val p = page("Device check", "Basic Android information.")
        p.addView(TextView(this).apply {
            text = """Manufacturer: ${android.os.Build.MANUFACTURER}
Model: ${android.os.Build.MODEL}
Android: ${android.os.Build.VERSION.RELEASE}
SDK: ${android.os.Build.VERSION.SDK_INT}
App version: 1.0

No root, overlay, accessibility, storage or network permissions are requested.""".trimIndent()
            textSize = 15f; setTextColor(Color.LTGRAY); setPadding(14, 18, 14, 18); setBackgroundColor(panel)
        })
        p.addView(button("BACK") { home() }); show(p)
    }
}

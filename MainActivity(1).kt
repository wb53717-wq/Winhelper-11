package com.winhelper11

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private val blue = Color.rgb(37, 99, 235)
    private lateinit var desktop: FrameLayout
    private var startMenu: View? = null
    private var accent = blue

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(15, 23, 42)
        window.navigationBarColor = Color.rgb(15, 23, 42)
        buildDesktop()
    }

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    private fun buildDesktop() {
        desktop = FrameLayout(this).apply {
            setBackgroundColor(Color.rgb(27, 69, 119))
        }
        val wallpaper = TextView(this).apply {
            text = "WinHelper 11"
            textSize = 27f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            alpha = 0.88f
        }
        desktop.addView(wallpaper, FrameLayout.LayoutParams(-1, -1))

        val icons = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(14), dp(18), 0, 0)
        }
        listOf("📁  Explorador", "🌐  Navegador", "⚙️  Configurações").forEach { label ->
            val b = TextView(this).apply {
                text = label
                textSize = 14f
                setTextColor(Color.WHITE)
                setPadding(dp(10), dp(12), dp(10), dp(12))
                setOnClickListener { openWindow(label.substringAfter("  ")) }
            }
            icons.addView(b)
        }
        desktop.addView(icons)

        val taskbar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setBackgroundColor(Color.argb(235, 20, 28, 43))
            setPadding(dp(8), dp(7), dp(8), dp(7))
        }
        val start = TextView(this).apply {
            text = "⊞"
            textSize = 29f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(dp(14), 0, dp(14), 0)
            setOnClickListener { toggleStart() }
        }
        val search = TextView(this).apply {
            text = "⌕"
            textSize = 25f
            setTextColor(Color.WHITE)
            setPadding(dp(12), 0, dp(12), 0)
            setOnClickListener { openWindow("Pesquisar") }
        }
        val clock = TextView(this).apply {
            text = "WinHelper 11"
            textSize = 12f
            setTextColor(Color.WHITE)
            setPadding(dp(12), 0, dp(12), 0)
        }
        taskbar.addView(start)
        taskbar.addView(search)
        taskbar.addView(clock)
        val barParams = FrameLayout.LayoutParams(-1, dp(58), Gravity.BOTTOM)
        desktop.addView(taskbar, barParams)
        setContentView(desktop)
    }

    private fun toggleStart() {
        startMenu?.let { desktop.removeView(it); startMenu = null; return }
        val panel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(18), dp(18), dp(18))
            background = android.graphics.drawable.GradientDrawable().apply {
                setColor(Color.rgb(245, 247, 251))
                cornerRadius = dp(22).toFloat()
            }
        }
        val title = TextView(this).apply {
            text = "Iniciar"
            textSize = 23f
            setTextColor(Color.rgb(25, 35, 55))
        }
        panel.addView(title)
        listOf("Explorador de Arquivos", "Navegador", "Loja WinHelper", "Configurações").forEach { item ->
            val b = Button(this).apply {
                text = item
                isAllCaps = false
                setOnClickListener { desktop.removeView(panel); startMenu = null; openWindow(item) }
            }
            panel.addView(b)
        }
        val params = FrameLayout.LayoutParams(dp(310), dp(390), Gravity.BOTTOM or Gravity.CENTER_HORIZONTAL)
        params.bottomMargin = dp(68)
        desktop.addView(panel, params)
        startMenu = panel
    }

    private fun openWindow(name: String) {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            background = android.graphics.drawable.GradientDrawable().apply {
                setColor(Color.rgb(248, 250, 252))
                cornerRadius = dp(14).toFloat()
                setStroke(dp(1), Color.LTGRAY)
            }
            elevation = dp(12).toFloat()
        }
        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setBackgroundColor(accent)
            setPadding(dp(12), dp(8), dp(8), dp(8))
        }
        val title = TextView(this).apply {
            text = name
            textSize = 15f
            setTextColor(Color.WHITE)
            layoutParams = LinearLayout.LayoutParams(0, -2, 1f)
        }
        val close = TextView(this).apply {
            text = "✕"
            textSize = 18f
            setTextColor(Color.WHITE)
            setPadding(dp(10), dp(4), dp(10), dp(4))
            setOnClickListener { desktop.removeView(card) }
        }
        header.addView(title); header.addView(close)
        card.addView(header)
        val body = TextView(this).apply {
            text = when {
                name.contains("Config", true) -> "Personalização\n\nCor da janela: azul\n\nEsta é uma versão inicial. Mais opções serão adicionadas."
                name.contains("Loja", true) -> "Loja WinHelper\n\nCatálogo inicial de aplicativos em desenvolvimento."
                name.contains("Navegador", true) -> "Navegador\n\nA integração com páginas da internet será adicionada em uma próxima versão."
                name.contains("Pesquisar", true) -> "Pesquisar aplicativos e arquivos"
                else -> "Acesso aos arquivos do aparelho será integrado nesta próxima etapa."
            }
            textSize = 15f
            setTextColor(Color.rgb(30, 41, 59))
            setPadding(dp(16), dp(20), dp(16), dp(20))
        }
        card.addView(body)
        val params = FrameLayout.LayoutParams(dp(330), dp(260), Gravity.CENTER)
        params.leftMargin = dp(12)
        params.rightMargin = dp(12)
        desktop.addView(card, params)
    }
}

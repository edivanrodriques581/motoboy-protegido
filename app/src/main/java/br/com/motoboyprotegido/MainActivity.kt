
package br.com.motoboyprotegido

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.graphics.Typeface
import android.view.ViewGroup

class MainActivity : Activity() {
    private val entries = mutableListOf<String>()
    private lateinit var logView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(36, 36, 36, 36)
        }

        val title = TextView(this).apply {
            text = "Motoboy Protegido"
            textSize = 26f
            typeface = Typeface.DEFAULT_BOLD
        }
        content.addView(title)

        val intro = TextView(this).apply {
            text = "Protótipo inicial. Registre situações para testar a tela."
            textSize = 16f
            setPadding(0, 16, 0, 20)
        }
        content.addView(intro)

        logView = TextView(this).apply {
            text = "Nenhum registro nesta sessão."
            textSize = 15f
        }

        fun addRecord(label: String) {
            entries.add(0, "• $label")
            logView.text = entries.joinToString("\n\n")
        }

        listOf(
            "Oferta recusada",
            "Oferta com local de risco",
            "Problema no GPS",
            "Outro problema"
        ).forEach { label ->
            val button = Button(this).apply {
                text = label
                setOnClickListener { addRecord(label) }
            }
            content.addView(button, ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
        }

        content.addView(logView)
        val scroll = ScrollView(this)
        scroll.addView(content)
        setContentView(scroll)
    }
}

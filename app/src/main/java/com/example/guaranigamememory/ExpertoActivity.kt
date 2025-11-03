package com.example.guaranigamememory

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.view.View
import android.widget.Button
import android.widget.GridLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.widget.FrameLayout
import java.util.*

class ExpertoActivity : AppCompatActivity() {

    private lateinit var gridCartas: GridLayout
    private lateinit var btnVolver: Button

    // 8 pares (16 cartas)
    private val palabras = arrayOf(
        "Ava", "Hombre",
        "Yvoty", "Flor",
        "Kuarahy", "Sol",
        "Jagua", "Perro",
        "Mbopi", "Cielo",
        "Karai", "Señor",
        "Tupa", "Dios",
        "Jasy", "Luna"
    )

    private val cartas = ArrayList<TextView>()
    private val seleccionadas = ArrayList<TextView>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_experto)

        gridCartas = findViewById(R.id.gridCartas)
        btnVolver = findViewById(R.id.btnVolverExperto)

        btnVolver.setOnClickListener {
            try {
                val intent = Intent(this, Class.forName("com.example.guaranigamememory.MainActivity"))
                startActivity(intent)
                finish()
            } catch (e: Exception) {
                Toast.makeText(this, "Error al volver: " + e.message, Toast.LENGTH_SHORT).show()
            }
        }

        crearCartas()
    }

    private fun crearCartas() {
        val listaPalabras = ArrayList<String>()
        for (p in palabras) listaPalabras.add(p)

        // Mezclar
        Collections.shuffle(listaPalabras)

        for (texto in listaPalabras) {
            val cartaLayout = layoutInflater.inflate(R.layout.item_carta, gridCartas, false) as FrameLayout
            val tvTexto = cartaLayout.findViewById<TextView>(R.id.tvTextoCarta)

            tvTexto.text = texto
            tvTexto.visibility = View.GONE

            // ===== Ajuste para versiones antiguas y múltiples cartas =====
            val params = GridLayout.LayoutParams()
            params.width = 200
            params.height = 300
            params.setMargins(8, 8, 8, 8)
            cartaLayout.layoutParams = params

            cartaLayout.setOnClickListener {
                if (seleccionadas.contains(tvTexto) || seleccionadas.size >= 2) return@setOnClickListener

                tvTexto.visibility = View.VISIBLE
                seleccionadas.add(tvTexto)

                if (seleccionadas.size == 2) {
                    val c1 = seleccionadas[0]
                    val c2 = seleccionadas[1]

                    if (esPar(c1.text.toString(), c2.text.toString())) {
                        Toast.makeText(this, "¡Correcto!", Toast.LENGTH_SHORT).show()
                        seleccionadas.clear()

                        // Verificar si todas las cartas están descubiertas
                        var todasVisibles = true
                        for (carta in cartas) {
                            if (carta.visibility != View.VISIBLE) {
                                todasVisibles = false
                                break
                            }
                        }

                        if (todasVisibles) {
                            Toast.makeText(this, "🎉 ¡Felicidades! Completaste el nivel experto.", Toast.LENGTH_LONG).show()
                        }

                    } else {
                        Handler().postDelayed({
                            c1.visibility = View.GONE
                            c2.visibility = View.GONE
                            seleccionadas.clear()
                        }, 700)
                    }
                }
            }

            gridCartas.addView(cartaLayout)
            cartas.add(tvTexto)
        }
    }

    private fun esPar(a: String, b: String): Boolean {
        return (a == "Ava" && b == "Hombre") || (a == "Hombre" && b == "Ava") ||
                (a == "Yvoty" && b == "Flor") || (a == "Flor" && b == "Yvoty") ||
                (a == "Kuarahy" && b == "Sol") || (a == "Sol" && b == "Kuarahy") ||
                (a == "Jagua" && b == "Perro") || (a == "Perro" && b == "Jagua") ||
                (a == "Mbopi" && b == "Cielo") || (a == "Cielo" && b == "Mbopi") ||
                (a == "Karai" && b == "Señor") || (a == "Señor" && b == "Karai") ||
                (a == "Tupa" && b == "Dios") || (a == "Dios" && b == "Tupa") ||
                (a == "Jasy" && b == "Luna") || (a == "Luna" && b == "Jasy")
    }
}

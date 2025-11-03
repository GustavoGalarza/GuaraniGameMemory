package com.example.guaranigamememory

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.GridLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.*
import android.widget.FrameLayout


class FacilActivity : AppCompatActivity() {

    private lateinit var gridCartas: GridLayout
    private lateinit var btnVolver: Button

    private val palabras = arrayOf(
        "Ava", "Hombre",
        "Yvoty", "Flor",
        "Kuarahy", "Sol"
    )

    private val cartas = ArrayList<TextView>()
    private val seleccionadas = ArrayList<TextView>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_facil)

        gridCartas = findViewById(R.id.gridCartas)
        btnVolver = findViewById(R.id.btnVolverFacil)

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
            // Inflar el layout de la carta
            val cartaLayout = layoutInflater.inflate(R.layout.item_carta, gridCartas, false) as FrameLayout
            val tvTexto = cartaLayout.findViewById<TextView>(R.id.tvTextoCarta)

            // Guardar el texto en el TextView pero ocultarlo al inicio
            tvTexto.text = texto
            tvTexto.visibility = View.GONE

            // Mostrar el "reverso" de la carta (FrameLayout)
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
                        var todasVisibles = true
                        for (carta in cartas) {
                            if (carta.visibility != View.VISIBLE) {
                                todasVisibles = false
                                break
                            }
                        }

                        if (todasVisibles) {
                            Toast.makeText(this, "🎉 ¡Felicidades! Completaste el nivel fácil.", Toast.LENGTH_LONG).show()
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

            // Agregar al GridLayout
            gridCartas.addView(cartaLayout)
            cartas.add(tvTexto)
        }
    }


    private fun manejarClickCarta(carta: TextView) {
        if (seleccionadas.contains(carta) || seleccionadas.size >= 2) return

        carta.visibility = View.VISIBLE
        seleccionadas.add(carta)

        if (seleccionadas.size == 2) {
            val c1 = seleccionadas[0]
            val c2 = seleccionadas[1]

            // pares: Ava - Hombre, Yvoty - Flor, Kuarahy - Sol
            if (esPar(c1.text.toString(), c2.text.toString())) {
                Toast.makeText(this, "¡Correcto!", Toast.LENGTH_SHORT).show()
                seleccionadas.clear()
            } else {
                // si no es par, ocultar después de un pequeño retraso
                Handler().postDelayed(object : Runnable {
                    override fun run() {
                        c1.visibility = View.INVISIBLE
                        c2.visibility = View.INVISIBLE
                        seleccionadas.clear()
                    }
                }, 700)

            }
        }
    }

    private fun esPar(a: String, b: String): Boolean {
        return (a == "Ava" && b == "Hombre") ||
                (a == "Hombre" && b == "Ava") ||
                (a == "Yvoty" && b == "Flor") ||
                (a == "Flor" && b == "Yvoty") ||
                (a == "Kuarahy" && b == "Sol") ||
                (a == "Sol" && b == "Kuarahy")
    }
}

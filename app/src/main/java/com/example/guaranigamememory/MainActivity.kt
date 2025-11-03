package com.example.guaranigamememory

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.content.Intent

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvDescripcion = findViewById<TextView>(R.id.tvDescripcion)

        // Botón: Fácil
        findViewById<Button>(R.id.btnFacil).setOnClickListener {
            try {
                val intent = Intent(this, Class.forName("com.example.guaranigamememory.FacilActivity"))
                startActivity(intent)
            } catch (e: Exception) {
                tvDescripcion.text = "Error al abrir nivel fácil: ${e.message}"
            }
        }

        // Botón: Media
        findViewById<Button>(R.id.btnMedio).setOnClickListener {
            try {
                val intent = Intent(this, Class.forName("com.example.guaranigamememory.MediaActivity"))
                startActivity(intent)
            } catch (e: Exception) {
                tvDescripcion.text = "Error al abrir nivel medio: ${e.message}"
            }
        }

        // Botón: Experto
        findViewById<Button>(R.id.btnExperto).setOnClickListener {
            try {
                val intent = Intent(this, Class.forName("com.example.guaranigamememory.ExpertoActivity"))
                startActivity(intent)
            } catch (e: Exception) {
                tvDescripcion.text = "Error al abrir nivel experto: ${e.message}"
            }
        }
    }
}

package com.example.smartdisplay

import androidx.fragment.app.FragmentActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : FragmentActivity() {

    private var mensajeIndex = 0
    private val mensajes = arrayOf(
        "Bienvenido al SmartDisplay",
        "SmartDisplay funcionando correctamente",
        "Hola Profe Paty 💜",
        "Proyecto hecho por Orlando, Juan y Ale 💜",
        "Disfruta tu día"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val txtHora = findViewById<TextView>(R.id.txtHora)
        val txtClima = findViewById<TextView>(R.id.txtClima)
        val txtMensaje = findViewById<TextView>(R.id.txtMensaje)
        val btnCambiar = findViewById<Button>(R.id.btnCambiar)

        btnCambiar.setOnClickListener {
            mensajeIndex = (mensajeIndex + 1) % mensajes.size
            txtMensaje.text = mensajes[mensajeIndex]
        }
    }
}

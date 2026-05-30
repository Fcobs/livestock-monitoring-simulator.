
package com.riosj.monitoreoporcino


import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlin.random.Random

class MainActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: PorcinoAdapter
    private val porcinos = mutableListOf<Porcino>()
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar datos
        inicializarPorcinos()

        // Configurar RecyclerView
        recyclerView = findViewById(R.id.recyclerViewPorcinos)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = PorcinoAdapter(porcinos)
        recyclerView.adapter = adapter

        // Actualización automática cada 15 segundos
        iniciarActualizacion()
    }

    private fun inicializarPorcinos() {
        val nombres = listOf("Napoleón", "Bola de Nieve", "Chillón", "Bóxer", "Trébol", "Benjamín")

        nombres.forEachIndexed { index, nombre ->
            porcinos.add(
                Porcino(
                    id = index + 1,
                    nombre = nombre,
                    temperatura = 38.0 + Random.nextDouble(0.5, 1.5),
                    ritmoCardiaco = Random.nextInt(70, 90),
                    bateria = Random.nextInt(60, 100)
                )
            )
        }
    }

    private fun iniciarActualizacion() {
        handler.postDelayed(object : Runnable {
            override fun run() {
                porcinos.forEach { it.actualizar() }
                adapter.notifyDataSetChanged()
                handler.postDelayed(this, 15000) // 15 segundos
            }
        }, 15000)
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacksAndMessages(null)
    }
}

// Modelo de datos simple
data class Porcino(
    val id: Int,
    val nombre: String,
    var temperatura: Double,
    var ritmoCardiaco: Int,
    var bateria: Int
) {
    // Usar colores directos sin recursos
    val estadoColor: Int
        get() = when {
            temperatura > 40.0 || ritmoCardiaco > 120 -> Color.parseColor("#F44336") // Rojo
            temperatura > 39.5 || ritmoCardiaco > 100 -> Color.parseColor("#FF9800") // Naranja
            else -> Color.parseColor("#4CAF50") // Verde
        }

    val estadoTexto: String
        get() = when {
            temperatura > 40.0 || ritmoCardiaco > 120 -> "CRÍTICO"
            temperatura > 39.5 || ritmoCardiaco > 100 -> "Advertencia"
            else -> "Normal"
        }

    fun actualizar() {
        temperatura += Random.nextDouble(-0.3, 0.3)
        temperatura = temperatura.coerceIn(37.0, 41.0)
        ritmoCardiaco += Random.nextInt(-5, 6)
        ritmoCardiaco = ritmoCardiaco.coerceIn(50, 130)
        bateria = (bateria - Random.nextInt(0, 2)).coerceAtLeast(0)
    }
}

package com.riosj.monitoreoporcino


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PorcinoAdapter(private val porcinos: List<Porcino>) :
    RecyclerView.Adapter<PorcinoAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val indicador: View = view.findViewById(R.id.indicadorEstado)
        val nombre: TextView = view.findViewById(R.id.textNombre)
        val id: TextView = view.findViewById(R.id.textId)
        val temperatura: TextView = view.findViewById(R.id.textTemperatura)
        val ritmo: TextView = view.findViewById(R.id.textRitmo)
        val bateria: TextView = view.findViewById(R.id.textBateria)
        val estado: TextView = view.findViewById(R.id.textEstado)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_porcino, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val porcino = porcinos[position]

        holder.nombre.text = porcino.nombre
        holder.id.text = "ID: ${porcino.id}"
        holder.temperatura.text = String.format("%.1f°C", porcino.temperatura)
        holder.ritmo.text = "${porcino.ritmoCardiaco} bpm"
        holder.bateria.text = "\uD83D\uDD0B ${porcino.bateria}%"
        holder.estado.text = porcino.estadoTexto

        // Aplicar color directamente
        val color = porcino.estadoColor
        holder.indicador.setBackgroundColor(color)
        holder.estado.setTextColor(color)
    }

    override fun getItemCount() = porcinos.size
}
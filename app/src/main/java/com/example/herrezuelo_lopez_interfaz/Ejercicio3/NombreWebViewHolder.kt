package com.example.herrezuelo_lopez_interfaz.Ejercicio3

import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.herrezuelo_lopez_interfaz.Ejercicio2.WebSite
import com.example.herrezuelo_lopez_interfaz.R
import com.example.herrezuelo_lopez_interfaz.databinding.ItemNombreWebBinding

// UNA FILA de la lista de nombres
// Guarda las vistas de la fila gracias al binding y sabe rellenarse.
class NombreWebViewHolder(private val binding: ItemNombreWebBinding) :
    RecyclerView.ViewHolder(binding.root) {

    // Rellena la fila.
    // - web: la web a mostrar.
    // - seleccionada: true si esta fila es la elegida (para pintarla de otro color).
    // - alPulsar: función que viene como parámetro y se ejecuta al pulsar sobre la fila.
    fun bind(web: WebSite, seleccionada: Boolean, alPulsar: () -> Unit) {
        // 1) Los datos
        binding.tvNombreLista.text = web.nombre
        binding.ivLogoLista.setImageResource(web.foto)

        // 2) El color de fondo: resaltado si está seleccionada, transparente si no.
        //    ContextCompat.getColor convierte el id del color (R.color.xxx) en el color real.
        val idColor = if (seleccionada) R.color.seleccion else android.R.color.transparent
        binding.root.setBackgroundColor(ContextCompat.getColor(binding.root.context, idColor))

        // 3) Al tocar la fila, ejecutamos la instrucción que nos han dado.
        binding.root.setOnClickListener { alPulsar() }
    }
}
package com.example.herrezuelo_lopez_interfaz.Ejercicio3

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.herrezuelo_lopez_interfaz.Ejercicio2.WebSite
import com.example.herrezuelo_lopez_interfaz.databinding.ItemNombreWebBinding

// ADAPTADOR de la lista de nombres.
// - webs: la lista de webs (la misma del ejercicio 2).
// - alSeleccionar: instrucción (lambda) que se ejecuta al elegir una web.
// Se la pasa el fragment de la lista.
class NombreWebAdapter(
    private val webs: List<WebSite>,
    private val alSeleccionar: (WebSite) -> Unit
) : RecyclerView.Adapter<NombreWebViewHolder>() {

    // Posición de la fila elegida. NO_POSITION (-1) = ninguna todavía.
    private var posicionSeleccionada = RecyclerView.NO_POSITION

    // Creamos una fila nueva y vacía
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NombreWebViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemNombreWebBinding.inflate(inflater, parent, false)
        return NombreWebViewHolder(binding)
    }

    // Rellenamos una fila con datos en la posición dada.
    override fun onBindViewHolder(holder: NombreWebViewHolder, position: Int) {
        val web = webs[position]
        val estaSeleccionada = (position == posicionSeleccionada)

        // Le pasamos a la fila una lambda al ser pulsada llama a seleccionar() con la posición.
        // bindingAdapterPosition = la posición ACTUAL de la fila en el momento del toque.
        holder.bind(web, estaSeleccionada) {
            seleccionar(holder.bindingAdapterPosition)
        }
    }

    // Devuelve el número de filas de la lista.
    override fun getItemCount(): Int = webs.size

    // Marca una fila como seleccionada y avisa al fragment.
    private fun seleccionar(nuevaPosicion: Int) {
        if (nuevaPosicion == RecyclerView.NO_POSITION) return

        // 1) Guardamos cuál era la anterior y cuál es la nueva.
        val anterior = posicionSeleccionada
        posicionSeleccionada = nuevaPosicion

        // 2) Avisamos al RecyclerView de que esas dos filas han cambiado,
        //    para que las vuelva a pintar (la anterior sin resaltar, la nueva resaltada).
        if (anterior != RecyclerView.NO_POSITION) notifyItemChanged(anterior)
        notifyItemChanged(nuevaPosicion)

        // 3) Ejecutamos la instrucción del fragment con la web elegida.
        alSeleccionar(webs[nuevaPosicion])
    }
}
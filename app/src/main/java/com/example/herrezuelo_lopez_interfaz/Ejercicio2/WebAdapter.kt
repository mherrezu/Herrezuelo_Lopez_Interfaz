package com.example.herrezuelo_lopez_interfaz.Ejercicio2

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.herrezuelo_lopez_interfaz.databinding.ItemWebBinding

// ADAPTER: se encarga de dar al RecyclerView las tarjetas que se van a mostrar.

// - Recibe la lista de webs (MutableList, para poder borrar y añadir después).
// - ": RecyclerView.Adapter<WebViewHolder>()": es un Adapter que trabaja con tarjetas de tipo WebViewHolder.
class WebAdapter(
    private val webs: MutableList<WebSite>,
    private val clicarTarjeta: (WebSite) -> Unit
) : RecyclerView.Adapter<WebViewHolder>() {

    // Crea las tarjetas. Solo pocas veces (el RecyclerView las recicla).
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WebViewHolder {
        // 1) Inflamos el molde item_web.xml (convierte un XML en vistas reales).
        val inflater = LayoutInflater.from(parent.context)

        // 2) Bbtenemos su binding (el plano con los huecos)
        //    - parent: la lista donde irá (para calcular bien el tamaño).
        //    - false: hace que no se añada al final de la lista. Esto lo hace el RecyclerView.
        val binding = ItemWebBinding.inflate(inflater, parent, false)

        // 3) Envolvemos el binding en una tarjeta (ViewHolder) y la devolvemos.
        return WebViewHolder(binding)
    }

    // Rellena las tarjetas con los datos de las webs en la posición indicada.
    override fun onBindViewHolder(holder: WebViewHolder, position: Int) {
        // 1) Obtenemos la web en la posición indicada.
        val web = webs[position]

        // 2) Rellenamos la tarjeta con los datos de la web
        holder.bind(web, clicarTarjeta)
    }

    // Devuelve el número de webs que hay.
    override fun getItemCount(): Int = webs.size

    // Borra la web de una posición.
    // Devuelve la web borrada, para poder mostrar su nombre en el aviso.
    fun eliminar(posicion: Int): WebSite {
        // 1) Eliminamos la web de la lista. removeAt devuelve el elemento quitado: lo guardamos.
        val webBorrada = webs.removeAt(posicion)
        // 2) Avisamos al RecyclerView de que esa posición ya no existe.
        notifyItemRemoved(posicion)
        // 3) Devolvemos la web borrada.
        return webBorrada
    }

    // Añade una web nueva al final de la lista.
    // Devuelve la posición donde ha quedado, para poder hacer scroll hasta ella.
    fun anadir(web: WebSite): Int {
        // 1. la metemos al final
        webs.add(web)
        //    el final = el último índice (tamaño - 1)
        val posicion = webs.size - 1
        // 2. avisamos
        notifyItemInserted(posicion)
        return posicion
    }

}
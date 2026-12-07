package com.example.herrezuelo_lopez_interfaz.Ejercicio2

import androidx.recyclerview.widget.RecyclerView
import com.example.herrezuelo_lopez_interfaz.databinding.ItemWebBinding

// Una tarjeta de la lista.
// Recibe un binding para acceder a los elementos de la tarjeta
// y un objeto WebSite para mostrar sus datos.
class WebViewHolder(private val binding: ItemWebBinding) :
    RecyclerView.ViewHolder(binding.root) {

    // Rellena la tarjeta con los datos de una web
    // web: datos de la web
    // clicarTarjeta: función recibida por parámetro que se ejecutará al pulsar la tarjeta.
    fun bind(web: WebSite, clicarTarjeta: (WebSite) -> Unit) {
        // 1) Rellena la tarjeta con los datos de una web
        binding.tvNombre.text = web.nombre
        binding.tvUrl.text = web.url
        binding.ivFoto.setImageResource(web.foto)

        // 2) Listener para pulsar la tarjeta.
        binding.root.setOnClickListener {
            clicarTarjeta(web)
        }
    }

}
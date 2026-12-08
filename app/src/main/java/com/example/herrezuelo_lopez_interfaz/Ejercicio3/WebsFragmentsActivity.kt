package com.example.herrezuelo_lopez_interfaz.Ejercicio3

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.herrezuelo_lopez_interfaz.Ejercicio2.WebSite
import com.example.herrezuelo_lopez_interfaz.R
import com.example.herrezuelo_lopez_interfaz.databinding.ActivityWebsFragmentsBinding

//EL TABLÓN: contiene los dos fragments y hace de mensajera entre ellos.
// ": ListaWebsFragment.OnWebSeleccionadaListener" = la Activity debe implementar esta interfaz.
class WebsFragmentsActivity : AppCompatActivity(),
    ListaWebsFragment.OnWebSeleccionadaListener {

    private lateinit var binding: ActivityWebsFragmentsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Al cargar este layout, los FragmentContainerView crean solos los dos fragments
        // (gracias a su atributo android:name). No hay que hacer nada más para que aparezcan.
        binding = ActivityWebsFragmentsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    // El fragment de la lista llama a esta función cuando el usuario elige una web.
    // SINCRONIZACIÓN: la Activity recibe la web de la lista y se la pasa al fragment de detalle.
    override fun onWebSeleccionada(web: WebSite) {
        // 1) Buscamos el fragment de detalle por el id de su hueco.
        //    supportFragmentManager es quien gestiona los fragments de esta Activity.
        //    "as DetalleWebFragment": le decimos que es de ese tipo, para poder usar sus funciones.
        val detalle = supportFragmentManager
            .findFragmentById(R.id.contenedorDetalle) as DetalleWebFragment

        // 2) Le pedimos que muestre la web.
        detalle.mostrarWeb(web)
    }
}
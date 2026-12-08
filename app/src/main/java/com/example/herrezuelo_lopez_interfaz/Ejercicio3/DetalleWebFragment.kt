package com.example.herrezuelo_lopez_interfaz.Ejercicio3

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.herrezuelo_lopez_interfaz.Ejercicio2.WebSite
import com.example.herrezuelo_lopez_interfaz.R
import com.example.herrezuelo_lopez_interfaz.databinding.FragmentDetalleWebBinding

// FRAGMENT 2: muestra TODOS los datos de una web (nombre, enlace, descripción, contacto y foto).
// Fragment(R.layout.fragment_detalle_web): le decimos qué layout usar y el fragment lo infla solo.
class DetalleWebFragment : Fragment(R.layout.fragment_detalle_web) {

    // Binding del fragment
    private var _binding: FragmentDetalleWebBinding? = null
    private val binding get() = _binding!!

    // Se llama cuando la vista del fragment ya existe: la conectamos y mostramos el estado inicial.
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1) Conectamos el binding con la vista (ya inflada por el constructor).
        _binding = FragmentDetalleWebBinding.bind(view)

        // 2) Al principio no hay ninguna web elegida.
        mostrarSinSeleccion()
    }

    // Función que llama la Activity cuando el usuario elige una web en la lista.
    fun mostrarWeb(web: WebSite) {
        // Ocultamos el mensaje "Selecciona una web…" y mostramos el bloque de datos.
        binding.tvSinSeleccion.visibility = View.GONE
        binding.layoutContenido.visibility = View.VISIBLE

        // Rellenamos los datos.
        binding.ivDetalleFoto.setImageResource(web.foto)
        binding.tvDetalleNombre.text = web.nombre
        binding.tvDetalleUrl.text = web.url
        binding.tvDetalleDescripcion.text = web.descripcion
        binding.tvDetalleContacto.text = web.contacto
    }

    // Estado inicial: aún no se ha elegido ninguna web.
    private fun mostrarSinSeleccion() {
        binding.tvSinSeleccion.visibility = View.VISIBLE
        binding.layoutContenido.visibility = View.GONE
    }

    // La vista del fragment se destruye: liberamos el binding.
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
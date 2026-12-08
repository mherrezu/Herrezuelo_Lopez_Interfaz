package com.example.herrezuelo_lopez_interfaz.Ejercicio3

import android.content.Context
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.herrezuelo_lopez_interfaz.Ejercicio2.DatosWebs
import com.example.herrezuelo_lopez_interfaz.Ejercicio2.WebSite
import com.example.herrezuelo_lopez_interfaz.R
import com.example.herrezuelo_lopez_interfaz.databinding.FragmentListaWebsBinding

//FRAGMENT 1: lista con los nombres de las webs.
// Cuando el usuario elige una, avisa a la Activity que lo contiene.
class ListaWebsFragment : Fragment(R.layout.fragment_lista_webs) {

    // CONTRATO: la Activity debe implementar esta interfaz.
    interface OnWebSeleccionadaListener {
        fun onWebSeleccionada(web: WebSite)
    }

    // Quién recibe los avisos (la Activity). Null mientras el fragment no está unido a ella.
    private var listener: OnWebSeleccionadaListener? = null

    // Binding del fragment.
    private var _binding: FragmentListaWebsBinding? = null
    private val binding get() = _binding!!

    // onAttach: el fragment se une a la Activity.
    // Se comprueba que la Activity implementa la interfaz.
    override fun onAttach(context: Context) {
        super.onAttach(context)
        // "as?" intenta convertir la Activity al tipo de la interfaz. Si falla, devuelve null
        listener = context as? OnWebSeleccionadaListener
            ?: throw ClassCastException("$context debe implementar OnWebSeleccionadaListener")
    }

    // La vista ya existe: conectamos el binding y montamos la lista
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentListaWebsBinding.bind(view)

        // requireContext() = el contexto del fragment (en una Activity equivale a "this").
        binding.rvNombres.layoutManager = LinearLayoutManager(requireContext())

        // Al adaptador le pasamos la lista y la instrucción (lambda) que se ejecuta al pulsar.
        binding.rvNombres.adapter = NombreWebAdapter(DatosWebs.webs) { web ->
            listener?.onWebSeleccionada(web)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    // onDetach: el fragment se ha desvinculado de la Activity.
    override fun onDetach() {
        super.onDetach()
        listener = null
    }
}
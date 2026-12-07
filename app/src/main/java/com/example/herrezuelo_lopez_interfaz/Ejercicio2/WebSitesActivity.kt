package com.example.herrezuelo_lopez_interfaz.Ejercicio2

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.herrezuelo_lopez_interfaz.R
import com.example.herrezuelo_lopez_interfaz.databinding.ActivitySitiosWebBinding
import com.example.herrezuelo_lopez_interfaz.databinding.DialogCrearWebBinding
import com.google.android.material.snackbar.Snackbar

// ACTIVITY: monta la pantalla y conecta todas las piezas del RecyclerView.
// DatosWebs (archivador) > WebAdapter (operaria) > RecyclerView (expositor)

class WebSitesActivity : AppCompatActivity() {

    // El plano de la pantalla (activity_web_sites.xml): cabecera, rvWebs y fabAnadir.
    private lateinit var binding: ActivitySitiosWebBinding

    // Variable que conecta el adaptador con el RecyclerView.
    private lateinit var adapter: WebAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // 1. Creamos la pantalla a partir del XML y la mostramos.
        binding = ActivitySitiosWebBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 2. Padding para que nada quede debajo de la barra de estado o de navegación.
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 3. Montamos la lista.
        configurarRecyclerView()

        // 4. Activamos el "deslizar para borrar".
        configurarSwipeParaBorrar()

        // 5. El botón "+" abre el formulario.
        binding.fabAnadir.setOnClickListener {
            mostrarDialogoCrearWeb()
        }
    }

    // Conecta el expositor (RecyclerView) con la operatividad (Adapter).
    private fun configurarRecyclerView() {
        // 1) Creamos el adaptador y le pasamos la lista de webs.
        adapter = WebAdapter(DatosWebs.webs, {
            web -> mostrarDetalles(web)
        })

        // b) Le decimos al RecyclerView cómo mostrará las tarjetas: en vertical (LinearLayout).
        binding.rvWebs.layoutManager = LinearLayoutManager(this)

        // c) Le decimos al RecyclerView cuál es el adaptador.
        binding.rvWebs.adapter = adapter
    }

    // Función que muestra un AlertDialog con los detalles de una web.
    private fun mostrarDetalles(web: WebSite) {
        val mensaje = "· Descripción: ${web.descripcion}\n" + "· Contacto: ${web.contacto}"

        // Creamos el AlertDialog y setteamos su contenido.
        AlertDialog.Builder(this)
            .setTitle(web.nombre)
            .setMessage(mensaje)
            // .setNegativeButton("Cerrar", null) se encarga de cerrar el AlertDialog al pulsar "Cerrar".
            .setNegativeButton("Cerrar", null)
            .show()
    }


    // DESLIZAR: Activa el borrado al deslizar una tarjeta hacia la DERECHA.
    // ItemTouchHelper es una clase de Android que detecta gestos sobre las tarjetas
    // de un RecyclerView (arrastrar y deslizar). Necesita un "callback": un objeto
    // con las instrucciones de qué hacer cuando ocurre el gesto.
    private fun configurarSwipeParaBorrar() {

        // El callback se crea como objeto anónimo ("object:").
        // SimpleCallback recibe dos cosas:
        //   1º) direcciones para ARRASTRAR (reordenar): 0 = ninguna.
        //   2º) direcciones para DESLIZAR: solo RIGHT (derecha), como pide el enunciado.
        val callback = object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.RIGHT) {

            // Se llama al ARRASTRAR una tarjeta para moverla.
            // Si no lo usamos, devolvemos false = "no se ha movido nada".
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean = false

            // Se llama cuando el usuario desliza una tarjeta hasta el final.
            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                // 1) Vemos en qué posición está la tarjeta deslizada
                val posicion = viewHolder.bindingAdapterPosition

                // Por seguridad: si no tiene una posición válida, no hacemos nada.
                if (posicion == RecyclerView.NO_POSITION) return

                // 2) Le pedimos al adaptador que la borre (y que avise al RecyclerView).
                //    Nos devuelve la web borrada, para mostrar su nombre en el aviso.
                val webBorrada = adapter.eliminar(posicion)

                // 3) Aviso breve en la parte de abajo
                mostrarSnackbar(getString(R.string.web_eliminada, webBorrada.nombre))
            }
        }

        // Creamos el ItemTouchHelper con nuestras instrucciones y lo "enganchamos" a la lista.
        ItemTouchHelper(callback).attachToRecyclerView(binding.rvWebs)
    }


    // CREAR WEB (BOTÓT +)
    // Muestra un diálogo con el formulario (dialog_crear_web.xml) para añadir una web.
    private fun mostrarDialogoCrearWeb() {
        // 1) Inflamos el formulario con su binding.
        val dialogBinding = DialogCrearWebBinding.inflate(layoutInflater)

        // 2) Creamos el diálogo y le metemos el formulario con setView().
        //   Importante: al botón "Añadir" le pasamos null. Si pusiéramos aquí su acción,
        //    el diálogo se cerraría siempre al pulsarlo, aunque faltaran datos.
        val dialogo = AlertDialog.Builder(this)
            .setTitle(R.string.web_nueva_titulo)
            .setView(dialogBinding.root)
            .setPositiveButton(R.string.web_nueva_anadir, null)
            .setNegativeButton(R.string.web_nueva_cancelar, null)
            .create()

        // 3) Cuando el diálogo ya está en pantalla, cogemos su botón "Añadir"
        //    y le asociamos la acción de añadir una web con el método leerFormulario() y anadirWeb().
        dialogo.setOnShowListener {
            dialogo.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                val webNueva = leerFormulario(dialogBinding)
                // Si webNueva es correcto, lo añadimos.
                if (webNueva != null) {
                    anadirWeb(webNueva)
                    dialogo.dismiss()
                }
                // Si webNueva es null, NO cerramos: se ven los errores en los campos.
            }
        }

        // 4) Mostramos el diálogo.
        dialogo.show()
    }

    // Lee y valida el formulario.
    // Devuelve la WebSite nueva, o null si falta algún dato obligatorio
    private fun leerFormulario(form: DialogCrearWebBinding): WebSite? {
        val nombre = form.etNombre.text.toString().trim()
        var url = form.etUrl.text.toString().trim()
        val descripcion = form.etDescripcion.text.toString().trim()
        val contacto = form.etContacto.text.toString().trim()

        // Validación: nombre y enlace son obligatorios.
        var correcto = true
        if (nombre.isEmpty()) {
            form.etNombre.error = getString(R.string.web_error_obligatorio)
            correcto = false
        }
        if (url.isEmpty()) {
            form.etUrl.error = getString(R.string.web_error_obligatorio)
            correcto = false
        }
        if (!correcto) return null

        // Si escribieron "kotlinlang.org" sin "https://", se lo añadimos.
        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            url = "https://$url"
        }

        // Creamos la web. Los campos opcionales vacíos llevan un texto por defecto.
        // ifEmpty { ... }: si el texto está vacío, usa lo que hay entre llaves.
        return WebSite(
            nombre = nombre,
            url = url,
            descripcion = descripcion.ifEmpty { getString(R.string.web_descripcion_defecto) },
            contacto = contacto.ifEmpty { getString(R.string.web_contacto_defecto) },
            foto = R.drawable.logo_web_defecto
        )
    }

    // Añade la web a la lista, hace scroll hasta ella y avisa con un Snackbar.
    private fun anadirWeb(web: WebSite) {
        // 1) Le decimos al adaptador que añada la web.
        val posicion = adapter.anadir(web)
        // 2) Hacemos scroll hasta ella.
        binding.rvWebs.smoothScrollToPosition(posicion)
        // 3) Aviso breve en la parte de abajo
        mostrarSnackbar(getString(R.string.web_anadida, web.nombre))
    }

    // =====================================================================
    // AUXILIAR
    // =====================================================================

    // Muestra un Snackbar con el texto recibido.
    private fun mostrarSnackbar(texto: String) {
        Snackbar.make(binding.root, texto, Snackbar.LENGTH_SHORT)
            .setAnchorView(binding.fabAnadir)
            .show()
    }
}
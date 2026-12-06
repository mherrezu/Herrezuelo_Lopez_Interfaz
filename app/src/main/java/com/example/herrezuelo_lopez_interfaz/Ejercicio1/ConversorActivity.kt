package com.example.herrezuelo_lopez_interfaz.Ejercicio1

import android.os.Bundle
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged
import com.example.herrezuelo_lopez_interfaz.R
import com.example.herrezuelo_lopez_interfaz.databinding.ActivityConversorBinding

// Enum para saber en qué dirección está el cambio
enum class Direccion {
    DOLARES_A_EUROS,
    EUROS_A_DOLLARES
}

class ConversorActivity : AppCompatActivity() {
    private lateinit var binding: ActivityConversorBinding
    private var estaActualizando = false // 'Flag' para evitar bucles infinitos

    private var direccionCambio = Direccion.DOLARES_A_EUROS // Dirección del cambio por defecto (dolar a euro)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityConversorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        // LISTENERS para ejecutar convertir() cuando cambie el texto de los campos.
        // 1) Si se escribe en el campo Dólares
        binding.etDolares.doAfterTextChanged {
            // Si estamos actualizando, no hacemos nada. Salimos de la función.
            if (estaActualizando) return@doAfterTextChanged
            
            // Si no, ejecutamos convertir().
            direccionCambio = Direccion.DOLARES_A_EUROS
            convertir(direccionCambio)
        }

        // 2) Si se escribe en el campo Euros
        binding.etEuros.doAfterTextChanged {
            // Si estamos actualizando, no hacemos nada. Salimos de la función.
            if (estaActualizando) return@doAfterTextChanged

            // Si no, ejecutamos convertir().
            direccionCambio = Direccion.EUROS_A_DOLLARES
            convertir(direccionCambio)
        }

        // 3) Si se escribe en el campo Cambio
        binding.etCambio.doAfterTextChanged {
            convertir(direccionCambio)
        }

    }

    /**
     * Convierte en el sentido indicado. El tipo de cambio es: 1 € = X $
     *
     * En modo automático la validación es "silenciosa" con la cantidad:
     * mientras se escribe es normal tener el campo vacío o a medias ("1." o "-"),
     * así que no mostramos errores, solo vaciamos el resultado.
     */
    private fun convertir(direccion: Direccion) {

        // 1. Vemos en qué dirección está el cambio.
        val dolaresAEuros = direccion == Direccion.DOLARES_A_EUROS

        // 2. Vemos el campo del que leer y el del que escribir.
        val campoOrigen = if (dolaresAEuros) binding.etDolares else binding.etEuros
        val campoDestino = if (dolaresAEuros) binding.etEuros else binding.etDolares

        // 3. Leemos los textos y cambiamos la coma por punto.
        val cantidadEnTxt = campoOrigen.text.toString().replace(',', '.')
        val cambioMonedaTxt = binding.etCambio.text.toString().replace(',', '.')

        // 4. Cantidad: si está vacía o no es un número todavía, vaciamos el resultado
        // y salimos, SIN mostrar error (el usuario está escribiendo).
        val cantidad = cantidadEnTxt.toDoubleOrNull()
        if (cantidad == null) {
            escribirCampoSinDispararListener(campoDestino, "")
            return
        }

        // 5. Cambio: si no es válido mostramos error, porque sin él no se puede convertir.
        // No usamos requestFocus(): no queremos mover el cursor mientras escribe.
        val cambio = cambioMonedaTxt.toDoubleOrNull()
        if (cambio == null || cambio <= 0) {
            binding.etCambio.error = getString(R.string.conv_error_cambio)
            escribirCampoSinDispararListener(campoDestino, "")
            return
        }

        // 6. Datos correctos: quitamos el error del cambio si lo había.
        binding.etCambio.error = null

        // 7. Cálculo. Con 1 € = X $:
        //    - de dólares a euros → dividimos
        //    - de euros a dólares → multiplicamos
        val resultado = if (dolaresAEuros) cantidad / cambio else cantidad * cambio

        // 8. Formato con 2 decimales y punto decimal.
        val resultadoFormateado = String.format("%.2f", resultado)

        // 9. Escribimos el resultado en el otro campo sin disparar su listener.
        escribirCampoSinDispararListener(campoDestino, resultadoFormateado)
    }

    /**
     * Escribe un texto en un campo activando la bandera "estaActualizando",
     * para que el listener de ese campo sepa que el cambio viene del código
     * y no vuelva a convertir (eso provocaría un bucle infinito).
     */
    private fun escribirCampoSinDispararListener(campo: EditText, texto: String) {
        // 1. Activamos la bandera.
        estaActualizando = true
        // 2. Escribimos el texto. Lo cual desencadenará el listener y llamará a convertir().
        campo.setText(texto)
        // 3. Desactivamos la bandera. El usuario puede seguir escribiendo.
        estaActualizando = false
    }
}
package com.example.herrezuelo_lopez_interfaz.Ejercicio1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.herrezuelo_lopez_interfaz.R
import com.example.herrezuelo_lopez_interfaz.databinding.ActivityConversorBinding

class ConversorActivity : AppCompatActivity() {

    private lateinit var binding: ActivityConversorBinding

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

        binding.btnConvertir.setOnClickListener {
            convertir()
        }
    }

    /**
     * Convierte entre dólares y euros según el RadioButton marcado.
     * El tipo de cambio se interpreta como: 1 € = X $
     */
    private fun convertir() {

        // 1. Comprobamos qué RadioButton está marcado.
        val dolaresAEuros = binding.rbDolaresAEuros.isChecked

        // 2. Guardamos los CAMPOS (EditText), no solo sus textos,
        //    para saber dónde poner el error y dónde escribir el resultado.
        val campoOrigen = if (dolaresAEuros) binding.etDolares else binding.etEuros
        val campoDestino = if (dolaresAEuros) binding.etEuros else binding.etDolares

        // 3. Leemos los textos y cambiamos la coma por punto.
        val cantidadTexto = campoOrigen.text.toString().replace(',', '.')
        val cambioTexto = binding.etCambio.text.toString().replace(',', '.')

        // 4. Validamos distinguiendo "vacío" de "no es un número",
        //    y ponemos el error en el campo de origen real.
        if (cantidadTexto.isBlank()) {
            campoOrigen.error = getString(R.string.conv_error_vacio)
            return
        }
        val cantidad = cantidadTexto.toDoubleOrNull()
        if (cantidad == null) {
            campoOrigen.error = getString(R.string.conv_error_numero)
            return
        }

        val cambio = cambioTexto.toDoubleOrNull()
        if (cambio == null || cambio <= 0) {
            binding.etCambio.error = getString(R.string.conv_error_cambio)
            return
        }

        // Si los datos son correctos, quitamos los errores que hubiera
        binding.etDolares.error = null
        binding.etEuros.error = null
        binding.etCambio.error = null

        // 5. El cálculo. Con 1 € = X $:
        //    - de dólares a euros, dividimos
        //    - de euros a dólares, multiplicamos
        val resultado = if (dolaresAEuros) cantidad / cambio else cantidad * cambio

        // 6. Formateo para que el decimal sea un punto
        val resultadoFormateado = String.format("%.2f", resultado)

        // 7. Escribimos en el campo de destino, no en el del cambio
        campoDestino.setText(resultadoFormateado)
    }
}
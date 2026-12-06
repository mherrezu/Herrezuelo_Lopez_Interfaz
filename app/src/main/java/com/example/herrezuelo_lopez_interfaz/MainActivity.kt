package com.example.herrezuelo_lopez_interfaz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.herrezuelo_lopez_interfaz.Ejercicio1.ConversorActivity
import com.example.herrezuelo_lopez_interfaz.Ejercicio2.WebSitesActivity
import com.example.herrezuelo_lopez_interfaz.Ejercicio3.WebsFragmentsActivity
import com.example.herrezuelo_lopez_interfaz.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    // 
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnConversor.setOnClickListener {
            openExercise1()
        }

        binding.btnWebsAndroid.setOnClickListener {
            openExercise2()
        }

        binding.btnWebsFragments.setOnClickListener {
            openExercise3()
        }

    }

    private fun openExercise1() {
        val intent = Intent(this, ConversorActivity::class.java)
        startActivity(intent)
    }

    private fun openExercise2() {
        val intent = Intent(this, WebSitesActivity::class.java)
        startActivity(intent)
    }

    private fun openExercise3() {
        val intent = Intent(this, WebsFragmentsActivity::class.java)
        startActivity(intent)
    }
}
package com.example.appregistroslista.screens

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.appregistroslista.databinding.ActivityMenuBinding

class MenuActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMenuBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonVoltar.setOnClickListener {

            finish()
        }

        binding.buttonCadastrar.setOnClickListener {

            val intent = Intent(
                this,
                CadastrarActivity::class.java
            )

            startActivity(intent)

        }

        binding.buttonListarRegistros.setOnClickListener {

            val intent = Intent(
                this,
                ListaActivity::class.java
            )

            startActivity(intent)

        }

        binding.buttonConsultarApi.setOnClickListener {

            val intent = Intent(
                this,
                ConsultarApiActivity::class.java
            )

            startActivity(intent)

        }

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
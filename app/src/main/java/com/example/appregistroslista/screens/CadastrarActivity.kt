package com.example.appregistroslista.screens

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.appregistroslista.database.AppDatabase
import com.example.appregistroslista.databinding.ActivityCadastrarBinding
import com.example.appregistroslista.repository.RegistroRepository
import com.example.appregistroslista.viewmodel.RegistroViewModel
import com.example.appregistroslista.viewmodel.RegistroViewModelFactory

class CadastrarActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCadastrarBinding
    private lateinit var viewModel: RegistroViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityCadastrarBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val repository = RegistroRepository(AppDatabase.getInstance(this).registroDao())
        viewModel = ViewModelProvider(this, RegistroViewModelFactory(repository))[RegistroViewModel::class.java]

        binding.buttonVoltar.setOnClickListener {
            finish()
        }

        binding.buttonSalvar.setOnClickListener {
            val nome = binding.editTextNome.text.toString().trim()

            if (nome.isEmpty()) {
                binding.editTextNome.error = "Informe o nome"
                return@setOnClickListener
            }

            viewModel.inserir(nome)
            finish()
        }

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
package com.example.appregistroslista.screens

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.appregistroslista.database.AppDatabase
import com.example.appregistroslista.databinding.ActivityEditarDeletarBinding
import com.example.appregistroslista.model.Registro
import com.example.appregistroslista.repository.RegistroRepository
import com.example.appregistroslista.viewmodel.RegistroViewModel
import com.example.appregistroslista.viewmodel.RegistroViewModelFactory
import kotlinx.coroutines.launch

class EditarDeletarActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditarDeletarBinding
    private lateinit var viewModel: RegistroViewModel
    private var registroAtual: Registro? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityEditarDeletarBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val repository = RegistroRepository(AppDatabase.getInstance(this).registroDao())
        viewModel = ViewModelProvider(this, RegistroViewModelFactory(repository))[RegistroViewModel::class.java]

        val id = intent.getIntExtra("registro_id", -1)
        if (id == -1) {
            finish()
            return
        }

        lifecycleScope.launch {
            registroAtual = viewModel.buscarPorId(id)
            registroAtual?.let {
                binding.editTextRegistro.setText(it.nome)
            }
        }

        binding.buttonVoltar.setOnClickListener {
            finish()
        }

        binding.buttonAtualizar.setOnClickListener {
            val novoNome = binding.editTextRegistro.text.toString().trim()

            if (novoNome.isEmpty()) {
                binding.editTextRegistro.error = "Informe o nome"
                return@setOnClickListener
            }

            registroAtual?.let {
                viewModel.atualizar(it.copy(nome = novoNome))
                finish()
            }
        }

        binding.buttonDeletar.setOnClickListener {
            registroAtual?.let {
                viewModel.deletar(it)
                finish()
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
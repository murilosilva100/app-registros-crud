package com.example.appregistroslista.screens

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.appregistroslista.R
import com.example.appregistroslista.database.AppDatabase
import com.example.appregistroslista.databinding.ActivityListaBinding
import com.example.appregistroslista.repository.RegistroRepository
import com.example.appregistroslista.viewmodel.RegistroViewModel
import com.example.appregistroslista.viewmodel.RegistroViewModelFactory

class ListaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityListaBinding
    private lateinit var viewModel: RegistroViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityListaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val repository = RegistroRepository(AppDatabase.getInstance(this).registroDao())
        viewModel = ViewModelProvider(this, RegistroViewModelFactory(repository))[RegistroViewModel::class.java]

        viewModel.registros.observe(this) { lista ->
            val nomes = lista.map { "${it.id} - ${it.nome}" }
            val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, nomes)
            binding.listViewRegistros.adapter = adapter

            binding.listViewRegistros.setOnItemClickListener { _, _, position, _ ->
                val registro = lista[position]
                val intent = Intent(this, EditarDeletarActivity::class.java)
                intent.putExtra("registro_id", registro.id)
                startActivity(intent)
            }
        }

        binding.buttonVoltar.setOnClickListener {
            finish()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
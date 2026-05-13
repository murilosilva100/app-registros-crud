package com.example.appregistroslista.screens

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import coil.load
import com.example.appregistroslista.databinding.ActivityConsultarApiBinding
import com.example.appregistroslista.network.RetrofitClient
import kotlinx.coroutines.launch

class ConsultarApiActivity : AppCompatActivity() {

    private lateinit var binding: ActivityConsultarApiBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityConsultarApiBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonVoltar.setOnClickListener {
            finish()
        }

        binding.buttonAtualizar.setOnClickListener {
            carregarImagemCachorro()
        }

        carregarImagemCachorro()

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun carregarImagemCachorro() {
        binding.progressBar.visibility = View.VISIBLE
        binding.buttonAtualizar.isEnabled = false

        lifecycleScope.launch {
            try {
                val response = RetrofitClient.instance.getRandomDog()
                if (response.status == "success") {
                    binding.imageViewDog.load(response.message) {
                        crossfade(true)
                        listener(
                            onSuccess = { _, _ ->
                                binding.progressBar.visibility = View.GONE
                                binding.buttonAtualizar.isEnabled = true
                            },
                            onError = { _, _ ->
                                binding.progressBar.visibility = View.GONE
                                binding.buttonAtualizar.isEnabled = true
                                Toast.makeText(this@ConsultarApiActivity, "Erro ao carregar imagem", Toast.LENGTH_SHORT).show()
                            }
                        )
                    }
                } else {
                    binding.progressBar.visibility = View.GONE
                    binding.buttonAtualizar.isEnabled = true
                    Toast.makeText(this@ConsultarApiActivity, "Erro na API", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                binding.progressBar.visibility = View.GONE
                binding.buttonAtualizar.isEnabled = true
                Toast.makeText(this@ConsultarApiActivity, "Falha na conexão: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

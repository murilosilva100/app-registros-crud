package com.example.appregistroslista.viewmodel

import androidx.lifecycle.*
import com.example.appregistroslista.model.Registro
import com.example.appregistroslista.repository.RegistroRepository
import kotlinx.coroutines.launch

class RegistroViewModel(private val repository: RegistroRepository) : ViewModel() {

    val registros: LiveData<List<Registro>> = repository.todos

    fun inserir(nome: String) = viewModelScope.launch {
        repository.inserir(Registro(nome = nome))
    }

    fun atualizar(registro: Registro) = viewModelScope.launch {
        repository.atualizar(registro)
    }

    fun deletar(registro: Registro) = viewModelScope.launch {
        repository.deletar(registro)
    }

    suspend fun buscarPorId(id: Int) = repository.buscarPorId(id)
}

class RegistroViewModelFactory(private val repository: RegistroRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(RegistroViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return RegistroViewModel(repository) as T
        }
        throw IllegalArgumentException("Classe ViewModel desconhecida")
    }
}

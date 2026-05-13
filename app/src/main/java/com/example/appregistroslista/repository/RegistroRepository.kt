package com.example.appregistroslista.repository

import androidx.lifecycle.LiveData
import com.example.appregistroslista.database.RegistroDao
import com.example.appregistroslista.model.Registro

class RegistroRepository(private val dao: RegistroDao) {

    val todos: LiveData<List<Registro>> = dao.getAll()

    suspend fun inserir(registro: Registro) = dao.insert(registro)
    suspend fun atualizar(registro: Registro) = dao.update(registro)
    suspend fun deletar(registro: Registro) = dao.delete(registro)
    suspend fun buscarPorId(id: Int) = dao.getById(id)
}
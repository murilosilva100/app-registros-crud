package com.example.appregistroslista.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.appregistroslista.model.Registro

@Dao
interface RegistroDao {

    @Query("SELECT * FROM registros ORDER BY id DESC")
    fun getAll(): LiveData<List<Registro>>

    @Query("SELECT * FROM registros WHERE id = :id")
    suspend fun getById(id: Int): Registro?

    @Insert
    suspend fun insert(registro: Registro)

    @Update
    suspend fun update(registro: Registro)

    @Delete
    suspend fun delete(registro: Registro)
}
package com.example.appregistroslista.database

import android.content.Context
import androidx.room.*
import com.example.appregistroslista.model.Registro

@Database(entities = [Registro::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun registroDao(): RegistroDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "registros_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
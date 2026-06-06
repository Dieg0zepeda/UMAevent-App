package com.example.techeventapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// Subimos la versión a 2 porque ayer le agregamos el "isFavorite"
@Database(entities = [EventEntity::class], version = 2, exportSchema = false)
abstract class TechEventDatabase : RoomDatabase() {

    abstract fun eventDao(): EventDao

    companion object {
        @Volatile
        private var INSTANCE: TechEventDatabase? = null

        fun getDatabase(context: Context): TechEventDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    TechEventDatabase::class.java,
                    "tech_event_database"
                )
                    .fallbackToDestructiveMigration() // Borra y recrea la DB para evitar errores con la nueva columna
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
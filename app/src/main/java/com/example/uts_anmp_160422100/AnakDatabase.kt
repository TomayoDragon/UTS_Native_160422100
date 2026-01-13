package com.example.uts_anmp_160422100 

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.uts_anmp_160422100.dao.AnakDao
import com.example.uts_anmp_160422100.model.Pengukuran
import com.example.uts_anmp_160422100.model.ProfileAnak

@Database(entities = [Pengukuran::class, ProfileAnak::class], version = 1)
abstract class AnakDatabase : RoomDatabase() {
    abstract fun anakDao(): AnakDao

    companion object {
        @Volatile
        private var INSTANCE: AnakDatabase? = null

        fun getDatabase(context: Context): AnakDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AnakDatabase::class.java,
                    "anak_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
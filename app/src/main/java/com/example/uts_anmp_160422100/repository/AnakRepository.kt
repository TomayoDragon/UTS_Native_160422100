package com.example.uts_anmp_160422100.repository

import android.content.Context
import com.example.uts_anmp_160422100.AnakDatabase
import com.example.uts_anmp_160422100.model.Pengukuran
import com.example.uts_anmp_160422100.model.ProfileAnak

class AnakRepository(context: Context) {
    private val db = AnakDatabase.getDatabase(context)
    private val anakDao = db.anakDao()

    fun getAllPengukuran(): List<Pengukuran> {
        return anakDao.getAllPengukuran()
    }

    fun insertPengukuran(pengukuran: Pengukuran) {
        anakDao.insertPengukuran(pengukuran)
    }

    fun getProfile(): ProfileAnak? {
        return anakDao.getProfile()
    }

    fun updateProfile(profile: ProfileAnak) {
        anakDao.updateProfile(profile)
    }
}
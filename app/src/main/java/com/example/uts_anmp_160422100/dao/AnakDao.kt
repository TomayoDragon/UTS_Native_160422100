package com.example.uts_anmp_160422100.dao

import androidx.room.*
import com.example.uts_anmp_160422100.model.Pengukuran
import com.example.uts_anmp_160422100.model.ProfileAnak

@Dao
interface AnakDao {
    @Insert
    fun insertPengukuran(pengukuran: Pengukuran)

    @Query("SELECT * FROM pengukuran")
    fun getAllPengukuran(): List<Pengukuran>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun updateProfile(profile: ProfileAnak)

    @Query("SELECT * FROM profile_anak WHERE id = 1")
    fun getProfile(): ProfileAnak?
}
package com.example.uts_anmp_160422100.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pengukuran")
data class Pengukuran(
    val berat: Double,
    val tinggi: Double,
    val usia: Int
) {
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0
}
package com.example.uts_anmp_160422100.model

import androidx.room.Entity
import androidx.room.PrimaryKey

// WAJIB: Anotasi @Entity agar Room tahu ini adalah tabel
@Entity(tableName = "profile_anak")
data class ProfileAnak(
    var nama: String,
    var tanggalLahir: String,
    var jenisKelamin: Int // 0: Laki-laki, 1: Perempuan
) {
    // WAJIB: PrimaryKey sebagai ID unik
    @PrimaryKey
    var id: Int = 1 // Tetap 1 agar hanya ada satu record (update saja)
}
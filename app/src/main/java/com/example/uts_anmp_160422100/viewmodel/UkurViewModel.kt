package com.example.uts_anmp_160422100

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import com.example.uts_anmp_160422100.model.Pengukuran
import com.example.uts_anmp_160422100.repository.AnakRepository
import kotlin.concurrent.thread

class UkurViewModel(application: Application) : AndroidViewModel(application) {
    val berat = MutableLiveData<String>()
    val tinggi = MutableLiveData<String>()
    val usia = MutableLiveData<String>()

    private val repository = AnakRepository(application)

    fun tambahData() {
        thread {
            val b = berat.value?.toDoubleOrNull() ?: 0.0
            val t = tinggi.value?.toDoubleOrNull() ?: 0.0
            val u = usia.value?.toIntOrNull() ?: 0

            val dataBaru = Pengukuran(b, t, u)
            repository.insertPengukuran(dataBaru)

            berat.postValue("")
            tinggi.postValue("")
            usia.postValue("")
        }
    }
}
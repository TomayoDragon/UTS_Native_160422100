package com.example.uts_anmp_160422100

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import com.example.uts_anmp_160422100.model.ProfileAnak
import com.example.uts_anmp_160422100.repository.AnakRepository
import kotlin.concurrent.thread

class ProfileViewModel(application: Application) : AndroidViewModel(application) {
    val nama = MutableLiveData<String>()
    val tanggalLahir = MutableLiveData<String>()
    val jenisKelamin = MutableLiveData<Int>()

    private val repository = AnakRepository(application)

    fun fetch() {
        thread {
            val p = repository.getProfile()
            p?.let {
                nama.postValue(it.nama)
                tanggalLahir.postValue(it.tanggalLahir)
                jenisKelamin.postValue(it.jenisKelamin)
            }
        }
    }

    fun simpanProfil() {
        thread {
            val p = ProfileAnak(
                nama.value ?: "",
                tanggalLahir.value ?: "",
                jenisKelamin.value ?: 0
            )
            p.id = 1
            repository.updateProfile(p)
        }
    }
}
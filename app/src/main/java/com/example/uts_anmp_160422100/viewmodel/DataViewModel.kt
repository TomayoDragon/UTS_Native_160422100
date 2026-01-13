package com.example.uts_anmp_160422100

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import com.example.uts_anmp_160422100.model.Pengukuran
import com.example.uts_anmp_160422100.repository.AnakRepository
import kotlin.concurrent.thread

class DataViewModel(application: Application) : AndroidViewModel(application) {
    val pengukuranLD = MutableLiveData<List<Pengukuran>>()

    private val repository = AnakRepository(application)

    fun refresh() {
        thread {
            val list = repository.getAllPengukuran()
            pengukuranLD.postValue(list)
        }
    }
}
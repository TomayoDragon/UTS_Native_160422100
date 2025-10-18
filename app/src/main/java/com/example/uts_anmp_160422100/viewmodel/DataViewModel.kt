package com.example.uts_anmp_160422100.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.example.uts_anmp_160422100.model.Pengukuran
import com.example.uts_anmp_160422100.util.FileHelper

class DataViewModel(application: Application) : AndroidViewModel(application) {

    val dataListLD = MutableLiveData<ArrayList<Pengukuran>>()
    val loadingErrorLD = MutableLiveData<Boolean>()

    fun loadData() {
        val fileHelper = FileHelper(getApplication())
        loadingErrorLD.value = false
        val jsonString = fileHelper.readFromFile()
        if (jsonString.isBlank()) {
            dataListLD.value = arrayListOf()
            loadingErrorLD.value = true
            return
        }
        try {
            val sType = object : TypeToken<ArrayList<Pengukuran>>() {}.type
            val result: ArrayList<Pengukuran> = Gson().fromJson(jsonString, sType) ?: arrayListOf()
            dataListLD.value = result

        } catch (e: Exception) {
            e.printStackTrace()
            dataListLD.value = arrayListOf()
            loadingErrorLD.value = true
        }
    }
}
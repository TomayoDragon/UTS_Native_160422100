package com.example.uts_anmp_160422100.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.example.uts_anmp_160422100.model.Pengukuran
import com.example.uts_anmp_160422100.util.FileHelper

class UkurViewModel(application: Application) : AndroidViewModel(application) {

    fun tambahData(age: Int, height: Int, weight: Int) {
        val newPengukuran = Pengukuran(age, height, weight)
        val fileHelper = FileHelper(getApplication())

        val jsonString = fileHelper.readFromFile()

        val sType = object : TypeToken<ArrayList<Pengukuran>>() {}.type

        val existingList: ArrayList<Pengukuran> = try {
            Gson().fromJson(jsonString, sType) ?: ArrayList()
        } catch (e: Exception) {
            ArrayList()
        }

        existingList.add(newPengukuran)

        val updatedJsonString = Gson().toJson(existingList)

        fileHelper.writeToFile(updatedJsonString)
    }
}
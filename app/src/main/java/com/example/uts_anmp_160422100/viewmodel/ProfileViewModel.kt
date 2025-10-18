package com.example.uts_anmp_160422100.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import android.content.Context
import com.example.uts_anmp_160422100.model.ProfileAnak

class ProfileViewModel(application: Application) : AndroidViewModel(application) {
    val profileLD = MutableLiveData<ProfileAnak>()
    private val PREFS_NAME = "ProfileAnakPrefs"
    private val KEY_NAME = "nama"
    private val KEY_BIRTHDATE = "tanggalLahir"
    private val KEY_GENDER = "jenisKelamin"

    fun loadProfile() {
        val prefs = getApplication<Application>().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val name = prefs.getString(KEY_NAME, "") ?: ""
        val birthDate = prefs.getString(KEY_BIRTHDATE, "") ?: ""
        val gender = prefs.getString(KEY_GENDER, "") ?: ""

        profileLD.value = ProfileAnak(name, birthDate, gender)
    }

    fun saveProfile(name: String, birthDate: String, gender: String) {
        val prefs = getApplication<Application>().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

        prefs.edit().apply {
            putString(KEY_NAME, name)
            putString(KEY_BIRTHDATE, birthDate)
            putString(KEY_GENDER, gender)
            apply() // Terapkan perubahan
        }

        profileLD.value = ProfileAnak(name, birthDate, gender)
    }
}
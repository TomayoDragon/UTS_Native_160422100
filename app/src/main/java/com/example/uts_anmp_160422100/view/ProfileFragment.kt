package com.example.uts_anmp_160422100.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
// ✅ Perbaikan: Mengganti FragmentProfilBinding menjadi FragmentProfileBinding
import com.example.uts_anmp_160422100.databinding.FragmentProfileBinding
import com.example.uts_anmp_160422100.R
// ✅ Import ViewModelProvider untuk inisialisasi ViewModel
import androidx.lifecycle.ViewModelProvider
// ✅ Import ProfileViewModel (asumsi Anda sudah membuat class ini)
import com.example.uts_anmp_160422100.viewmodel.ProfileViewModel

class ProfileFragment : Fragment() {
    private lateinit var binding: FragmentProfileBinding
    private lateinit var viewModel: ProfileViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this).get(ProfileViewModel::class.java)
        viewModel.loadProfile()

        viewModel.profileLD.observe(viewLifecycleOwner) { profile ->
            binding.txtName.setText(profile.name)
            binding.txtBirthDate.setText(profile.birthDate)

            if (profile.gender == "Laki-laki") {
                binding.radioMale.isChecked = true
            } else if (profile.gender == "Perempuan") {
                binding.radioFemale.isChecked = true
            }
        }

        binding.btnSaveProfile.setOnClickListener {
            val name = binding.txtName.text.toString()
            val birthDate = binding.txtBirthDate.text.toString()
            val selectedGenderId = binding.radioGroupGender.checkedRadioButtonId

            val gender = when (selectedGenderId) {
                R.id.radioMale -> "Laki-laki"
                R.id.radioFemale -> "Perempuan"
                else -> ""
            }

            if (name.isNotBlank() && birthDate.isNotBlank() && gender.isNotBlank()) {
                viewModel.saveProfile(name, birthDate, gender)
                Toast.makeText(context, "Profil berhasil disimpan!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(context, "Lengkapi data profil.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
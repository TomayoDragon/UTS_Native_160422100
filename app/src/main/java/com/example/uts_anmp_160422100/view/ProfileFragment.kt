package com.example.uts_anmp_160422100

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.example.uts_anmp_160422100.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {
    private lateinit var viewModel: ProfileViewModel
    private lateinit var binding: FragmentProfileBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inisialisasi Data Binding untuk menghubungkan layout dengan ViewModel
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_profile, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this).get(ProfileViewModel::class.java)

        // Menghubungkan variabel 'viewModel' yang ada di XML dengan ProfileViewModel
        binding.viewModel = viewModel
        binding.lifecycleOwner = viewLifecycleOwner

        // Logika untuk RadioGroup Jenis Kelamin sesuai ketentuan proyek [cite: 22]
        binding.radioGroup.setOnCheckedChangeListener { _, checkedId ->
            viewModel.jenisKelamin.value = if (checkedId == R.id.radioLaki) 0 else 1
        }

        // Observasi untuk mengupdate pilihan RadioButton saat data dimuat dari Room
        viewModel.jenisKelamin.observe(viewLifecycleOwner) { gender ->
            if (gender == 0) binding.radioLaki.isChecked = true
            else if (gender == 1) binding.radioPerempuan.isChecked = true
        }

        viewModel.fetch() // Load data profile tunggal dari database [cite: 26]
    }
}
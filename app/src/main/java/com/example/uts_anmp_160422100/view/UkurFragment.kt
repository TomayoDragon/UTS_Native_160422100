package com.example.uts_anmp_160422100

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.example.uts_anmp_160422100.databinding.FragmentUkurBinding

class UkurFragment : Fragment() {
    private lateinit var viewModel: UkurViewModel
    private lateinit var binding: FragmentUkurBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inisialisasi Data Binding sesuai aturan Week 10
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_ukur, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Memanggil ViewModel menggunakan ViewModelProvider sesuai standar MVVM
        viewModel = ViewModelProvider(this).get(UkurViewModel::class.java)

        // Menghubungkan variabel 'viewModel' di XML dengan ViewModel ini
        binding.viewModel = viewModel

        // Menetapkan lifecycleOwner agar LiveData bisa mengupdate UI secara otomatis
        binding.lifecycleOwner = viewLifecycleOwner
    }
}
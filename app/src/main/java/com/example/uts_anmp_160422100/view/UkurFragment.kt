package com.example.uts_anmp_160422100.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.example.uts_anmp_160422100.R
import com.example.uts_anmp_160422100.databinding.FragmentUkurBinding
import com.example.uts_anmp_160422100.viewmodel.UkurViewModel

class UkurFragment : Fragment() {
    private lateinit var binding: FragmentUkurBinding
    private lateinit var viewModel: UkurViewModel

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Inisialisasi ViewModelProvider
        viewModel = ViewModelProvider(this).get(UkurViewModel::class.java)

        binding.btnTambahData.setOnClickListener {
            // Ambil data dari input field
            val age = binding.txtAge.text.toString().toIntOrNull() ?: 0
            val height = binding.txtHeight.text.toString().toIntOrNull() ?: 0
            val weight = binding.txtWeight.text.toString().toIntOrNull() ?: 0

            if (age > 0 && height > 0 && weight > 0) {
                viewModel.tambahData(age, height, weight)
                // Opsional: Tampilkan Toast bahwa data berhasil disimpan
                Toast.makeText(context, "Data pengukuran berhasil ditambahkan!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(context, "Pastikan semua data terisi dengan angka yang valid.", Toast.LENGTH_SHORT).show()
            }
        }
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentUkurBinding.inflate(inflater, container, false)
        return binding.root
    }

}
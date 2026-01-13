package com.example.uts_anmp_160422100

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.uts_anmp_160422100.databinding.FragmentDataBinding

class DataFragment : Fragment() {
    private lateinit var viewModel: DataViewModel
    private val adapter = DataListAdapter(arrayListOf())
    private lateinit var binding: FragmentDataBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Harus menggunakan DataBindingUtil karena fragment_data.xml memiliki tag <layout>
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_data, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this).get(DataViewModel::class.java)
        viewModel.refresh() // Memanggil data dari Room

        // ID di fragment_data.xml adalah recView, bukan recyclerView
        binding.recView.layoutManager = LinearLayoutManager(context)
        binding.recView.adapter = adapter

        observeViewModel()
    }

    private fun observeViewModel() {
        // Mengamati data dari LiveData di ViewModel
        viewModel.pengukuranLD.observe(viewLifecycleOwner) { list ->
            adapter.updateList(list)
        }
    }
}
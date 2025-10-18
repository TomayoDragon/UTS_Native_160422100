package com.example.uts_anmp_160422100.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.uts_anmp_160422100.databinding.FragmentDataBinding
import com.example.uts_anmp_160422100.viewmodel.DataViewModel

class DataFragment : Fragment() {
    private lateinit var binding: FragmentDataBinding
    private lateinit var viewModel: DataViewModel

    private val dataAdapter = DataListAdapter(arrayListOf())

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentDataBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this).get(DataViewModel::class.java)

        binding.recViewData.layoutManager = LinearLayoutManager(context)
        binding.recViewData.adapter = dataAdapter

        viewModel.loadData()

        observeViewModel()
    }

    private fun observeViewModel() {
        viewModel.dataListLD.observe(viewLifecycleOwner) { dataList ->
            dataAdapter.updateDataList(dataList)

            binding.recViewData.visibility = View.VISIBLE
        }

        viewModel.loadingErrorLD.observe(viewLifecycleOwner) { isError ->
            if (isError) {
            }
        }
    }
}
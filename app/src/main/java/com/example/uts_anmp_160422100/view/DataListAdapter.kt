package com.example.uts_anmp_160422100.view

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.uts_anmp_160422100.databinding.DataListItemBinding
import com.example.uts_anmp_160422100.model.Pengukuran

class DataListAdapter(val dataList: ArrayList<Pengukuran>)
    : RecyclerView.Adapter<DataListAdapter.DataViewHolder>() {
    class DataViewHolder(var binding: DataListItemBinding)
        : RecyclerView.ViewHolder(binding.root)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DataViewHolder {
        val binding = DataListItemBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return DataViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DataViewHolder, position: Int) {
        val currentData = dataList[position]
        holder.binding.txtAgeItem.text = currentData.age.toString()
        holder.binding.txtHeightItem.text = currentData.height.toString()
        holder.binding.txtWeightItem.text = currentData.weight.toString()
    }

    override fun getItemCount(): Int {
        return dataList.size
    }

    fun updateDataList(newDataList: ArrayList<Pengukuran>) {
        dataList.clear()
        dataList.addAll(newDataList)
        notifyDataSetChanged()
    }
}
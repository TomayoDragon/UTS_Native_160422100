package com.example.uts_anmp_160422100

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.uts_anmp_160422100.databinding.DataListItemBinding
import com.example.uts_anmp_160422100.model.Pengukuran

class DataListAdapter(val pengukuranList: ArrayList<Pengukuran>)
    : RecyclerView.Adapter<DataListAdapter.DataViewHolder>() {

    class DataViewHolder(var binding: DataListItemBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DataViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        // Menggunakan DataBindingUtil sesuai materi Week 11
        val binding = DataBindingUtil.inflate<DataListItemBinding>(
            inflater, R.layout.data_list_item, parent, false
        )
        return DataViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DataViewHolder, position: Int) {
        // Menghubungkan data pengukuran ke layout variable
        holder.binding.pengukuran = pengukuranList[position]
    }

    override fun getItemCount() = pengukuranList.size

    fun updateList(newList: List<Pengukuran>) {
        pengukuranList.clear()
        pengukuranList.addAll(newList)
        notifyDataSetChanged()
    }
}
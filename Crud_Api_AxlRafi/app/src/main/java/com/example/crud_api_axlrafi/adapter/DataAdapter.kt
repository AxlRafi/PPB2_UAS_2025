package com.example.crud_api_axlrafi.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.crud_api_axlrafi.databinding.ItemDataBinding
import com.example.crud_api_axlrafi.model.DataItem

class DataAdapter(
    private val data: List<DataItem>?,
    private val click: onClickItem
) : RecyclerView.Adapter<DataAdapter.MyHolder>() {

    inner class MyHolder(val binding: ItemDataBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun onBind(item: DataItem?) {
            binding.tvName.text = item?.staffName
            binding.tvPhone.text = item?.staffHp
            binding.tvAddress.text = item?.staffAlamat
            binding.tvPekerjaan.text = "Pekerjaan: ${item?.staffPekerjaan}"
            binding.tvHobi.text = "Hobi: ${item?.staffHobi}"
        }
    } // ⬅️ INI YANG KEMARIN KURANG

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyHolder {
        val binding = ItemDataBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MyHolder(binding)
    }

    override fun getItemCount(): Int = data?.size ?: 0

    override fun onBindViewHolder(holder: MyHolder, position: Int) {
        val item = data?.get(position)
        holder.onBind(item)

        holder.binding.root.setOnClickListener {
            click.clicked(item)
        }

        holder.binding.btnHapus.setOnClickListener {
            click.delete(item)
        }
    }

    interface onClickItem {
        fun clicked(item: DataItem?)
        fun delete(item: DataItem?)
    }
}

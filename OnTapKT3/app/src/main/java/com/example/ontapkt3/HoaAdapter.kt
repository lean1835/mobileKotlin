package com.example.ontapkt3

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class HoaAdapter(
    private val hoaList: List<Hoa>,
    private val onItemClick: (Hoa, Int) -> Unit,
    private val onCheckedChanged: (Hoa, Boolean) -> Unit,
    private val onItemLongClick: (Hoa, Int) -> Unit
) : RecyclerView.Adapter<HoaViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): HoaViewHolder {
        // Tạo ViewHolder và gán layout cho nó
        // Sử dụng LayoutInflater để inflate layout từ XML
        // Trả về ViewHolder đã được khởi tạo
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_hoa, parent, false)
        return HoaViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: HoaViewHolder,
        position: Int
    ) {
        val item = hoaList[position]
        holder.ivHoaImage.setImageResource(item.imageResId)
        holder.tvHoaName.text = item.name
        holder.tvHoaShortDesc.text = item.shortDescription
        holder.tvHoaPrice.text = item.price.toString()
        holder.tvHoaUnit.text = item.unit

        // Gỡ listener trước khi gán isChecked để không trigger callback vô lý khi bind view
        holder.cbSelect.setOnCheckedChangeListener(null)
        holder.cbSelect.isChecked = item.isSelected

        holder.itemView.setOnClickListener {
            onItemClick(item, position)
        }
        holder.itemView.setOnLongClickListener {
            onItemLongClick(item, position)
            true
        }
        holder.cbSelect.setOnCheckedChangeListener { _, isChecked ->
            onCheckedChanged(item, isChecked)
        }
    }

    override fun getItemCount(): Int = hoaList.size
}
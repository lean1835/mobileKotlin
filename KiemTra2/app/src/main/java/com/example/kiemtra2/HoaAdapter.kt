package com.example.kiemtra2

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import java.text.DecimalFormat

class HoaAdapter(
    private val hoaList: List<Hoa>,
    private val onItemClick: (Hoa, Int) -> Unit,
    private val onItemLongClick: (Hoa, Int) -> Unit,
    private val onCheckChanged: ((Hoa, Boolean) -> Unit)? = null
) : RecyclerView.Adapter<HoaViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HoaViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_hoa, parent, false)
        return HoaViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: HoaViewHolder, position: Int) {
        val item = hoaList[position]
        holder.ivHoaImage.setImageResource(item.imageResId)
        holder.tvHoaName.text = item.name
        holder.tvHoaShortDesc.text = item.shortDescription

        val formatter = DecimalFormat("#,###")
        holder.tvHoaPrice.text = "Giá: ${formatter.format(item.price)} VNĐ"
        holder.tvHoaUnit.text = "Đơn vị: ${item.unit}"

        // Tránh kích hoạt listener cũ khi tái sử dụng View
        holder.cbSelect.setOnCheckedChangeListener(null)
        holder.cbSelect.isChecked = item.isSelected

        holder.cbSelect.setOnCheckedChangeListener { _, isChecked ->
            item.isSelected = isChecked
            onCheckChanged?.invoke(item, isChecked)
        }



        // Click để xem chi tiết (Chuyển sang Cửa sổ 02)
        holder.itemView.setOnClickListener {
            onItemClick(item, position)
        }

        //ấn giữ để xóa
        holder.itemView.setOnLongClickListener {
            val currentPos = holder.adapterPosition
            if(currentPos!= RecyclerView.NO_POSITION){
                onItemLongClick.invoke(hoaList[currentPos],currentPos)
            }
            true
        }
    }

    override fun getItemCount(): Int {
        return hoaList.size
    }
}

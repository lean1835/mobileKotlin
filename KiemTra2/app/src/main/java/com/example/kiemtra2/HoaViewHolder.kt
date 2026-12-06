package com.example.kiemtra2

import android.view.View
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class HoaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val ivHoaImage: ImageView = itemView.findViewById(R.id.ivHoaImage)
    val tvHoaName: TextView = itemView.findViewById(R.id.tvHoaName)
    val tvHoaShortDesc: TextView = itemView.findViewById(R.id.tvHoaShortDesc)
    val tvHoaPrice: TextView = itemView.findViewById(R.id.tvHoaPrice)
    val tvHoaUnit: TextView = itemView.findViewById(R.id.tvHoaUnit)
    val cbSelect: CheckBox = itemView.findViewById(R.id.cbSelect)
}

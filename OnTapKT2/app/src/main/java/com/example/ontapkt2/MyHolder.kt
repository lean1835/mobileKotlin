package com.example.ontapkt2

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MyHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val tv_e = itemView.findViewById<TextView>(R.id.tv_e)
    val tv_loaitu = itemView.findViewById<TextView>(R.id.tv_loaitu)
    val tv_v = itemView.findViewById<TextView>(R.id.tv_v)
}

data class MyItem(
    var english: String,
    var loaitu : String,
    var vietnamese: String,

)

var MyList = mutableListOf<MyItem>(
    MyItem("class", "(n)", "Lớp học"),
    MyItem("teacher", "(n)", "Giáo viên"),
    MyItem("student", "(n)", "Sinh viên")
)
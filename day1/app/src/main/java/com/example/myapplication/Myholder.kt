package com.example.myapplication

import android.view.View
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class Myholder(itemView: View):RecyclerView.ViewHolder(itemView){
    //ánh xạ các thành phần trong item_view.xml
    val ivIcon=itemView.findViewById<ImageView>(R.id.iv_icon)
    val tvName=itemView.findViewById<TextView>(R.id.tv_name)
    val ckSelect=itemView.findViewById<CheckBox>(R.id.ck_select)

}

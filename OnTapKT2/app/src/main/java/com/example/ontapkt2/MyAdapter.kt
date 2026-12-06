package com.example.ontapkt2

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class MyAdapter(val context: Context) : RecyclerView.Adapter<MyHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyHolder {
        val view = LayoutInflater.from(context)
            .inflate(R.layout.itemlayout, parent, false)
        return MyHolder(view)
    }

    override fun onBindViewHolder(holder: MyHolder, position: Int) {
        val item = MyList[position]
        holder.tv_e.text = item.english
        holder.tv_loaitu.text = item.loaitu
        holder.tv_v.text = item.vietnamese
    }

    override fun getItemCount(): Int {
        return MyList.size
    }
}
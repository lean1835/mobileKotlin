package com.example.myapplication

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class MyAdapter(val context: MyListActivity) : RecyclerView.Adapter<Myholder>() {
    //tạo myholder
    override fun onCreateViewHolder(
        //đây là myholder
        parent: ViewGroup,
        viewType: Int
    ): Myholder {
        // lấy layoutInflater từ context
        val itemView = LayoutInflater.from(context)
            //hàm inflate để đổ dữ liệu vào item_view
            .inflate(R.layout.ex_frame, parent, false)
        return Myholder(itemView)
    }

    // gán dữ liệu vào myholder
    override fun onBindViewHolder(
        // holder là myholder, position là vị trí của item trong danh sách
        holder: Myholder,
        position: Int
    ) {
        // lấy item tại vị trí position trong danh sách
        val item = MyList.get(position) //lấy item tại vị trí position
        // gán dữ liệu vào các thành phần trong myholder
        holder.ivIcon.setImageResource(item.icon)
        holder.tvName.text = item.name
        holder.ckSelect.isChecked = item.select

        holder.itemView.setOnLongClickListener {
            val myDatabase = MyDatabase(context, "Friend", 1)
            val db = myDatabase.writableDatabase
            val k = db.delete("Friend", "name=?", arrayOf(item.name))
            db.close()
            if(k>0){
                MyList.removeAt(position)
                notifyDataSetChanged()
            }
            true
        }
    }

    // trả về số lượng item trong danh sách
    override fun getItemCount(): Int {
        return MyList.size
    }

}
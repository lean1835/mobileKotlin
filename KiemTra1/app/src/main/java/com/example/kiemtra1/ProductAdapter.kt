package com.example.kiemtra1

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.DecimalFormat

class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val ivProductImage: ImageView = itemView.findViewById(R.id.ivProductImage)
    val tvProductName: TextView = itemView.findViewById(R.id.tvProductName)
    val tvProductDescription: TextView = itemView.findViewById(R.id.tvProductDescription)
    val tvProductPrice: TextView = itemView.findViewById(R.id.tvProductPrice)
}

class ProductAdapter(
    private val productList: List<Product>,
    private val onItemClick: (Product) -> Unit,
    private val onItemLongClick: (Product, Int) -> Unit
) : RecyclerView.Adapter<ProductViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val item = productList[position]
        holder.ivProductImage.setImageResource(item.imageResId)
        holder.tvProductName.text = item.name
        holder.tvProductDescription.text = item.description

        val formatter = DecimalFormat("#,###")
        holder.tvProductPrice.text = "${formatter.format(item.price)} VNĐ"

        // Click để xem chi tiết (Giao diện 02)
        holder.itemView.setOnClickListener {
            onItemClick(item)
        }

        // Nhấn giữ để hiển thị hộp thoại chỉnh sửa (Câu 3)
        holder.itemView.setOnLongClickListener {
            onItemLongClick(item, position)
            true
        }
    }

    override fun getItemCount(): Int {
        return productList.size
    }
}

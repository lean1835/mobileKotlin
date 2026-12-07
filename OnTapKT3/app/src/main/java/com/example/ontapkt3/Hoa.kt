package com.example.ontapkt3

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable


@Entity(tableName = "hoa")
data class Hoa (
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    var name: String,              // Tên hoa
    var shortDescription: String,   // Mô tả ngắn
    var feature: String,           // Bài viết đặc điểm chi tiết
    var price: Double,             // Giá tiền (kiểu số)
    var unit: String,              // Đơn vị tính (bó, chậu)
    var imageResId: Int,           // Mã ảnh drawable (R.drawable...)
    var isSelected: Boolean = false // Trạng thái Checkbox Chọn

): Serializable
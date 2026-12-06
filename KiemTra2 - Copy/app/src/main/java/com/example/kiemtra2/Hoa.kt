package com.example.kiemtra2

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "hoa")
data class Hoa(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    var name: String,
    var shortDescription: String,
    var feature: String,
    var price: Double,
    var unit: String,
    var imageResId: Int,
    var isSelected: Boolean = false
) : Serializable

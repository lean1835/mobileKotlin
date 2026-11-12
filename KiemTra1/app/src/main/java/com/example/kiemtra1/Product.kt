package com.example.kiemtra1

import java.io.Serializable

data class Product(
    var id: Int,
    var name: String,
    var description: String,
    var feature: String,
    var price: Double,
    var unit: String = "Chiếc",
    var imageResId: Int
) : Serializable

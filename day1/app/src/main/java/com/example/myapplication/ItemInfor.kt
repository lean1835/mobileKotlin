package com.example.myapplication

data class ItemInfor(
    var icon: Int,
    var name: String,
    var select: Boolean
)

var MyList = mutableListOf<ItemInfor>(
    ItemInfor(R.drawable.dog, "dog", true),
    ItemInfor(R.drawable.cat, "cat", false),
    ItemInfor(R.drawable.bird, "bird", false)
)
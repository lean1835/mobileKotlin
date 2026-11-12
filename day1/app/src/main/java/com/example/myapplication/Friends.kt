package com.example.myapplication

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Friends")
data class Friends(
    var icon: Int,
    @PrimaryKey var name: String,
    var status: Boolean
)

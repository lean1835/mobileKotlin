package com.example.myapplication

import androidx.room.Dao
import androidx.room.Query


@Dao
interface FriendDAO {
    @Query("select * from Friends")
    fun getAll(): List<Friends>
}
package com.example.myapplication

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Friends::class], version = 1)
abstract class MyRoomDatabase : RoomDatabase() {
    abstract fun friendDAO(): FriendDAO
}
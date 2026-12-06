package com.example.ontapkt2

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Word::class], version = 1)
abstract class MyDatabase : RoomDatabase() {
    abstract fun wordDao(): WordDAO
}
package com.example.kiemtra2

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Hoa::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun hoaDao(): HoaDao
}

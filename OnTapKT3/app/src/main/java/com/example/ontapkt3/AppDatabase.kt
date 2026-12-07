package com.example.ontapkt3

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Hoa::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    // Các phương thức truy cập cơ sở dữ liệu (DAO)
    abstract fun hoaDao(): HoaDao
}
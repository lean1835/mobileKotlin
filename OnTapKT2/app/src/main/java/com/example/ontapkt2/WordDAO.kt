package com.example.ontapkt2

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface WordDAO {
    @Insert
    fun insert(word: Word): Long
    @Query("SELECT * FROM word_table ")
    fun getAll(): List<Word>
}
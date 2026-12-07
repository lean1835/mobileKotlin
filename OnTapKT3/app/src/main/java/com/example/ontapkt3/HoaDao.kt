package com.example.ontapkt3

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface HoaDao {
    @Insert
    fun insert(hoa : Hoa): Long

    @Insert
    fun insertAll(hoaList: List<Hoa>)

    @Query("SELECT * FROM hoa")
    fun getAllHoa(): List<Hoa>

    @Update
    fun update(hoa: Hoa): Int

    @Delete
    fun delete(hoa: Hoa): Int
}

package com.example.ontapkt2

import androidx.room.Entity
import androidx.room.PrimaryKey


//dùng room hay cho sql lite
@Entity(tableName = "word_table")
data class Word(
    @PrimaryKey var english: String,
    var loaitu : String,
    var vietnamese: String,
)


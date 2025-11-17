package com.example.sqlitedatabase

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val Name : String,
     val ago : Int,
    val phone: String,
)

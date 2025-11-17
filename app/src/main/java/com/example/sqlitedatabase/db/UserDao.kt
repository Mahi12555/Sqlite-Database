package com.example.sqlitedatabase

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query


@Dao

interface UserDao {

    @Insert
    fun AddUser(user: User)

    @Query("SELECT * FROM User")
    fun getAllUser(): List<User>

}
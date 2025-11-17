package com.example.sqlitedatabase.view

import android.content.Intent
import android.nfc.Tag
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.room.Insert
import androidx.room.Room
import com.example.sqlitedatabase.User
import com.example.sqlitedatabase.UserDao
import com.example.sqlitedatabase.UserDatabase
import com.example.sqlitedatabase.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
   lateinit var binding: ActivityMainBinding
   private lateinit var dao: UserDao
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)



        val bd = Room.databaseBuilder(
            applicationContext,
            UserDatabase::class.java,
            "User_BD"
        ).allowMainThreadQueries().build()

         dao = bd.getUserDao()
        val userList = dao.getAllUser()

        binding.adduserBtn.setOnClickListener {
            userList.forEach {
                Log.d("TAG","User ${it.id}  Name ${it.Name}",)
            }

        }
       binding.adduserBtn.setOnClickListener {
           val intent = Intent(this@MainActivity, AddUserActivity::class.java)
           startActivity(intent)
       }


    }
}
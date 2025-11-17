package com.example.sqlitedatabase.view

import android.os.Bundle
import android.provider.ContactsContract
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.room.Room
import com.example.sqlitedatabase.R
import com.example.sqlitedatabase.User
import com.example.sqlitedatabase.UserDao
import com.example.sqlitedatabase.UserDatabase
import com.example.sqlitedatabase.databinding.ActivityAddUserBinding

class AddUserActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddUserBinding
    private lateinit var dao: UserDao
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
         binding = ActivityAddUserBinding.inflate(layoutInflater)
         setContentView(binding.root)


        val bd = Room.databaseBuilder(
            applicationContext,
            UserDatabase::class.java,
            "User_BD"
        ).allowMainThreadQueries().build()

        val dao = bd.getUserDao()

       binding.BtnAddUser.setOnClickListener {
           val Name = binding.etUserName.text.toString().trim()
           val ago = binding.etUserAgo.text.toString().trim()
           val phone = binding.etUserPhone.text.toString().trim()

           addUser(Name,ago,phone)

   }

      }

    private fun addUser(name: String, ago: String, phone: String) {
        val user= User(0, name, ago.toInt(), phone)
        dao.AddUser(user)

    }
}
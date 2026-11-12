package com.example.myapplication

import android.content.ContentValues
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AddFriendActivity : AppCompatActivity() {
    lateinit var ed_name: EditText
    lateinit var ed_phone: EditText
    lateinit var bt_add: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_friend)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        ed_name = findViewById(R.id.ed_name)
        ed_phone = findViewById(R.id.ed_phone)
        bt_add = findViewById(R.id.bt_add)
        bt_add.setOnClickListener {
            val name = ed_name.text.toString()
            val phone = ed_phone.text.toString()

            //nối vào db
            val myDatabase = MyDatabase(this, "Friend", 1)
            val db = myDatabase.writableDatabase
            val contentValues = ContentValues()
            contentValues.put("icon", R.drawable.img)
            contentValues.put("name", name)
            contentValues.put("status", phone.toBoolean())
            val k = db.insert("Friend", null, contentValues)
            db.close()
            if(k>0){
                val item = ItemInfor(R.drawable.img, name, phone.toBoolean())
                MyList.add(item)
                finish()
            }
            else{
                Toast.makeText(this, "Thêm thất bại", Toast.LENGTH_SHORT).show()
            }

        }
    }
}
package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MyListActivity : AppCompatActivity() {
    lateinit var rcv: RecyclerView
    lateinit var adapter: MyAdapter
    lateinit var bt_add: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_my_list)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //tạo đối tượng làm việc với csdl
        val myDatabase = MyDatabase(this, "Friend", 1)
        val db = myDatabase.readableDatabase
        val cursor = db.rawQuery("select * from Friend", null)
        //lấy dữ liệu từ csdl
        MyList.clear()
        while (cursor.moveToNext()) {
            val icon = cursor.getInt(0)
            val name = cursor.getString(1)
            val status = cursor.getString(2).toBoolean()
            val item = ItemInfor(icon, name, status)
            MyList.add(item)
        }

        //rcv là đối tượng RecycleView chứa danh sách bạn bè
        rcv = findViewById(R.id.rcv)
        bt_add = findViewById(R.id.bt_add)
        //adapter là adapter cho rcv
        adapter = MyAdapter(this)
        //gán layoutManager cho rcv
        rcv.layoutManager = LinearLayoutManager(this)
        //gán adapter cho rcv
        rcv.adapter = adapter
        bt_add.setOnClickListener {
            val intent = Intent(this, AddFriendActivity::class.java)
            startActivity(intent)

        }
    }

    override fun onRestart() {
        super.onRestart()
        adapter.notifyDataSetChanged()
    }
}

package com.example.ontapkt2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    lateinit var rcv : RecyclerView
    lateinit var bt_add : Button
    lateinit var adapter: MyAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        rcv = findViewById(R.id.rcv)
        bt_add = findViewById(R.id.bt_add)

        // Bổ sung layoutManager cho RecyclerView
        rcv.layoutManager = LinearLayoutManager(this)

        adapter = MyAdapter(this)
        rcv.adapter = adapter
        bt_add.setOnClickListener {
//            val intent = Intent(this, AddActivity::class.java)
            val intent = Intent("Themmoi")
            startActivity(intent)
        }
    }

    override fun onRestart() {
        super.onRestart()
        adapter.notifyDataSetChanged()
    }
}
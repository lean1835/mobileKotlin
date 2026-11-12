package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Bài 1: Form Đăng nhập
        findViewById<Button>(R.id.btnLesson1).setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }

        // Bài 2: Ảnh bay theo vị trí bấm
        findViewById<Button>(R.id.btnLesson2).setOnClickListener {
            startActivity(Intent(this, FlyImageActivity::class.java))
        }

        // Bài 3: Game Unscramble
        findViewById<Button>(R.id.btnLesson3).setOnClickListener {
            startActivity(Intent(this, Unscamble_Activity::class.java))
        }

        // Bài 4: Danh sách MyListActivity
        findViewById<Button>(R.id.btnLesson4).setOnClickListener {
            startActivity(Intent(this, MyListActivity::class.java))
        }
    }
}

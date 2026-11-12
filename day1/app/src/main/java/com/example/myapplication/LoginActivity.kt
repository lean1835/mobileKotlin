package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener

class LoginActivity : AppCompatActivity() {
    private lateinit var edUsername: EditText
    private lateinit var edPassword: EditText
    private lateinit var btLogin: Button
    private lateinit var tvRegister: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.ex_liner)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        edUsername = findViewById(R.id.ed_username)
        edPassword = findViewById(R.id.password)
        btLogin = findViewById(R.id.bt_login)
        tvRegister = findViewById(R.id.tv_register)

        btLogin.setOnClickListener {
            val username = edUsername.text.toString()
            val password = edPassword.text.toString()
            if (username == "admin" && password == "123") {
                Toast.makeText(this, "Đăng nhập thành công", Toast.LENGTH_SHORT).show()
            } else {
                edUsername.setText("")
                edPassword.setText("")
                Toast.makeText(this, "Đăng nhập thất bại", Toast.LENGTH_SHORT).show()
            }
        }

        edPassword.addTextChangedListener {
            val password = edPassword.text.toString()
            if (password.length < 8) {
                tvRegister.setTextColor(getColor(R.color.red))
                tvRegister.text = "Password phải có ít nhất 8 ký tự"
            } else {
                tvRegister.setTextColor(getColor(R.color.green))
                tvRegister.text = "Mật khẩu hợp lệ"
            }
        }
    }
}

package com.example.kiemtra1

import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.text.DecimalFormat

class DetailActivity : AppCompatActivity() {

    private lateinit var ivDetailImage: ImageView
    private lateinit var tvDetailName: TextView
    private lateinit var tvDetailDescription: TextView
    private lateinit var tvDetailFeature: TextView
    private lateinit var tvDetailPrice: TextView
    private lateinit var tvDetailUnit: TextView
    private lateinit var btnBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Ánh xạ các thành phần giao diện
        ivDetailImage = findViewById(R.id.ivDetailImage)
        tvDetailName = findViewById(R.id.tvDetailName)
        tvDetailDescription = findViewById(R.id.tvDetailDescription)
        tvDetailFeature = findViewById(R.id.tvDetailFeature)
        tvDetailPrice = findViewById(R.id.tvDetailPrice)
        tvDetailUnit = findViewById(R.id.tvDetailUnit)
        btnBack = findViewById(R.id.btnBack)

        // Lấy dữ liệu sản phẩm truyền qua Intent
        val product = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("PRODUCT_DATA", Product::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("PRODUCT_DATA") as? Product
        }

        product?.let { item ->
            ivDetailImage.setImageResource(item.imageResId)
            tvDetailName.text = item.name
            tvDetailDescription.text = item.description
            tvDetailFeature.text = item.feature
            val formatter = DecimalFormat("#,###")
            tvDetailPrice.text = "${formatter.format(item.price)} VNĐ"
            tvDetailUnit.text = item.unit
        }

        // Xử lý sự kiện nút Quay lại
        btnBack.setOnClickListener {
            finish()
        }
    }
}

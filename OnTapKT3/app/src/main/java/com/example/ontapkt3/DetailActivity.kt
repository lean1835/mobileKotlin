package com.example.ontapkt3

import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.room.Room
import java.text.DecimalFormat

class DetailActivity : AppCompatActivity() {

    private lateinit var ivDetailImage: ImageView
    private lateinit var tvDetailName: TextView
    private lateinit var tvDetailFeature: TextView
    private lateinit var tvDetailPrice: TextView
    private lateinit var tvDetailUnit: TextView
    private lateinit var btnBack: Button
    private lateinit var btnNext: Button

    private lateinit var db: AppDatabase
    private var hoaList: List<Hoa> = ArrayList()
    private var currentIndex: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        ivDetailImage = findViewById(R.id.ivDetailImage)
        tvDetailName = findViewById(R.id.tvDetailName)
        tvDetailFeature = findViewById(R.id.tvDetailFeature)
        tvDetailPrice = findViewById(R.id.tvDetailPrice)
        tvDetailUnit = findViewById(R.id.tvDetailUnit)
        btnBack = findViewById(R.id.btnBack)
        btnNext = findViewById(R.id.btnNext)

        db = Room.databaseBuilder(this, AppDatabase::class.java, "HoaDB")
            .allowMainThreadQueries()
            .build()
        hoaList = db.hoaDao().getAllHoa()

        currentIndex = intent.getIntExtra("CURRENT_INDEX", 0)
        displayHoaDetail(currentIndex)

        // Nút Quay lại: Đóng Cửa sổ 02 để trở về Cửa sổ 01 mà không bị hủy Cửa sổ 01
        btnBack.setOnClickListener {
            finish()
        }

        // Nút Next: Chuyển sang loại hoa tiếp theo trong danh sách
        btnNext.setOnClickListener {
            if (hoaList.isNotEmpty()) {
                if (currentIndex < hoaList.size - 1) {
                    currentIndex++
                    displayHoaDetail(currentIndex)
                } else {
                    currentIndex = 0
                    displayHoaDetail(currentIndex)
                    Toast.makeText(this, "Đã quay lại loại hoa đầu tiên!", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun displayHoaDetail(index: Int) {
        if (index in hoaList.indices) {
            val hoa = hoaList[index]
            ivDetailImage.setImageResource(hoa.imageResId)
            tvDetailName.text = hoa.name
            tvDetailFeature.text = "Đặc điểm: ${hoa.feature}"

            val formatter = DecimalFormat("#,###")
            tvDetailPrice.text = "Giá: ${formatter.format(hoa.price)} VNĐ"
            tvDetailUnit.text = "Đơn vị: ${hoa.unit}"
        }
    }
}

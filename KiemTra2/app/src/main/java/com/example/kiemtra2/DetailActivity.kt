package com.example.kiemtra2

import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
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
    private lateinit var btnEdit: Button

    private lateinit var db: AppDatabase
    private var hoaList: List<Hoa> = ArrayList()
    private var currentIndex: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Ánh xạ giao diện Cửa sổ 02
        ivDetailImage = findViewById(R.id.ivDetailImage)
        tvDetailName = findViewById(R.id.tvDetailName)
        tvDetailFeature = findViewById(R.id.tvDetailFeature)
        tvDetailPrice = findViewById(R.id.tvDetailPrice)
        tvDetailUnit = findViewById(R.id.tvDetailUnit)
        btnEdit = findViewById(R.id.btnEdit)
        btnBack = findViewById(R.id.btnBack)
        btnNext = findViewById(R.id.btnNext)

        // Khởi tạo CSDL Room
        db = Room.databaseBuilder(this, AppDatabase::class.java, "HoaDB")
            .allowMainThreadQueries()
            .build()

        hoaList = db.hoaDao().getAllHoa()

        // Lấy dữ liệu Intent truyền từ Cửa sổ 01
        currentIndex = intent.getIntExtra("CURRENT_INDEX", 0)

        val passedHoa = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("HOA_DATA", Hoa::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("HOA_DATA") as? Hoa
        }

        if (hoaList.isEmpty() && passedHoa != null) {
            hoaList = listOf(passedHoa)
        }

        if (passedHoa != null && hoaList.isNotEmpty()) {
            val foundIndex = hoaList.indexOfFirst { it.id == passedHoa.id }
            if (foundIndex != -1) {
                currentIndex = foundIndex
            }
        }

        // Hiển thị thông tin loại hoa được chọn
        displayHoaDetail(currentIndex)

        // Nút Quay lại: Trở về Cửa sổ 01 mà không hủy Cửa sổ 01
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

        btnEdit.setOnClickListener {
            val hoa = hoaList[currentIndex]
            val edtPrice = EditText(this).apply { setText(hoa.price.toLong().toString()) }
            val edtName = EditText(this).apply { setText(hoa.name) }
            val box = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                addView(edtName)
                addView(edtPrice)
            }

            AlertDialog.Builder(this)
                .setTitle("Sửa tên hoa")
                .setView(box)
                .setPositiveButton("Lưu") { _, _ ->
                    hoa.name = edtName.text.toString()
                    hoa.price = edtPrice.text.toString().toDoubleOrNull() ?: hoa.price
                    db.hoaDao().update(hoa)
                    displayHoaDetail(currentIndex)
                }
                .setNegativeButton("Hủy", null)
                .show()
        }
    }

    /**
     * Cập nhật giao diện chi tiết theo index trong danh sách
     */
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

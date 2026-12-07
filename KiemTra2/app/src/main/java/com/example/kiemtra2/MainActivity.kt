package com.example.kiemtra2

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.room.Room

class MainActivity : AppCompatActivity() {

    private lateinit var rcvHoa: RecyclerView
    private lateinit var btnAdd: Button
    private lateinit var hoaAdapter: HoaAdapter
    private lateinit var db: AppDatabase
    private val hoaList = mutableListOf<Hoa>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Tạo CSDL Room
        db = Room.databaseBuilder(this, AppDatabase::class.java, "HoaDB")
            .allowMainThreadQueries()
            .build()

        // Kiểm tra và chèn dữ liệu mẫu nếu CSDL rỗng
        initSampleDataIfNeeded()

        // Tải danh sách hoa từ CSDL Room
        loadDataFromRoom()

        // Ánh xạ View
        rcvHoa = findViewById(R.id.rcvHoa)
        btnAdd = findViewById(R.id.btnAdd)
        rcvHoa.layoutManager = LinearLayoutManager(this)

        // Khởi tạo Adapter hiển thị danh sách
        hoaAdapter = HoaAdapter(
            hoaList = hoaList,
            onItemClick = { item, position ->
                // Mở Cửa sổ 02 khi click vào loại hoa
                val intent = Intent(this, DetailActivity::class.java).apply {
                    putExtra("HOA_DATA", item)
                    putExtra("CURRENT_INDEX", position)
                }
                startActivity(intent)
            },
            onCheckChanged = { item, _ ->
                // Cập nhật trạng thái checkbox vào Room DB
                db.hoaDao().update(item)
            },
            onItemLongClick = { item, position ->
                showDeleleConfirmDialog(item, position)
            }
        )

        rcvHoa.adapter = hoaAdapter

        btnAdd.setOnClickListener {
            showAddDialog()
        }
    }

    /**
     * Khởi tạo dữ liệu mẫu nếu CSDL rỗng
     */
    private fun initSampleDataIfNeeded() {
        val count = db.hoaDao().getAllHoa().size
        if (count == 0) {
            val samples = listOf(
                Hoa(
                    name = "Hoa Hướng Dương",
                    shortDescription = "Mô tả ngắn về hoa",
                    feature = "Hoa hướng dương là loài hoa nổi bật với màu vàng tươi sáng, luôn hướng về phía mặt trời. Thân cao và lá lớn, thường được trồng để trang trí trong các vườn hoa hoặc làm nguyên liệu trong các sản phẩm thực phẩm. Hoa hướng dương tượng trưng cho sự kiên cường, tươi mới và năng lượng tích cực.",
                    price = 100000.0,
                    unit = "bó",
                    imageResId = R.drawable.ic_sunflower
                ),
                Hoa(
                    name = "Hoa Hồng Đỏ",
                    shortDescription = "Hoa hồng quyến rũ, nồng nàn",
                    feature = "Hoa hồng đỏ đại diện cho tình yêu nồng cháy và sự lãng mạn. Thân hoa có gai, cánh hoa mềm mại xếp nhiều lớp tỏa hương thơm dịu nhẹ quyến rũ.",
                    price = 150000.0,
                    unit = "bó",
                    imageResId = R.drawable.ic_rose
                ),
                Hoa(
                    name = "Hoa Cúc Trắng",
                    shortDescription = "Hoa cúc thanh cao, dịu dàng",
                    feature = "Hoa cúc trắng mang vẻ đẹp giản dị, trong sáng và tinh khôi. Hoa tượng trưng cho sự thanh cao, bền bỉ, mang lại cảm giác bình yên thanh thản.",
                    price = 80000.0,
                    unit = "bó",
                    imageResId = R.drawable.ic_daisy
                ),
                Hoa(
                    name = "Hoa Lan Hồ Điệp",
                    shortDescription = "Hoa lan sang trọng, tinh tế",
                    feature = "Hoa lan hồ điệp được mệnh danh là nữ hoàng các loài hoa lan với vẻ đẹp sang trọng, quý phái. Hoa có độ bền cao và sắc màu rực rỡ tượng trưng cho sự phú quý.",
                    price = 350000.0,
                    unit = "chậu",
                    imageResId = R.drawable.ic_orchid
                )
            )
            db.hoaDao().insertAll(samples)
        }
    }

    private fun showDeleleConfirmDialog(hoa: Hoa, position: Int) {
        AlertDialog.Builder(this)
            .setTitle("Xác nhận xóa")
            .setMessage("Bạn có chắc muốn xóa \"${hoa.name}\"?")
            .setPositiveButton("Xóa") { _, _ ->
                db.hoaDao().delete(hoa)
                hoaList.removeAt(position)
                hoaAdapter.notifyItemRemoved(position)
                hoaAdapter.notifyItemRangeChanged(position, hoaList.size)
                Toast.makeText(this, "Đã xóa ${hoa.name}", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Hủy", null)
            .show()
    }

    private fun showAddDialog() {
        val edtName = EditText(this).apply { hint = "Tên hoa" }
        val edtShortDesc = EditText(this).apply { hint = "Mô tả ngắn" }
        val edtFeature = EditText(this).apply { hint = "Đặc điểm" }
        val edtPrice = EditText(this).apply {
            hint = "Giá"
            inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL
        }
        val edtUnit = EditText(this).apply { hint = "Đơn vị (bó/chậu...)" }

        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 20, 40, 20)
            addView(edtName)
            addView(edtShortDesc)
            addView(edtFeature)
            addView(edtPrice)
            addView(edtUnit)
        }

        AlertDialog.Builder(this)
            .setTitle("Thêm hoa mới")
            .setView(box)
            .setPositiveButton("Thêm") { _, _ ->
                val name = edtName.text.toString().trim()
                if (name.isEmpty()) return@setPositiveButton
                val shortDesc = edtShortDesc.text.toString().trim()
                val feature = edtFeature.text.toString().trim()
                val price = edtPrice.text.toString().toDoubleOrNull() ?: 0.0
                val unit = edtUnit.text.toString().trim().ifEmpty { "bó" }

                val newHoa = Hoa(
                    name = name,
                    shortDescription = shortDesc,
                    feature = feature,
                    price = price,
                    unit = unit,
                    imageResId = R.drawable.ic_sunflower
                )
                val id = db.hoaDao().insert(newHoa).toInt()
                newHoa.id = id
                hoaList.add(newHoa)
                hoaAdapter.notifyItemInserted(hoaList.size - 1)
                Toast.makeText(this, "Đã thêm $name", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Hủy", null)
            .show()
    }

    /**
     * Nạp dữ liệu loài hoa từ CSDL Room
     */
    private fun loadDataFromRoom() {
        hoaList.clear()
        hoaList.addAll(db.hoaDao().getAllHoa())
    }

    override fun onRestart() {
        super.onRestart()
        loadDataFromRoom()
        hoaAdapter.notifyDataSetChanged()
    }
}

package com.example.ontapkt3
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.room.Room

class MainActivity : AppCompatActivity() {

    private lateinit var rcvHoa: RecyclerView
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

        // Ánh xạ RecyclerView
        rcvHoa = findViewById(R.id.rcvHoa)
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
            onCheckedChanged = { item, isChecked ->
                // Cập nhật trạng thái checkbox vào Room DB
                item.isSelected = isChecked
                db.hoaDao().update(item)
            },
            onItemLongClick = { item, position ->
                showDeleteConfirmDialog(item, position)
            }
        )

        rcvHoa.adapter = hoaAdapter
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
                    imageResId = R.drawable.sunflower
                ),
                Hoa(
                    name = "Hoa Hồng Đỏ",
                    shortDescription = "Hoa hồng quyến rũ, nồng nàn",
                    feature = "Hoa hồng đỏ đại diện cho tình yêu nồng cháy và sự lãng mạn. Thân hoa có gai, cánh hoa mềm mại xếp nhiều lớp tỏa hương thơm dịu nhẹ quyến rũ.",
                    price = 150000.0,
                    unit = "bó",
                    imageResId = R.drawable.sunflower
                ),
                Hoa(
                    name = "Hoa Cúc Trắng",
                    shortDescription = "Hoa cúc thanh cao, dịu dàng",
                    feature = "Hoa cúc trắng mang vẻ đẹp giản dị, trong sáng và tinh khôi. Hoa tượng trưng cho sự thanh cao, bền bỉ, mang lại cảm giác bình yên thanh thản.",
                    price = 80000.0,
                    unit = "bó",
                    imageResId = R.drawable.sunflower
                ),
                Hoa(
                    name = "Hoa Lan Hồ Điệp",
                    shortDescription = "Hoa lan sang trọng, tinh tế",
                    feature = "Hoa lan hồ điệp được mệnh danh là nữ hoàng các loài hoa lan với vẻ đẹp sang trọng, quý phái. Hoa có độ bền cao và sắc màu rực rỡ tượng trưng cho sự phú quý.",
                    price = 350000.0,
                    unit = "chậu",
                    imageResId = R.drawable.sunflower
                )
            )
            db.hoaDao().insertAll(samples)
        }
    }

    private fun showDeleteConfirmDialog(hoa: Hoa, position: Int) {
        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Xác nhận xóa")
            .setMessage("Bạn có chắc chắn muốn xóa \"${hoa.name}\"?")
            .setPositiveButton("Xóa") { _, _ ->
                db.hoaDao().delete(hoa)
                hoaList.removeAt(position)
                hoaAdapter.notifyItemRemoved(position)
                hoaAdapter.notifyItemRangeChanged(position, hoaList.size)
                android.widget.Toast.makeText(this, "Đã xóa ${hoa.name}", android.widget.Toast.LENGTH_SHORT).show()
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

package com.example.kiemtra1

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var rcvProducts: RecyclerView
    private lateinit var productAdapter: ProductAdapter

    // Danh sách sản phẩm mẫu (có sẵn ít nhất 3 thành phần theo yêu cầu hình 03)
    private val productList = mutableListOf(
        Product(
            id = 1,
            name = "Sofa Thông Minh",
            description = "Sofa gọn gàng, dễ dàng biến thành giường ngủ",
            feature = "Chống thấm, dễ vệ sinh, thiết kế sang trọng.",
            price = 12500000.0,
            unit = "Chiếc",
            imageResId = R.drawable.ic_sofa
        ),
        Product(
            id = 2,
            name = "Sofa Da Cao Cấp",
            description = "Sản phẩm này có thiết kế hiện đại, phù hợp với mọi không gian.",
            feature = "Bọc da tự nhiên, chân kim loại mạ vàng sang trọng.",
            price = 25000000.0,
            unit = "Chiếc",
            imageResId = R.drawable.ic_sofa
        ),
        Product(
            id = 3,
            name = "Sofa Nỉ Bọc Đệm",
            description = "Sofa êm ái, màu sắc trẻ trung tươi sáng",
            feature = "Đệm mút cao cấp, vải nỉ thoáng khí không bám bụi.",
            price = 8500000.0,
            unit = "Chiếc",
            imageResId = R.drawable.ic_sofa
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Ánh xạ RecyclerView
        rcvProducts = findViewById(R.id.rcvProducts)
        rcvProducts.layoutManager = LinearLayoutManager(this)

        // Khởi tạo Adapter
        productAdapter = ProductAdapter(
            productList = productList,
            onItemClick = { product ->
                // Mở Giao diện 02: Mô tả chi tiết về một thành phần ở hình 01 (Câu 1)
                val intent = Intent(this, DetailActivity::class.java)
                intent.putExtra("PRODUCT_DATA", product)
                startActivity(intent)
            },
            onItemLongClick = { product, position ->
                // Mở Hộp thoại chỉnh sửa thông tin sản phẩm (Câu 3)
                showEditDialog(product, position)
            }
        )

        rcvProducts.adapter = productAdapter
    }

    /**
     * Hộp thoại chỉnh sửa thông tin sản phẩm (Yêu cầu Câu 3)
     */
    private fun showEditDialog(product: Product, position: Int) {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_edit_product, null)

        val edtName = dialogView.findViewById<EditText>(R.id.edtEditName)
        val edtPrice = dialogView.findViewById<EditText>(R.id.edtEditPrice)
        val edtDescription = dialogView.findViewById<EditText>(R.id.edtEditDescription)

        // Điền dữ liệu hiện tại của sản phẩm được chọn vào các ô nhập
        edtName.setText(product.name)
        edtPrice.setText(product.price.toLong().toString())
        edtDescription.setText(product.description)

        val dialog = AlertDialog.Builder(this)
            .setView(dialogView)
            .setPositiveButton("Lưu", null)
            .setNegativeButton("Hủy") { d, _ ->
                d.dismiss()
            }
            .create()

        dialog.show()

        // Bắt sự kiện nút "Lưu" để kiểm tra tính hợp lệ dữ liệu trước khi đóng Dialog
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
            val newName = edtName.text.toString().trim()
            val priceStr = edtPrice.text.toString().trim()
            val newDescription = edtDescription.text.toString().trim()

            // 1. Kiểm tra không bỏ trống
            if (newName.isEmpty() || priceStr.isEmpty() || newDescription.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 2. Kiểm tra thông tin nhập vào, đảm bảo giá là kiểu số (Câu 3 - ý 2)
            val newPrice = priceStr.toDoubleOrNull()
            if (newPrice == null) {
                Toast.makeText(this, "Giá sản phẩm phải là kiểu số hợp lệ!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 3. Lưu những thông tin người dùng đã nhập vào thành phần đã chọn trên giao diện 01 (Câu 3 - ý 3)
            product.name = newName
            product.price = newPrice
            product.description = newDescription

            // Cập nhật lại giao diện số 01
            productAdapter.notifyItemChanged(position)
            Toast.makeText(this, "Cập nhật sản phẩm thành công!", Toast.LENGTH_SHORT).show()
            dialog.dismiss()
        }
    }
}

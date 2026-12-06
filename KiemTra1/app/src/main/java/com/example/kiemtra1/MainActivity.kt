package com.example.kiemtra1

import android.content.ContentValues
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

    private val productList = mutableListOf<Product>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Tạo đối tượng làm việc với CSDL và lấy dữ liệu sản phẩm từ SQLite (tuân thủ style repo day1)
        loadDataFromDatabase()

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
     * Lấy dữ liệu sản phẩm từ SQLite Database (tuân thủ style repo day1)
     */
    private fun loadDataFromDatabase() {
        productList.clear()
        val myDatabase = MyDatabase(this, "ProductDB", 1)
        val db = myDatabase.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM Product", null)

        while (cursor.moveToNext()) {
            val id = cursor.getInt(0)
            val name = cursor.getString(1)
            val description = cursor.getString(2)
            val feature = cursor.getString(3)
            val price = cursor.getDouble(4)
            val unit = cursor.getString(5)
            val imageResId = cursor.getInt(6)

            val item = Product(id, name, description, feature, price, unit, imageResId)
            productList.add(item)
        }
        cursor.close()
        db.close()
    }

    override fun onRestart() {
        super.onRestart()
        loadDataFromDatabase()
        productAdapter.notifyDataSetChanged()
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

            // 3. Cập nhật dữ liệu vào CSDL SQLite (tuân thủ style repo day1)
            val myDatabase = MyDatabase(this, "ProductDB", 1)
            val db = myDatabase.writableDatabase
            val contentValues = ContentValues()
            contentValues.put("name", newName)
            contentValues.put("price", newPrice)
            contentValues.put("description", newDescription)

            val k = db.update("Product", contentValues, "id = ?", arrayOf(product.id.toString()))
            db.close()

            if (k > 0) {
                product.name = newName
                product.price = newPrice
                product.description = newDescription

                // Cập nhật lại giao diện số 01
                productAdapter.notifyItemChanged(position)
                Toast.makeText(this, "Cập nhật sản phẩm thành công!", Toast.LENGTH_SHORT).show()
                dialog.dismiss()
            } else {
                Toast.makeText(this, "Cập nhật thất bại!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

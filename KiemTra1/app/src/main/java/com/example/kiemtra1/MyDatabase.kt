package com.example.kiemtra1

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class MyDatabase(context: Context, name: String, version: Int) : SQLiteOpenHelper(context, name, null, version) {
    override fun onCreate(db: SQLiteDatabase?) {
        val sql = "CREATE TABLE Product(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT," +
                "description TEXT," +
                "feature TEXT," +
                "price REAL," +
                "unit TEXT," +
                "imageResId INTEGER)"
        db?.execSQL(sql)

        // Chèn dữ liệu mẫu ban đầu
        val sql1 = "INSERT INTO Product(name, description, feature, price, unit, imageResId) " +
                "VALUES('Sofa Thông Minh', 'Sofa gọn gàng, dễ dàng biến thành giường ngủ', 'Chống thấm, dễ vệ sinh, thiết kế sang trọng.', 12500000.0, 'Chiếc', ${R.drawable.ic_sofa})"
        val sql2 = "INSERT INTO Product(name, description, feature, price, unit, imageResId) " +
                "VALUES('Sofa Da Cao Cấp', 'Sản phẩm này có thiết kế hiện đại, phù hợp với mọi không gian.', 'Bọc da tự nhiên, chân kim loại mạ vàng sang trọng.', 25000000.0, 'Chiếc', ${R.drawable.ic_sofa})"
        val sql3 = "INSERT INTO Product(name, description, feature, price, unit, imageResId) " +
                "VALUES('Sofa Nỉ Bọc Đệm', 'Sofa êm ái, màu sắc trẻ trung tươi sáng', 'Đệm mút cao cấp, vải nỉ thoáng khí không bám bụi.', 8500000.0, 'Chiếc', ${R.drawable.ic_sofa})"

        db?.execSQL(sql1)
        db?.execSQL(sql2)
        db?.execSQL(sql3)
    }

    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {
        db?.execSQL("DROP TABLE IF EXISTS Product")
        onCreate(db)
    }
}

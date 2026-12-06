package com.example.ontapkt2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class AddActivity : AppCompatActivity() {
    lateinit var ed_e: EditText
    lateinit var ed_v: EditText
    lateinit var rg_loaitu: RadioGroup
    lateinit var bt_add: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        ed_e = findViewById(R.id.ed_e)
        ed_v = findViewById(R.id.ed_v)
        rg_loaitu = findViewById(R.id.rg_loaitu)
        bt_add = findViewById(R.id.bt_add)
        bt_add.setOnClickListener {
            val e = ed_e.text.toString()
            val v = ed_v.text.toString()
            var loaitu = "(adv)"
            when (rg_loaitu.checkedRadioButtonId) {
                R.id.rb_n -> loaitu = "(n)"
                R.id.rb_v -> loaitu = "(v)"
                R.id.rb_adj -> loaitu = "(adj)"
                R.id.rb_adv -> loaitu = "(adv)"
            }
            val w = Word(e, loaitu, v)

            val db = Room.databaseBuilder(
                this,
                MyDatabase::class.java,
                "word_db"
            ).build()
            var k: Long = 0
            lifecycleScope.launch(Dispatchers.IO) {
                val dao = db.wordDao()

                k = dao.insert(w)
                db.close()
                withContext(Dispatchers.Main) {
                    if (k > 0) {
                        MyList.add(MyItem(e, loaitu, v))
                        finish()
                    }
                }
            }
        }
    }
}

package com.example.myapplication

import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Unscamble_Activity : AppCompatActivity() {
    var level = 0
    lateinit var tvLevel: TextView
    lateinit var tvQuestion: TextView
    lateinit var tvScore: TextView
    lateinit var btSubmit: androidx.appcompat.widget.AppCompatButton
    lateinit var btSkip: androidx.appcompat.widget.AppCompatButton
    lateinit var edAnswer: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.unscamble)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        tvLevel = findViewById(R.id.tv_level)
        tvQuestion = findViewById(R.id.tv_question)
        tvScore = findViewById(R.id.tv_score)
        btSubmit = findViewById(R.id.bt_submit)
        btSkip = findViewById(R.id.bt_skip)
        edAnswer = findViewById(R.id.ed_answer)

        val t = list.get(level).toList().shuffled().joinToString("")
        tvQuestion.text = t
        tvLevel.text = "${level + 1}/10"

        btSubmit.setOnClickListener {
            var t1 = edAnswer.text.toString()
            t1 = t1.trim()
            if(t1.equals(list.get(level)))
            {
                level++
                if (level < list.size) {
                    tvLevel.text = "${level + 1}/10"
                    val t = list.get(level).toList().shuffled().joinToString("")
                    tvQuestion.text = t
                    edAnswer.setText("")
                }
            }
        }
    }
}
val list = listOf("class", "read", "write")

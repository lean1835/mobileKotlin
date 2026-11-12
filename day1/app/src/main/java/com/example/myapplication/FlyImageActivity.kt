package com.example.myapplication

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.MotionEvent
import android.widget.FrameLayout
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class FlyImageActivity : AppCompatActivity() {
    private lateinit var rootLayout: FrameLayout
    private lateinit var imgFly: ImageView

    @SuppressLint("ClickableViewAccessibility")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.ex_fly_image)

        rootLayout = findViewById(R.id.rootLayout)
        imgFly = findViewById(R.id.imgFly)

        ViewCompat.setOnApplyWindowInsetsListener(rootLayout) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        rootLayout.setOnTouchListener { _, event ->
            if (event.action == MotionEvent.ACTION_DOWN) {
                val touchX = event.x
                val touchY = event.y

                val targetX = touchX - (imgFly.width / 2f)
                val targetY = touchY - (imgFly.height / 2f)

                imgFly.animate()
                    .x(targetX)
                    .y(targetY)
                    .setDuration(400)
                    .start()
            }
            true
        }
    }
}

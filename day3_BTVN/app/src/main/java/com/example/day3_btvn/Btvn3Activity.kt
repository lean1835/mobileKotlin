package com.example.day3_btvn

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.text.DecimalFormat
import kotlin.math.abs
import kotlin.math.sqrt

class Btvn3Activity : AppCompatActivity() {

    private lateinit var tvDisplay: TextView
    private lateinit var tvHistory: TextView

    private var currentInput: String = "0"
    private var firstOperand: Double? = null
    private var pendingOperator: String? = null
    private var isNewInput: Boolean = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_btvn3)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvDisplay = findViewById(R.id.tvDisplay)
        tvHistory = findViewById(R.id.tvHistory)

        setupNumberButtons()
        setupOperatorButtons()
        setupFunctionButtons()
    }

    private fun setupNumberButtons() {
        val numberButtons = mapOf(
            R.id.btn0 to "0",
            R.id.btn1 to "1",
            R.id.btn2 to "2",
            R.id.btn3 to "3",
            R.id.btn4 to "4",
            R.id.btn5 to "5",
            R.id.btn6 to "6",
            R.id.btn7 to "7",
            R.id.btn8 to "8",
            R.id.btn9 to "9"
        )

        for ((id, digit) in numberButtons) {
            findViewById<Button>(id).setOnClickListener {
                onDigitPressed(digit)
            }
        }

        findViewById<Button>(R.id.btnDot).setOnClickListener {
            onDotPressed()
        }
    }

    private fun setupOperatorButtons() {
        val operatorButtons = mapOf(
            R.id.btnAdd to "+",
            R.id.btnSubtract to "-",
            R.id.btnMultiply to "×",
            R.id.btnDivide to "÷"
        )

        for ((id, op) in operatorButtons) {
            findViewById<Button>(id).setOnClickListener {
                onOperatorPressed(op)
            }
        }

        findViewById<Button>(R.id.btnEqual).setOnClickListener {
            onEqualPressed()
        }
    }

    private fun setupFunctionButtons() {
        findViewById<Button>(R.id.btnC).setOnClickListener {
            onClearAll()
        }

        findViewById<Button>(R.id.btnCE).setOnClickListener {
            onClearEntry()
        }

        findViewById<Button>(R.id.btnDelete).setOnClickListener {
            onBackspace()
        }

        findViewById<Button>(R.id.btnPercent).setOnClickListener {
            onPercentPressed()
        }

        findViewById<Button>(R.id.btnPlusMinus).setOnClickListener {
            onPlusMinusPressed()
        }

        findViewById<Button>(R.id.btnInverse).setOnClickListener {
            val valNum = currentInput.toDoubleOrNull() ?: return@setOnClickListener
            if (valNum == 0.0) {
                tvDisplay.text = "Cannot divide by zero"
                isNewInput = true
                return@setOnClickListener
            }
            val res = 1.0 / valNum
            currentInput = formatResult(res)
            tvDisplay.text = currentInput
            isNewInput = true
        }

        findViewById<Button>(R.id.btnSquare).setOnClickListener {
            val valNum = currentInput.toDoubleOrNull() ?: return@setOnClickListener
            val res = valNum * valNum
            currentInput = formatResult(res)
            tvDisplay.text = currentInput
            isNewInput = true
        }

        findViewById<Button>(R.id.btnSqrt).setOnClickListener {
            val valNum = currentInput.toDoubleOrNull() ?: return@setOnClickListener
            if (valNum < 0) {
                tvDisplay.text = "Invalid input"
                isNewInput = true
                return@setOnClickListener
            }
            val res = sqrt(valNum)
            currentInput = formatResult(res)
            tvDisplay.text = currentInput
            isNewInput = true
        }
    }

    private fun onDigitPressed(digit: String) {
        if (isNewInput || currentInput == "0") {
            currentInput = digit
            isNewInput = false
        } else {
            if (currentInput.length < 16) {
                currentInput += digit
            }
        }
        tvDisplay.text = currentInput
    }

    private fun onDotPressed() {
        if (isNewInput) {
            currentInput = "0."
            isNewInput = false
        } else if (!currentInput.contains(".")) {
            currentInput += "."
        }
        tvDisplay.text = currentInput
    }

    private fun onOperatorPressed(op: String) {
        val valNum = currentInput.toDoubleOrNull()
        if (valNum != null) {
            if (firstOperand != null && pendingOperator != null && !isNewInput) {
                val res = calculate(firstOperand!!, valNum, pendingOperator!!)
                firstOperand = res
                currentInput = formatResult(res)
                tvDisplay.text = currentInput
            } else {
                firstOperand = valNum
            }
        }
        pendingOperator = op
        isNewInput = true
        tvHistory.text = "${formatResult(firstOperand ?: 0.0)} $op"
    }

    private fun onEqualPressed() {
        val valNum = currentInput.toDoubleOrNull()
        if (firstOperand != null && pendingOperator != null && valNum != null) {
            val op = pendingOperator!!
            tvHistory.text = "${formatResult(firstOperand!!)} $op ${formatResult(valNum)} ="
            val res = calculate(firstOperand!!, valNum, op)
            currentInput = formatResult(res)
            tvDisplay.text = currentInput
            firstOperand = null
            pendingOperator = null
            isNewInput = true
        }
    }

    private fun onPercentPressed() {
        val valNum = currentInput.toDoubleOrNull() ?: return
        val res = if (firstOperand != null && pendingOperator != null) {
            firstOperand!! * (valNum / 100.0)
        } else {
            valNum / 100.0
        }
        currentInput = formatResult(res)
        tvDisplay.text = currentInput
        isNewInput = true
    }

    private fun onPlusMinusPressed() {
        if (currentInput != "0" && currentInput != "Error" && currentInput.isNotEmpty()) {
            currentInput = if (currentInput.startsWith("-")) {
                currentInput.substring(1)
            } else {
                "-$currentInput"
            }
            tvDisplay.text = currentInput
        }
    }

    private fun onClearEntry() {
        currentInput = "0"
        tvDisplay.text = currentInput
        isNewInput = true
    }

    private fun onClearAll() {
        currentInput = "0"
        firstOperand = null
        pendingOperator = null
        isNewInput = true
        tvDisplay.text = "0"
        tvHistory.text = ""
    }

    private fun onBackspace() {
        if (!isNewInput && currentInput.isNotEmpty()) {
            currentInput = currentInput.dropLast(1)
            if (currentInput.isEmpty() || currentInput == "-") {
                currentInput = "0"
                isNewInput = true
            }
            tvDisplay.text = currentInput
        }
    }

    private fun calculate(num1: Double, num2: Double, op: String): Double {
        return when (op) {
            "+" -> num1 + num2
            "-" -> num1 - num2
            "×" -> num1 * num2
            "÷" -> if (num2 != 0.0) num1 / num2 else Double.NaN
            else -> num2
        }
    }

    private fun formatResult(value: Double): String {
        if (value.isNaN()) return "Cannot divide by zero"
        if (value.isInfinite()) return "Overflow"
        return if (value % 1.0 == 0.0 && abs(value) < 1e15) {
            value.toLong().toString()
        } else {
            val df = DecimalFormat("#.##########")
            df.format(value)
        }
    }
}

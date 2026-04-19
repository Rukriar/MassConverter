package com.example.massconverter

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val spinnerFrom = findViewById<Spinner>(R.id.spinnerFrom)
        val spinnerTo = findViewById<Spinner>(R.id.spinnerTo)
        val inputValue = findViewById<EditText>(R.id.inputValue)
        val convertButton = findViewById<Button>(R.id.convertButton)
        val textResult = findViewById<TextView>(R.id.textResult)

        val units = arrayOf("Килограммы", "Граммы", "Фунты", "Унции", "Тонны")

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, units)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerFrom.adapter = adapter
        spinnerTo.adapter = adapter

        convertButton.setOnClickListener {
            val inputStr = inputValue.text.toString()
            if (inputStr.isEmpty()) {
                textResult.text = "Введите число"
                return@setOnClickListener
            }

            val value = inputStr.toDouble()
            val unitFrom = spinnerFrom.selectedItem.toString()
            val unitTo = spinnerTo.selectedItem.toString()

            val grams = when (unitFrom) {
                "Килограммы" -> value * 1000
                "Граммы" -> value
                "Фунты" -> value * 453.592
                "Унции" -> value * 28.3495
                "Тонны" -> value * 1000000
                else -> 0.0
            }

            val result = when (unitTo) {
                "Килограммы" -> grams / 1000
                "Граммы" -> grams
                "Фунты" -> grams / 453.592
                "Унции" -> grams / 28.3495
                "Тонны" -> grams / 1000000
                else -> 0.0
            }

            textResult.text = "Результат: ${String.format("%.4f", result)}"
        }
    }
}
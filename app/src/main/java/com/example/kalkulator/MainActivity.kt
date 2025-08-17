package com.example.kalkulator

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var etNum1: EditText
    private lateinit var etNum2: EditText
    private lateinit var btnTambah: Button
    private lateinit var btnKurang: Button
    private lateinit var btnKali: Button
    private lateinit var btnBagi: Button
    private lateinit var tvHasil: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNum1 = findViewById(R.id.etNum1)
        etNum2 = findViewById(R.id.etNum2)
        btnTambah = findViewById(R.id.btnTambah)
        btnKurang = findViewById(R.id.btnKurang)
        btnKali = findViewById(R.id.btnKali)
        btnBagi = findViewById(R.id.btnBagi)
        tvHasil = findViewById(R.id.tvHasil)

        val listener: (String) -> Unit = let@{ op ->
            val s1 = etNum1.text.toString()
            val s2 = etNum2.text.toString()

            if (s1.isEmpty() || s2.isEmpty()) {
                Toast.makeText(this, "Masukkan kedua angka", Toast.LENGTH_SHORT).show()
                return@let
            }

            val num1 = s1.toDouble()
            val num2 = s2.toDouble()
            val result = when (op) {
                "+" -> num1 + num2
                "-" -> num1 - num2
                "×" -> num1 * num2
                "÷" -> {
                    if (num2 == 0.0) {
                        Toast.makeText(this, "Tidak bisa dibagi 0", Toast.LENGTH_SHORT).show()
                        return@let
                    } else num1 / num2
                }

                else -> 0.0
            }

            tvHasil.text = "Hasil: $result"
        }

        btnTambah.setOnClickListener { listener("+") }
        btnKurang.setOnClickListener { listener("-") }
        btnKali.setOnClickListener { listener("×") }
        btnBagi.setOnClickListener { listener("÷") }
    }
}

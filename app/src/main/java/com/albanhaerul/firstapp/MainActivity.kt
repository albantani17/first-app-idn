package com.albanhaerul.firstapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // 1.deklarasikan komponen apa sjaa yang digunakan
    lateinit var editAngkaPertama : EditText
    lateinit var editAnkaKedua: EditText
    lateinit var btnTambah: Button
    lateinit var btnKurang: Button
    lateinit var btnKali: Button
    lateinit var btnBagi: Button
    lateinit var tvHasil: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.kalkulator)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 2. Inisialisasi komponen
        editAngkaPertama = findViewById(R.id.angka_pertama)
        editAnkaKedua = findViewById(R.id.angka_kedua)
        btnTambah = findViewById(R.id.tambah)
        btnKurang = findViewById(R.id.kurang)
        btnKali = findViewById(R.id.kali)
        btnBagi = findViewById(R.id.bagi)
        tvHasil = findViewById(R.id.hasil)

        btnTambah.setOnClickListener {
            calculate('+')
        }
        btnKurang.setOnClickListener {
            calculate('-')
        }
        btnKali.setOnClickListener {
            calculate('*')
        }
        btnBagi.setOnClickListener {
            calculate('/')
        }

        if (savedInstanceState != null) {
            val result = savedInstanceState.getString("RESULT")
            tvHasil.text = result.toString()
        }
    }

    private fun calculate(operator: Char) {
        val angka1str = editAngkaPertama.text.toString()
        val angka2str = editAnkaKedua.text.toString()

        if (angka1str.isEmpty()) {
            editAngkaPertama.error = "Angka Pertama harus diisi"
        }

        if (angka2str.isEmpty()) {
            editAnkaKedua.error = "Angka Kedua harus diisi"
        }

        val angka1 = angka1str.toDouble()
        val angka2 = angka2str.toDouble()

        val hasil = when (operator) {
            '+' -> angka1 + angka2
            '-' -> angka1 - angka2
            '*' -> angka1 * angka2
            '/' -> if (angka2 != 0.0) angka1 / angka2 else 0.0
            else -> 0.0
        }

        tvHasil.text = hasil.toString()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("RESULT",tvHasil.text.toString())
    }
}
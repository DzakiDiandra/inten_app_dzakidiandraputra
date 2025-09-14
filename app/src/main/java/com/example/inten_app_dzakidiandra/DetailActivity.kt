package com.example.yourapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.inten_app_dzakidiandra.R


class DetailActivity : AppCompatActivity() {

    lateinit var tvName: TextView
    lateinit var tvNim: TextView
    lateinit var tvHobi: TextView
    lateinit var tvQuote: TextView
    lateinit var btnBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        tvName = findViewById(R.id.tvDetailName)
        tvNim = findViewById(R.id.tvDetailNim)
        tvHobi = findViewById(R.id.tvDetailHobi)
        tvQuote = findViewById(R.id.tvDetailQuote)
        btnBack = findViewById(R.id.btnBack)

        val name = intent.getStringExtra(MainActivity.KEY_NAME) ?: "—"
        val nim = intent.getStringExtra(MainActivity.KEY_NIM) ?: "—"
        val hobi = intent.getStringExtra(MainActivity.KEY_HOBI) ?: "—"
        val quote = intent.getStringExtra(MainActivity.KEY_QUOTE) ?: "—"

        tvName.text = " $name"
        tvNim.text = " $nim"
        tvHobi.text = " $hobi"
        tvQuote.text = " $quote"

        btnBack.setOnClickListener {
            finish() // Menutup activity dan kembali ke sebelumnya
        }
    }
}

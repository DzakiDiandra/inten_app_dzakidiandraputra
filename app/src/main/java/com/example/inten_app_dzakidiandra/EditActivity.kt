package com.example.yourapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.inten_app_dzakidiandra.R


class EditActivity : AppCompatActivity() {

    lateinit var edtName: EditText
    lateinit var edtNim: EditText
    lateinit var edtHobi: EditText
    lateinit var edtQuote: EditText
    lateinit var btnSave: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_input_address)

        edtName = findViewById(R.id.edtName)
        edtNim = findViewById(R.id.edtNim)
        edtHobi = findViewById(R.id.edtHobi)
        edtQuote = findViewById(R.id.edtQuote)
        btnSave = findViewById(R.id.btnSave)

        // Ambil data yang dikirim (jika ada) untuk pre-fill
        val name = intent.getStringExtra(MainActivity.KEY_NAME) ?: ""
        val nim = intent.getStringExtra(MainActivity.KEY_NIM) ?: ""
        val hobi = intent.getStringExtra(MainActivity.KEY_HOBI) ?: ""
        val quote = intent.getStringExtra(MainActivity.KEY_QUOTE) ?: ""

        edtName.setText(name)
        edtNim.setText(nim)
        edtHobi.setText(hobi)
        edtQuote.setText(quote)

        btnSave.setOnClickListener {
            val intent = Intent()
            intent.putExtra(MainActivity.KEY_NAME, edtName.text.toString())
            intent.putExtra(MainActivity.KEY_NIM, edtNim.text.toString())
            intent.putExtra(MainActivity.KEY_HOBI, edtHobi.text.toString())
            intent.putExtra(MainActivity.KEY_QUOTE, edtQuote.text.toString())
            setResult(Activity.RESULT_OK, intent)
            finish()
        }
    }
}

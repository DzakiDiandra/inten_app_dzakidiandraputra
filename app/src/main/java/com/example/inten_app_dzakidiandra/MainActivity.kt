package com.example.yourapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.inten_app_dzakidiandra.R


class MainActivity : AppCompatActivity() {

    companion object {
        const val KEY_NAME = "key_name"
        const val KEY_NIM = "key_nim"
        const val KEY_HOBI = "key_hobi"
        const val KEY_QUOTE = "key_quote"
        const val PREFS = "student_prefs"
    }

    lateinit var tvName: TextView
    lateinit var tvNim: TextView
    lateinit var btnEdit: Button
    lateinit var btnDetail: Button

    private val editLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data = result.data
            data?.let {
                val name = it.getStringExtra(KEY_NAME) ?: ""
                val nim = it.getStringExtra(KEY_NIM) ?: ""
                val hobi = it.getStringExtra(KEY_HOBI) ?: ""
                val quote = it.getStringExtra(KEY_QUOTE) ?: ""

                // Update UI (hanya nama dan NIM yang ditampilkan di main)
                updateProfileUI(name, nim)
                // Simpan ke prefs
                saveToPrefs(name, nim, hobi, quote)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvName = findViewById(R.id.tvName)
        tvNim = findViewById(R.id.tvNim)
        btnEdit = findViewById(R.id.btnEdit)
        btnDetail = findViewById(R.id.btnDetail)

        // Load saved data
        val prefs = getSharedPreferences(PREFS, MODE_PRIVATE)
        val name = prefs.getString(KEY_NAME, "Dzaki Diandra") ?: "Dzaki Diandra"
        val nim = prefs.getString(KEY_NIM, "24/535924/SV/24340") ?: "24/535924/SV/24340"

        updateProfileUI(name, nim)

        btnEdit.setOnClickListener {
            val intent = Intent(this, EditActivity::class.java)
            // kirim data sekarang ke edit
            intent.putExtra(KEY_NAME, tvName.text.toString())
            intent.putExtra(KEY_NIM, tvNim.text.toString().removePrefix("NIM: ").trim())

            val currentHobi = prefs.getString(KEY_HOBI, "Gaming, Music") ?: "Gaming, Music"
            val currentQuote = prefs.getString(KEY_QUOTE, "Stay hungry, stay foolish.") ?: "Stay hungry, stay foolish."
            intent.putExtra(KEY_HOBI, currentHobi)
            intent.putExtra(KEY_QUOTE, currentQuote)

            editLauncher.launch(intent)
        }

        btnDetail.setOnClickListener {
            val intent = Intent(this, DetailActivity::class.java)
            val prefs2 = getSharedPreferences(PREFS, MODE_PRIVATE)
            intent.putExtra(KEY_NAME, prefs2.getString(KEY_NAME, name))
            intent.putExtra(KEY_NIM, prefs2.getString(KEY_NIM, nim))
            intent.putExtra(KEY_HOBI, prefs2.getString(KEY_HOBI, "Gaming, Music"))
            intent.putExtra(KEY_QUOTE, prefs2.getString(KEY_QUOTE, "Stay hungry, stay foolish."))
            startActivity(intent)
        }
    }

    private fun updateProfileUI(name: String, nim: String) {
        tvName.text = name
        tvNim.text = "NIM: $nim"
    }

    private fun saveToPrefs(name: String, nim: String, hobi: String, quote: String) {
        val prefs = getSharedPreferences(PREFS, MODE_PRIVATE)
        prefs.edit()
            .putString(KEY_NAME, name)
            .putString(KEY_NIM, nim)
            .putString(KEY_HOBI, hobi)
            .putString(KEY_QUOTE, quote)
            .apply()
    }
}
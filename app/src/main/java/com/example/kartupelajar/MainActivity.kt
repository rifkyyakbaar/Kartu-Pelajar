package com.example.kartupelajar

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNama = findViewById<EditText>(R.id.etNama)
        val etNim = findViewById<EditText>(R.id.etNim)
        val spinnerProdi = findViewById<Spinner>(R.id.spinnerProdi)
        val rbLaki = findViewById<RadioButton>(R.id.rbLaki)
        val cbCoding = findViewById<CheckBox>(R.id.cbCoding)
        val cbDesain = findViewById<CheckBox>(R.id.cbDesain)
        val cbGame = findViewById<CheckBox>(R.id.cbGame)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        btnSubmit.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val nim = etNim.text.toString().trim()
            val prodi = spinnerProdi.selectedItem.toString()
            val gender = if (rbLaki.isChecked) "Laki-laki" else "Perempuan"

            val hobiList = mutableListOf<String>()
            if (cbCoding.isChecked) hobiList.add("Coding")
            if (cbDesain.isChecked) hobiList.add("Desain")
            if (cbGame.isChecked) hobiList.add("Game")
            val hobi = if (hobiList.isNotEmpty()) hobiList.joinToString(", ") else "Tidak ada"

            if (nama.isEmpty()) {
                etNama.error = "Nama tidak boleh kosong!"
                return@setOnClickListener
            }
            if (nim.isEmpty()) {
                etNim.error = "NIM tidak boleh kosong!"
                return@setOnClickListener
            }
            if (prodi == "Pilih Program Studi...") {
                Toast.makeText(this, "Pilih program studi terlebih dahulu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val dataMahasiswa = Mahasiswa(nama, nim, prodi, gender, hobi)

            val intent = Intent(this, ProfilActivity::class.java)
            intent.putExtra("DATA_MHS", dataMahasiswa)
            startActivity(intent)
        }
    }
}
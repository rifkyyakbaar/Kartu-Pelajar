package com.example.kartupelajar

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfilActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profil)

        val tvNama = findViewById<TextView>(R.id.tvNama)
        val tvNim = findViewById<TextView>(R.id.tvNim)
        val tvProdi = findViewById<TextView>(R.id.tvProdi)
        val tvGender = findViewById<TextView>(R.id.tvGender)
        val tvHobi = findViewById<TextView>(R.id.tvHobi)

        val mahasiswa = intent.getParcelableExtra<Mahasiswa>("DATA_MHS")

        if (mahasiswa != null) {
            tvNama.text = "Nama: ${mahasiswa.nama}"
            tvNim.text = "NIM: ${mahasiswa.nim}"
            tvProdi.text = "Prodi: ${mahasiswa.prodi}"
            tvGender.text = "Gender: ${mahasiswa.gender}"
            tvHobi.text = "Hobi: ${mahasiswa.hobi}"
        }
    }
}
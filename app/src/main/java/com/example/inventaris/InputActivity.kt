package com.example.inventaris

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.inventaris.database.BarangDao
import com.example.inventaris.model.Barang

class InputActivity : AppCompatActivity() {

    private lateinit var etNama: EditText
    private lateinit var etKategori: EditText
    private lateinit var etJumlah: EditText
    private lateinit var etDeskripsi: EditText
    private lateinit var btnSimpan: Button
    private lateinit var barangDao: BarangDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_input)

        supportActionBar?.title = "Tambah Barang"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        barangDao = BarangDao(this)

        etNama = findViewById(R.id.etNama)
        etKategori = findViewById(R.id.etKategori)
        etJumlah = findViewById(R.id.etJumlah)
        etDeskripsi = findViewById(R.id.etDeskripsi)
        btnSimpan = findViewById(R.id.btnSimpan)

        btnSimpan.setOnClickListener {
            simpanData()
        }
    }

    private fun simpanData() {
        val nama = etNama.text.toString().trim()
        val kategori = etKategori.text.toString().trim()
        val jumlahStr = etJumlah.text.toString().trim()
        val deskripsi = etDeskripsi.text.toString().trim()

        // Validasi input tidak boleh kosong
        if (nama.isEmpty()) {
            etNama.error = "Nama barang tidak boleh kosong"
            etNama.requestFocus()
            return
        }
        if (kategori.isEmpty()) {
            etKategori.error = "Kategori tidak boleh kosong"
            etKategori.requestFocus()
            return
        }
        if (jumlahStr.isEmpty()) {
            etJumlah.error = "Jumlah tidak boleh kosong"
            etJumlah.requestFocus()
            return
        }
        if (deskripsi.isEmpty()) {
            etDeskripsi.error = "Deskripsi tidak boleh kosong"
            etDeskripsi.requestFocus()
            return
        }

        val jumlah = jumlahStr.toIntOrNull()
        if (jumlah == null || jumlah <= 0) {
            etJumlah.error = "Jumlah harus berupa angka positif"
            etJumlah.requestFocus()
            return
        }

        val barang = Barang(
            nama = nama,
            kategori = kategori,
            jumlah = jumlah,
            deskripsi = deskripsi
        )

        val result = barangDao.insertBarang(barang)
        if (result > 0) {
            Toast.makeText(this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show()
            finish()
        } else {
            Toast.makeText(this, "Gagal menyimpan data.", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
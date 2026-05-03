package com.example.inventaris.database

import android.content.ContentValues
import android.content.Context
import com.example.inventaris.model.Barang

class BarangDao(context: Context) {

    private val dbHelper = DatabaseHelper(context)

    fun insertBarang(barang: Barang): Long {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DatabaseHelper.COL_NAMA, barang.nama)
            put(DatabaseHelper.COL_KATEGORI, barang.kategori)
            put(DatabaseHelper.COL_JUMLAH, barang.jumlah)
            put(DatabaseHelper.COL_DESKRIPSI, barang.deskripsi)
        }
        val result = db.insert(DatabaseHelper.TABLE_BARANG, null, values)
        db.close()
        return result
    }

    fun getAllBarang(): List<Barang> {
        val list = mutableListOf<Barang>()
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            DatabaseHelper.TABLE_BARANG,
            null, null, null, null, null,
            "${DatabaseHelper.COL_ID} DESC"
        )

        with(cursor) {
            while (moveToNext()) {
                val barang = Barang(
                    id = getInt(getColumnIndexOrThrow(DatabaseHelper.COL_ID)),
                    nama = getString(getColumnIndexOrThrow(DatabaseHelper.COL_NAMA)),
                    kategori = getString(getColumnIndexOrThrow(DatabaseHelper.COL_KATEGORI)),
                    jumlah = getInt(getColumnIndexOrThrow(DatabaseHelper.COL_JUMLAH)),
                    deskripsi = getString(getColumnIndexOrThrow(DatabaseHelper.COL_DESKRIPSI))
                )
                list.add(barang)
            }
            close()
        }
        db.close()
        return list
    }
}
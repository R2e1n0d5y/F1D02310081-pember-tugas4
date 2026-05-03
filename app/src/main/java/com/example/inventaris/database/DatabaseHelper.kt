package com.example.inventaris.database

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        const val DATABASE_NAME = "inventaris.db"
        const val DATABASE_VERSION = 1

        const val TABLE_BARANG = "barang"
        const val COL_ID = "id"
        const val COL_NAMA = "nama"
        const val COL_KATEGORI = "kategori"
        const val COL_JUMLAH = "jumlah"
        const val COL_DESKRIPSI = "deskripsi"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE $TABLE_BARANG (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_NAMA TEXT NOT NULL,
                $COL_KATEGORI TEXT NOT NULL,
                $COL_JUMLAH INTEGER NOT NULL,
                $COL_DESKRIPSI TEXT
            )
        """.trimIndent()
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_BARANG")
        onCreate(db)
    }
}
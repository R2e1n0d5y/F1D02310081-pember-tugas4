package com.example.inventaris.model

data class Barang(
    val id: Int = 0,
    val nama: String,
    val kategori: String,
    val jumlah: Int,
    val deskripsi: String
)

package com.example.inventaris.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.inventaris.R
import com.example.inventaris.model.Barang

class BarangAdapter(private val listBarang: List<Barang>) :
    RecyclerView.Adapter<BarangAdapter.BarangViewHolder>() {

    inner class BarangViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNama: TextView = itemView.findViewById(R.id.tvNama)
        val tvKategori: TextView = itemView.findViewById(R.id.tvKategori)
        val tvJumlah: TextView = itemView.findViewById(R.id.tvJumlah)
        val tvDeskripsi: TextView = itemView.findViewById(R.id.tvDeskripsi)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BarangViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_barang, parent, false)
        return BarangViewHolder(view)
    }

    override fun onBindViewHolder(holder: BarangViewHolder, position: Int) {
        val barang = listBarang[position]
        holder.tvNama.text = barang.nama
        holder.tvKategori.text = "Kategori: ${barang.kategori}"
        holder.tvJumlah.text = "Jumlah: ${barang.jumlah} pcs"
        holder.tvDeskripsi.text = barang.deskripsi
    }

    override fun getItemCount(): Int = listBarang.size
}
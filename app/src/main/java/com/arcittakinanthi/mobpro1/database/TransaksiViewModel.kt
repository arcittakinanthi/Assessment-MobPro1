package com.arcittakinanthi.mobpro1.database

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.arcittakinanthi.mobpro1.model.Transaksi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class TransaksiViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getDatabase(application).transaksiDao()
    val allTransaksi = dao.getAllTransaksi()

    fun insert(nama: String, nominal: String, kategori: String) {
        viewModelScope.launch {
            dao.insert(
                Transaksi(
                    nama = nama,
                    nominal = nominal,
                    kategori = kategori
                )
            )
        }
    }

    fun update(id: Int, nama: String, nominal: String, kategori: String) {
        val transaksi = Transaksi(
            id = id,
            nama = nama,
            nominal = nominal,
            kategori = kategori
        )

        viewModelScope.launch(Dispatchers.IO) {
            dao.update(transaksi)
        }
    }

    fun delete(transaksi: Transaksi) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.deleteById(transaksi.id)
        }
    }
}
package com.arcittakinanthi.mobpro1.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.arcittakinanthi.mobpro1.model.Transaksi
import kotlinx.coroutines.flow.Flow

@Dao
interface TransaksiDao {

    @Insert
    suspend fun insert(transaksi: Transaksi)

    @Update
    suspend fun update(transaksi: Transaksi)

    @Query("SELECT * FROM transaksi ORDER BY id DESC")
    fun getAllTransaksi(): Flow<List<Transaksi>>

    @Query("DELETE FROM transaksi WHERE id = :id")
    suspend fun deleteById(id: Int)
}
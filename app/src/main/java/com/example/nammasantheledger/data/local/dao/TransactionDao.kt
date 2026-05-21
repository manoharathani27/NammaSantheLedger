package com.example.nammasantheledger.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.nammasantheledger.data.local.entity.Transaction

@Dao
interface TransactionDao {

    @Insert
    suspend fun insertTransaction(
        transaction: Transaction
    )

    @Query(
        "SELECT * FROM transactions WHERE customerId = :customerId ORDER BY id DESC"
    )
    fun getTransactionsByCustomer(
        customerId: Int
    ): LiveData<List<Transaction>>
}


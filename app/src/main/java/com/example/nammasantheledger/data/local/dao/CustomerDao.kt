package com.example.nammasantheledger.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.nammasantheledger.data.local.entity.Customer

@Dao
interface CustomerDao {

    @Insert
    suspend fun insertCustomer(customer: Customer)

    @Delete
    suspend fun deleteCustomer(customer: Customer)

    @Query("SELECT * FROM customers")
    fun getAllCustomers(): LiveData<List<Customer>>

    @Query(
        "UPDATE customers SET balance = :balance WHERE id = :customerId"
    )
    suspend fun updateBalance(
        customerId: Int,
        balance: Double
    )
}


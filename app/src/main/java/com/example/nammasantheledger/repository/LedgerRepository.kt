package com.example.nammasantheledger.repository

import androidx.lifecycle.LiveData
import com.example.nammasantheledger.data.local.dao.CustomerDao
import com.example.nammasantheledger.data.local.dao.TransactionDao
import com.example.nammasantheledger.data.local.entity.Customer
import com.example.nammasantheledger.data.local.entity.Transaction

class LedgerRepository(
    private val customerDao: CustomerDao,
    private val transactionDao: TransactionDao
) {

    fun getAllCustomers(): LiveData<List<Customer>> {

        return customerDao.getAllCustomers()
    }

    suspend fun insertCustomer(customer: Customer) {

        customerDao.insertCustomer(customer)
    }

    suspend fun deleteCustomer(customer: Customer) {

        customerDao.deleteCustomer(customer)
    }

    suspend fun insertTransaction(
        transaction: Transaction
    ) {

        transactionDao.insertTransaction(transaction)
    }

    fun getTransactionsByCustomer(
        customerId: Int
    ): LiveData<List<Transaction>> {

        return transactionDao.getTransactionsByCustomer(
            customerId
        )
    }

    suspend fun updateBalance(
        customerId: Int,
        balance: Double
    ) {

        customerDao.updateBalance(
            customerId,
            balance
        )
    }
}


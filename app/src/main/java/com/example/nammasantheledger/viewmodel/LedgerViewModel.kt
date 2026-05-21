package com.example.nammasantheledger.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.nammasantheledger.data.local.LedgerDatabase
import com.example.nammasantheledger.data.local.entity.Customer
import com.example.nammasantheledger.data.local.entity.Transaction
import com.example.nammasantheledger.repository.LedgerRepository
import kotlinx.coroutines.launch

class LedgerViewModel(application: Application)
    : AndroidViewModel(application) {

    private val repository: LedgerRepository

    val allCustomers: LiveData<List<Customer>>

    init {

        val db = LedgerDatabase.getDatabase(application)

        repository = LedgerRepository(
            db.customerDao(),
            db.transactionDao()
        )

        allCustomers = repository.getAllCustomers()
    }

    fun addCustomer(customer: Customer) {

        viewModelScope.launch {

            repository.insertCustomer(customer)
        }
    }

    fun deleteCustomer(customer: Customer) {

        viewModelScope.launch {

            repository.deleteCustomer(customer)
        }
    }

    fun addTransaction(transaction: Transaction) {

        viewModelScope.launch {

            repository.insertTransaction(transaction)
        }
    }

    fun getTransactionsByCustomer(
        customerId: Int
    ): LiveData<List<Transaction>> {

        return repository.getTransactionsByCustomer(
            customerId
        )
    }

    fun updateBalance(
        customerId: Int,
        balance: Double
    ) {

        viewModelScope.launch {

            repository.updateBalance(
                customerId,
                balance
            )
        }
    }
}

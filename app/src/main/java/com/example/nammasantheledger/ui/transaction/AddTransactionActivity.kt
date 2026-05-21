package com.example.nammasantheledger.ui.transaction

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.nammasantheledger.data.local.entity.Transaction
import com.example.nammasantheledger.databinding.ActivityAddTransactionBinding
import com.example.nammasantheledger.viewmodel.LedgerViewModel

class AddTransactionActivity : AppCompatActivity() {

    private lateinit var binding:
            ActivityAddTransactionBinding

    private val viewModel: LedgerViewModel by viewModels()

    private lateinit var adapter: TransactionAdapter

    private var transactionType = "GIVEN"

    private var customerId = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding =
            ActivityAddTransactionBinding.inflate(layoutInflater)

        setContentView(binding.root)

        customerId =
            intent.getIntExtra("customerId", 0)

        adapter = TransactionAdapter()

        binding.recyclerTransactions.layoutManager =
            LinearLayoutManager(this)

        binding.recyclerTransactions.adapter = adapter

        viewModel.getTransactionsByCustomer(
            customerId
        ).observe(this) {

            adapter.submitList(it)
        }

        binding.btnGiven.setOnClickListener {

            transactionType = "GIVEN"

            Toast.makeText(
                this,
                "Selected GIVEN",
                Toast.LENGTH_SHORT
            ).show()
        }

        binding.btnTaken.setOnClickListener {

            transactionType = "TAKEN"

            Toast.makeText(
                this,
                "Selected TAKEN",
                Toast.LENGTH_SHORT
            ).show()
        }

        binding.btnSaveTransaction.setOnClickListener {

            val amountText =
                binding.etAmount.text.toString()

            val note =
                binding.etNote.text.toString()

            if (amountText.isEmpty()) {

                Toast.makeText(
                    this,
                    "Enter amount",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val amount = amountText.toDouble()

                val transaction = Transaction(
                    customerId = customerId,
                    amount = amount,
                    type = transactionType,
                    note = note,
                    date = System.currentTimeMillis()
                )

                viewModel.addTransaction(transaction)

                var currentBalance = 0.0

                viewModel.allCustomers.value?.forEach {

                    if (it.id == customerId) {

                        currentBalance = it.balance
                    }
                }

                val updatedBalance = if (
                    transactionType == "GIVEN"
                ) {

                    currentBalance + amount

                } else {

                    currentBalance - amount
                }

                viewModel.updateBalance(
                    customerId,
                    updatedBalance
                )

                Toast.makeText(
                    this,
                    "Transaction Saved",
                    Toast.LENGTH_SHORT
                ).show()

                binding.etAmount.text.clear()

                binding.etNote.text.clear()
            }
        }
    }
}


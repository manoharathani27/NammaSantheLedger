package com.example.nammasantheledger.ui.customer

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.nammasantheledger.databinding.ActivityCustomerListBinding
import com.example.nammasantheledger.ui.transaction.AddTransactionActivity
import com.example.nammasantheledger.viewmodel.LedgerViewModel

class CustomerListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCustomerListBinding

    private lateinit var adapter: CustomerAdapter

    private val viewModel: LedgerViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding =
            ActivityCustomerListBinding.inflate(layoutInflater)

        setContentView(binding.root)

        adapter = CustomerAdapter(

            onClick = { customer ->

                val intent = Intent(
                    this,
                    AddTransactionActivity::class.java
                )

                intent.putExtra(
                    "customerId",
                    customer.id
                )

                startActivity(intent)
            },

            onLongClick = { customer ->

                viewModel.deleteCustomer(customer)

                Toast.makeText(
                    this,
                    "Customer Deleted",
                    Toast.LENGTH_SHORT
                ).show()
            }
        )

        binding.recyclerCustomers.layoutManager =
            LinearLayoutManager(this)

        binding.recyclerCustomers.adapter = adapter

        viewModel.allCustomers.observe(this) {

            adapter.submitList(it)
        }
    }
}


package com.example.nammasantheledger.ui.summary

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.nammasantheledger.databinding.ActivitySummaryBinding
import com.example.nammasantheledger.viewmodel.LedgerViewModel

class SummaryActivity : AppCompatActivity() {

    private lateinit var binding:
            ActivitySummaryBinding

    private val viewModel: LedgerViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding =
            ActivitySummaryBinding.inflate(layoutInflater)

        setContentView(binding.root)

        viewModel.allCustomers.observe(this) {

            val totalCustomers = it.size

            var totalBalance = 0.0

            it.forEach { customer ->

                totalBalance += customer.balance
            }

            binding.tvTotalCustomers.text =
                "Total Customers: $totalCustomers"

            binding.tvFinalBalance.text =
                "Overall Balance: ₹$totalBalance"
        }
    }
}

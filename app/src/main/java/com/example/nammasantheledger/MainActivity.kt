package com.example.nammasantheledger

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.nammasantheledger.databinding.ActivityMainBinding
import com.example.nammasantheledger.ui.customer.AddCustomerActivity
import com.example.nammasantheledger.ui.customer.CustomerListActivity
import com.example.nammasantheledger.ui.summary.SummaryActivity

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding =
            ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        binding.btnAddCustomer.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    AddCustomerActivity::class.java
                )
            )
        }

        binding.btnViewCustomers.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    CustomerListActivity::class.java
                )
            )
        }

        binding.btnSummary.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    SummaryActivity::class.java
                )
            )
        }
    }
}

package com.example.nammasantheledger.ui.customer

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.nammasantheledger.data.local.entity.Customer
import com.example.nammasantheledger.databinding.ActivityAddCustomerBinding
import com.example.nammasantheledger.viewmodel.LedgerViewModel

class AddCustomerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddCustomerBinding

    private val viewModel: LedgerViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAddCustomerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSave.setOnClickListener {

            val name = binding.etCustomerName.text.toString().trim()

            val phone = binding.etPhone.text.toString().trim()

            if (name.isEmpty() || phone.isEmpty()) {

                Toast.makeText(
                    this,
                    "Enter all details",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val customer = Customer(
                    name = name,
                    phone = phone
                )

                viewModel.addCustomer(customer)

                Toast.makeText(
                    this,
                    "Customer Saved",
                    Toast.LENGTH_SHORT
                ).show()

                finish()
            }
        }
    }
}


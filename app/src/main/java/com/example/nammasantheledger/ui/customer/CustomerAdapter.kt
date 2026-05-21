package com.example.nammasantheledger.ui.customer

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.nammasantheledger.data.local.entity.Customer
import com.example.nammasantheledger.databinding.ItemCustomerBinding

class CustomerAdapter(
    private val onClick: (Customer) -> Unit,
    private val onLongClick: (Customer) -> Unit
) : RecyclerView.Adapter<CustomerAdapter.CustomerViewHolder>() {

    private var customerList = listOf<Customer>()

    inner class CustomerViewHolder(
        val binding: ItemCustomerBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CustomerViewHolder {

        val binding = ItemCustomerBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return CustomerViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: CustomerViewHolder,
        position: Int
    ) {

        val customer = customerList[position]

        holder.binding.tvName.text = customer.name

        holder.binding.tvPhone.text = customer.phone

        holder.binding.tvBalance.text =
            "Balance: ₹${customer.balance}"

        holder.itemView.setOnClickListener {

            onClick(customer)
        }

        holder.itemView.setOnLongClickListener {

            onLongClick(customer)

            true
        }
    }

    override fun getItemCount(): Int {

        return customerList.size
    }

    fun submitList(newList: List<Customer>) {

        customerList = newList

        notifyDataSetChanged()
    }
}


package com.example.nammasantheledger.ui.transaction

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.nammasantheledger.data.local.entity.Transaction
import com.example.nammasantheledger.databinding.ItemTransactionBinding

class TransactionAdapter :
    RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder>() {

    private var transactionList = listOf<Transaction>()

    inner class TransactionViewHolder(
        val binding: ItemTransactionBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TransactionViewHolder {

        val binding = ItemTransactionBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return TransactionViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: TransactionViewHolder,
        position: Int
    ) {

        val transaction = transactionList[position]

        holder.binding.tvType.text = transaction.type

        holder.binding.tvAmount.text =
            "₹${transaction.amount}"

        holder.binding.tvNote.text = transaction.note
    }

    override fun getItemCount(): Int {

        return transactionList.size
    }

    fun submitList(newList: List<Transaction>) {

        transactionList = newList

        notifyDataSetChanged()
    }
}


package com.swimming.pool.customers.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.R
import com.swimming.pool.data.Address

class AddressAdapter(private val addressList: MutableList<Address>, private val onEditClick: (Address, Int) -> Unit,
    private val onDeleteClick: (Address, Int) -> Unit) : RecyclerView.Adapter<AddressAdapter.AddressViewHolder>() {

    inner class AddressViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvUserName: TextView = itemView.findViewById(R.id.tvUserName)
        val tvBuilding: TextView = itemView.findViewById(R.id.tvBuilding)
        val tvStreet: TextView = itemView.findViewById(R.id.tvStreet)
        val tvCity: TextView = itemView.findViewById(R.id.tvCity)
        val tvState: TextView = itemView.findViewById(R.id.tvState)
        val tvPincode: TextView = itemView.findViewById(R.id.tvPincode)
        val tvMobile: TextView = itemView.findViewById(R.id.tvMobile)
        val tvWorkPlace: TextView = itemView.findViewById(R.id.tvWorkPlace)
        val btnEdit: Button = itemView.findViewById(R.id.btnEdit)
        val btnDelete: Button = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AddressViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_address, parent, false)
        return AddressViewHolder(view)
    }

    override fun onBindViewHolder(holder: AddressViewHolder, position: Int) {

        val address = addressList[position]

        holder.tvUserName.text = address.userName
        holder.tvBuilding.text = address.building
        holder.tvStreet.text = address.street
        holder.tvCity.text = address.city
        holder.tvState.text = address.state
        holder.tvPincode.text = address.pincode
        holder.tvMobile.text = address.mobile
        holder.tvWorkPlace.text = address.workPlace

        holder.btnEdit.setOnClickListener {
            onEditClick(address, position)
        }

        holder.btnDelete.setOnClickListener {

            onDeleteClick(address, position)
        }
    }

    override fun getItemCount(): Int = addressList.size

    // Optional → for delete update
    fun removeItem(position: Int) {
        addressList.removeAt(position)
        notifyItemRemoved(position)
    }

    // Optional → for edit update
    fun updateItem(position: Int, newAddress: Address) {
        addressList[position] = newAddress
        notifyItemChanged(position)
    }
}

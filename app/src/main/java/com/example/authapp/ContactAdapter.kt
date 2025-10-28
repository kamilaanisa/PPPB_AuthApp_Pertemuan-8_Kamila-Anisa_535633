package com.example.authapp

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.authapp.databinding.ActivityItemContactBinding
//import com.example.authapp.databinding.ItemContactBinding

class ContactAdapter(private val contacts: List<Contact>) :
    RecyclerView.Adapter<ContactAdapter.ContactViewHolder>() {

    inner class ContactViewHolder(private val binding: ActivityItemContactBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(contact: Contact) {
            binding.txtName.text = contact.name
            binding.txtEmail.text = contact.email
            binding.txtPhone.text = contact.phone

            // Button Edit (belum berfungsi, hanya toast)
            binding.btnEdit.setOnClickListener {
                Toast.makeText(
                    binding.root.context,
                    "Edit ${contact.name}",
                    Toast.LENGTH_SHORT
                ).show()
            }

            // Button Delete (belum berfungsi, hanya toast)
            binding.btnDelete.setOnClickListener {
                Toast.makeText(
                    binding.root.context,
                    "Delete ${contact.name}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactViewHolder {
        val binding = ActivityItemContactBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ContactViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ContactViewHolder, position: Int) {
        holder.bind(contacts[position])
    }

    override fun getItemCount(): Int = contacts.size
}
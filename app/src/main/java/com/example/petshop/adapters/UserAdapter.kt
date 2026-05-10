package com.example.petshop.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.petshop.R
import com.example.petshop.models.User

class UserAdapter(
    private var list: MutableList<User>,
    private val onDelete: (Int) -> Unit,
    private val onEdit: (User) -> Unit
) : RecyclerView.Adapter<UserAdapter.VH>() {

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val name = v.findViewById<TextView>(R.id.txtName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_user, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val u = list[position]
        holder.name.text = u.name

        holder.itemView.setOnClickListener {
            onDelete(u.id)
        }
    }

    override fun getItemCount() = list.size

    fun updateList(newList: MutableList<User>) {
        list = newList
        notifyDataSetChanged()
    }
}
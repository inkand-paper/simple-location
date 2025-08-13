package com.example.locationapp

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.locationapp.databinding.ItemUserBinding

class UserAdapter(private val userList: List<User>) :
    RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    inner class UserViewHolder(val binding: ItemUserBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val binding = ItemUserBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = userList[position]
        holder.binding.tvName.text = user.name
        holder.binding.tvEmail.text = user.email
        holder.binding.locationIcon.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, MapActivity::class.java)

            val lat = user.location.latitude
            val lng = user.location.longitude

            intent.putExtra("latitude", lat)
            intent.putExtra("longitude", lng)
            intent.putExtra("name", user.name)
            context.startActivity(intent)
        }


    }

    override fun getItemCount() = userList.size
}
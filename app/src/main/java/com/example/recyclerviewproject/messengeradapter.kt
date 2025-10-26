package com.example.recyclerviewproject

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclerviewproject.databinding.MessagelistBinding
import com.example.recyclerviewproject.databinding.ProfilelistBinding

class messengeradapter (private val messengerList: List<messengerlistmodel>) :
    RecyclerView.Adapter<messengeradapter.MessengerViewHolder>() {
    inner class MessengerViewHolder(val binding: MessagelistBinding) : RecyclerView.ViewHolder(binding.root) {

    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): messengeradapter.MessengerViewHolder {
        val binding = MessagelistBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MessengerViewHolder(binding)

    }

    override fun onBindViewHolder(
        holder: messengeradapter.MessengerViewHolder,
        position: Int
    ) {
        val messenger =messengerList[position]
        holder.binding.messengerlistName.text = (messenger.messengerlistName)
        holder.binding.messengerlistsubtext.text = (messenger.messengerlistsubtext)
        holder.binding.circleImageViewtwo.setImageResource (messenger.messengerlistimage)
    }

    override fun getItemCount(): Int {
        return messengerList.size
    }
}
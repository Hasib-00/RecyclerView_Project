package com.example.recyclerviewproject

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclerviewproject.databinding.ProfilelistBinding

class profileadapter(private val profileList: List<profilemodel>) :
    RecyclerView.Adapter<profileadapter.FlagViewHolder>() {


    inner class FlagViewHolder(val binding: ProfilelistBinding) : RecyclerView.ViewHolder(binding.root) {
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FlagViewHolder {
        val binding = ProfilelistBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FlagViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FlagViewHolder, position: Int) {
        val profile =profileList[position]
        holder.binding.circleTextName.text = (profile.circleProfilename)
        holder.binding.circleImageView.setImageResource(profile.circleprofileimage)

    }

    override fun getItemCount(): Int {
        return profileList.size
    }


}
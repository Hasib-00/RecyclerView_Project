package com.example.recyclerviewproject

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclerviewproject.databinding.ProfilelistBinding

class profileadapter(private val profileList: List<profilemodel>) :
    RecyclerView.Adapter<profileadapter.ProfileViewHolder>() {


    inner class ProfileViewHolder(val binding: ProfilelistBinding) : RecyclerView.ViewHolder(binding.root) {
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProfileViewHolder {
        val binding = ProfilelistBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ProfileViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProfileViewHolder, position: Int) {
        val profile =profileList[position]
        holder.binding.circleTextName.text = (profile.circleProfilename)
        holder.binding.circleImageView.setImageResource(profile.circleprofileimage)

    }

    override fun getItemCount(): Int {
        return profileList.size
    }


}
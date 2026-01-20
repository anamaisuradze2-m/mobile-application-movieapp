package com.example.afinal

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.afinal.api.CastItem
import com.example.afinal.databinding.ItemCastBinding

class CastAdapter(private val castList: List<CastItem>) :
    RecyclerView.Adapter<CastAdapter.CastViewHolder>() {

    inner class CastViewHolder(val binding: ItemCastBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CastViewHolder {
        val binding = ItemCastBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CastViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CastViewHolder, position: Int) {
        val actor = castList[position]
        holder.binding.castName.text = actor.name
        
        Glide.with(holder.binding.castImage.context)
            .load(actor.getProfileUrl())
            .placeholder(R.drawable.ic_launcher_background)
            .into(holder.binding.castImage)
    }

    override fun getItemCount(): Int = castList.size
}

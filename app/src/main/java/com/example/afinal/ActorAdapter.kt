package com.example.afinal

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.afinal.data.Actor
import com.example.afinal.databinding.ItemActorBinding

class ActorAdapter(
    private val actors: List<Actor>
) : RecyclerView.Adapter<ActorAdapter.ActorViewHolder>() {

    inner class ActorViewHolder(val binding: ItemActorBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ActorViewHolder(ItemActorBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ActorViewHolder, position: Int) {
        val actor = actors[position]
        holder.binding.actorName.text = actor.name
        Glide.with(holder.binding.actorImage.context)
            .load(actor.profileUrl)
            .placeholder(R.drawable.placeholder)
            .into(holder.binding.actorImage)
    }

    override fun getItemCount() = actors.size
}

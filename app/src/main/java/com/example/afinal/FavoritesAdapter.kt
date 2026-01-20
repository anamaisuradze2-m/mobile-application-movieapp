package com.example.afinal

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.afinal.data.Movie
import com.example.afinal.databinding.ItemMovieBinding

class FavoritesAdapter(private val onDeleteClick: (Movie) -> Unit) :
    RecyclerView.Adapter<FavoritesAdapter.FavViewHolder>() {

    private val items = mutableListOf<Movie>()

    inner class FavViewHolder(val binding: ItemMovieBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        FavViewHolder(ItemMovieBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: FavViewHolder, position: Int) {
        val movie = items[position]
        holder.binding.movieTitle.text = movie.title
        holder.binding.movieGenre.text = movie.genre
        holder.binding.movieStars.rating = movie.rating

        Glide.with(holder.binding.moviePoster.context)
            .load(movie.posterUrl)
            .placeholder(R.drawable.placeholder)
            .into(holder.binding.moviePoster)



        holder.binding.btnDeletee.visibility = View.VISIBLE
        holder.binding.btnDeletee.setOnClickListener { onDeleteClick(movie) }
    }

    override fun getItemCount() = items.size

    fun submitList(list: List<Movie>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }
}

package com.example.afinal

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.afinal.data.Movie
import com.example.afinal.databinding.ItemFavoriteMovieBinding

class MovieAdapter(
    private val movies: List<Movie>,
    private val onClick: (Movie) -> Unit
) : RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {

    inner class MovieViewHolder(val binding: ItemFavoriteMovieBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        MovieViewHolder(ItemFavoriteMovieBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        val movie = movies[position]

        holder.binding.movieTitle.text = movie.title

        holder.binding.movieStars.rating = movie.rating

        Glide.with(holder.binding.moviePoster.context)
            .load(movie.posterUrl)
            .placeholder(R.drawable.placeholder)
            .into(holder.binding.moviePoster)

        holder.binding.root.setOnClickListener { onClick(movie) }


        holder.binding.btnDeletee.visibility = View.GONE
    }

    override fun getItemCount() = movies.size
}

package com.example.afinal

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.example.afinal.api.MovieApi
import com.example.afinal.data.Movie
import com.example.afinal.databinding.FragmentHomeBinding
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val moviesList = mutableListOf<Movie>()
    private lateinit var movieAdapter: MovieAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ) = FragmentHomeBinding.inflate(inflater, container, false).also { _binding = it }.root

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        movieAdapter = MovieAdapter(moviesList) { movie ->
            (requireActivity() as MainActivity).openMovieDetails(movie)
        }

        binding.popularMoviesRecyclerView.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.popularMoviesRecyclerView.adapter = movieAdapter


        binding.btnfavorite.setOnClickListener {
            (requireActivity() as MainActivity).openFavorites()
        }

        fetchMovies()
    }

    private fun fetchMovies() {
            viewLifecycleOwner.lifecycleScope.launch {
                try {
                    val api = MovieApi.create()
                    val response = api.getPopularMovies()
                    val fetchedMovies = response.results.map { it.toMovie() }

                    if (fetchedMovies.isNotEmpty()) {

                        val randomBannerMovie = fetchedMovies.random()

                        // Populate Banner with the random movie
                        binding.movieTitle.text = randomBannerMovie.title
                        binding.movieGenre.text = randomBannerMovie.genre
                        binding.movieStars.rating = randomBannerMovie.rating

                        Glide.with(this@HomeFragment)
                            .load(randomBannerMovie.posterUrl)
                            .placeholder(R.drawable.placeholder)
                            .into(binding.movieBanner)


                        val openDetails = View.OnClickListener {
                            (requireActivity() as MainActivity).openMovieDetails(randomBannerMovie)
                        }
                        binding.bannerCard.setOnClickListener(openDetails)
                        binding.movieTitle.setOnClickListener(openDetails)
                        binding.playButton.setOnClickListener(openDetails)


                        moviesList.clear()
                        moviesList.addAll(fetchedMovies)
                        movieAdapter.notifyDataSetChanged()
                    }
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(context, "API Error: Check Key/Internet", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

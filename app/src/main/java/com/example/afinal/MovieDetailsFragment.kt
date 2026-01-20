package com.example.afinal

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.example.afinal.api.MovieApi
import com.example.afinal.data.Movie
import com.example.afinal.databinding.FragmentMovieDetailsBinding
import kotlinx.coroutines.launch

class MovieDetailsFragment : Fragment() {

    private var _binding: FragmentMovieDetailsBinding? = null
    private val binding get() = _binding!!
    private lateinit var movie: Movie
    private val api = MovieApi.create()

    companion object {
        private const val ARG_MOVIE = "movie"
        fun newInstance(movie: Movie) = MovieDetailsFragment().apply {
            arguments = Bundle().apply { putParcelable(ARG_MOVIE, movie) }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        movie = requireArguments().getParcelable(ARG_MOVIE)!!
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?) =
        FragmentMovieDetailsBinding.inflate(inflater, container, false).also { _binding = it }.root

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val mainActivity = activity as MainActivity


        binding.movieTitle.text = movie.title
        binding.movieGenreDuration.text = movie.genre
        binding.movieStars.rating = movie.rating
        binding.synopsisText.text = movie.synopsis

        Glide.with(requireContext())
            .load(movie.posterUrl)
            .placeholder(R.drawable.placeholder)
            .into(binding.moviePoster)

        updateFavoriteButtonState(mainActivity.favoritesList.contains(movie))


        fetchAdditionalDetails()

        binding.favoriteButton.setOnClickListener {
            if (!mainActivity.favoritesList.contains(movie)) {
                mainActivity.favoritesList.add(movie)
                updateFavoriteButtonState(true)
            } else {
                mainActivity.favoritesList.remove(movie)
                updateFavoriteButtonState(false)
            }
        }

        binding.backButton.setOnClickListener { parentFragmentManager.popBackStack() }
    }

    private fun fetchAdditionalDetails() {
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                // 1. Fetch Cast
                val creditsResponse = api.getMovieCredits(movie.id)
                binding.castRecyclerView.layoutManager = 
                    LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
                binding.castRecyclerView.adapter = CastAdapter(creditsResponse.cast)

                // 2. Fetch Similar Movies
                val similarResponse = api.getSimilarMovies(movie.id)
                val similarMovies = similarResponse.results.map { it.toMovie() }
                
                binding.similarMoviesRecyclerView.layoutManager = 
                    LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
                binding.similarMoviesRecyclerView.adapter = MovieAdapter(similarMovies) { selectedMovie ->
                    (activity as MainActivity).openMovieDetails(selectedMovie)
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    private fun updateFavoriteButtonState(isFavorite: Boolean) {
        if (isFavorite) {
            binding.favoriteButton.setImageResource(android.R.drawable.btn_star_big_on)
            binding.favoriteButton.setColorFilter(Color.YELLOW)
        } else {
            binding.favoriteButton.setImageResource(android.R.drawable.btn_star_big_off)
            binding.favoriteButton.setColorFilter(Color.GRAY)
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}

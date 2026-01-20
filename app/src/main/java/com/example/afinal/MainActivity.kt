package com.example.afinal

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.afinal.data.Movie
import com.example.afinal.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    val favoritesList = mutableListOf<Movie>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(binding.fragmentContainer.id, HomeFragment())
                .commit()
        }
    }

    fun openMovieDetails(movie: Movie) {
        val fragment = MovieDetailsFragment.newInstance(movie)
        supportFragmentManager.beginTransaction()
            .replace(binding.fragmentContainer.id, fragment)
            .addToBackStack(null)
            .commit()
    }

    fun openFavorites() {
        supportFragmentManager.beginTransaction()
            .replace(binding.fragmentContainer.id, FavoritesFragment())
            .addToBackStack(null)
            .commit()
    }
}

package com.example.afinal.api

import com.example.afinal.data.Movie

data class MovieResponse(
    val results: List<MovieItem>
)

data class MovieItem(
    val id: Int,
    val title: String,
    val poster_path: String?,
    val vote_average: Float,
    val overview: String?
) {
    fun toMovie(): Movie {
        return Movie(
            id = id,
            title = title,
            genre = "N/A",
            posterUrl = "https://image.tmdb.org/t/p/w500$poster_path",
            rating = vote_average / 2,
            synopsis = overview ?: ""
        )
    }
}

data class CreditsResponse(
    val id: Int,
    val cast: List<CastItem>
)

data class CastItem(
    val id: Int,
    val name: String,
    val profile_path: String?
) {
    fun getProfileUrl(): String {
        return if (profile_path != null) "https://image.tmdb.org/t/p/w185$profile_path" else ""
    }
}

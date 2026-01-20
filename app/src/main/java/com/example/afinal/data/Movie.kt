package com.example.afinal.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Movie(
    val id: Int,
    val title: String,
    val genre: String = "N/A",
    val posterUrl: String,
    val rating: Float,
    val synopsis: String = ""
) : Parcelable

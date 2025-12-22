package com.example.lab_week_12

import com.squareup.moshi.Json

data class Movie(
    val id: Int,
    val title: String,
    @Json(name = "release_date") val releaseDate: String?,
    val popularity: Double,
    @Json(name = "poster_path") val posterPath: String?
)
package com.example.lab_week_12

import retrofit2.http.GET
import retrofit2.http.Header

interface MovieService {
    @GET("movie/popular")
    suspend fun getPopularMovies(
        @Header("Authorization") authorization: String
    ): PopularMoviesResponse
}
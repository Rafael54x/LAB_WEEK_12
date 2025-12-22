package com.example.lab_week_12

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class MovieRepository(private val movieService: MovieService) {
    private val apiKey = "eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiI5OGIzZGQyOGZiZmQ3MWE1ZWY1YTkyM2JjNGJjNzM3YyIsIm5iZiI6MTcxNjEzNzI5Ni43ODIsInN1YiI6IjY2NGEyZDUwMTMxY2Y2YzE2ODdjYWZiMyIsInNjb3BlcyI6WyJhcGlfcmVhZCJdLCJ2ZXJzaW9uIjoxfQ.Z2OZzu5dvFRvnuS1GjamP09SSFsUEsdYKgIMyFKVuOo"

    fun fetchMovies(): Flow<List<Movie>> {
        return flow {
            emit(movieService.getPopularMovies("Bearer $apiKey").results
                .sortedByDescending { it.popularity })
        }.flowOn(Dispatchers.IO)
    }
}
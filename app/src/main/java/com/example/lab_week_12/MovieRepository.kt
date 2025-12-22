package com.example.lab_week_12

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData

class MovieRepository(private val movieService: MovieService) {
    private val apiKey = "eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiI5OGIzZGQyOGZiZmQ3MWE1ZWY1YTkyM2JjNGJjNzM3YyIsIm5iZiI6MTcxNjEzNzI5Ni43ODIsInN1YiI6IjY2NGEyZDUwMTMxY2Y2YzE2ODdjYWZiMyIsInNjb3BlcyI6WyJhcGlfcmVhZCJdLCJ2ZXJzaW9uIjoxfQ.Z2OZzu5dvFRvnuS1GjamP09SSFsUEsdYKgIMyFKVuOo"

    private val movieLiveData = MutableLiveData<List<Movie>>()
    val movies: LiveData<List<Movie>>
        get() = movieLiveData

    private val errorLiveData = MutableLiveData<String>()
    val error: LiveData<String>
        get() = errorLiveData

    suspend fun fetchMovies() {
        try {
            val popularMovies = movieService.getPopularMovies("Bearer $apiKey")
            movieLiveData.postValue(popularMovies.results)
        } catch (exception: Exception) {
            errorLiveData.postValue("An error occurred: ${exception.message}")
        }
    }
}
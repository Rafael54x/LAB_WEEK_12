package com.example.lab_week_12

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class MovieAdapter : RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {
    private val movies = mutableListOf<Movie>()

    fun addMovies(newMovies: List<Movie>) {
        movies.clear()
        movies.addAll(newMovies)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_movie, parent, false)
        return MovieViewHolder(view)
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        holder.bind(movies[position])
    }

    override fun getItemCount() = movies.size

    class MovieViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val posterImage: ImageView = itemView.findViewById(R.id.movie_poster)
        private val titleText: TextView = itemView.findViewById(R.id.movie_title)
        private val dateText: TextView = itemView.findViewById(R.id.movie_date)

        fun bind(movie: Movie) {
            titleText.text = movie.title
            dateText.text = movie.releaseDate
            
            Log.d("MovieAdapter", "Poster path: ${movie.posterPath}")
            
            if (!movie.posterPath.isNullOrEmpty()) {
                val posterUrl = "https://image.tmdb.org/t/p/w500${movie.posterPath}"
                Log.d("MovieAdapter", "Loading image: $posterUrl")
                Glide.with(itemView.context)
                    .load(posterUrl)
                    .into(posterImage)
            }
        }
    }
}
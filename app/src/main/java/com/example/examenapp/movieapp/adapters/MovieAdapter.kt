package com.example.examenapp.movieapp.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.examenapp.movieapp.R
import com.example.examenapp.movieapp.data.models.Movie
import com.example.examenapp.movieapp.databinding.ItemMovieBinding
import com.squareup.picasso.Picasso

// Define a type alias for the click listener function
typealias OnMovieClickListener = (Movie) -> Unit

class MovieAdapter(
    private var movieList: List<Movie>,
    private val listener: OnMovieClickListener
) : RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {

    // View Holder definition using ViewBinding
    inner class MovieViewHolder(private val binding: ItemMovieBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(movie: Movie) {
            binding.tvTitle.text = movie.title
            binding.tvYear.text = movie.year

            // Use Picasso to load the poster image
            Picasso.get()
                .load(movie.poster)
                .placeholder(R.drawable.ic_placeholder_movie) // Placeholder while loading
                .error(R.drawable.ic_placeholder_movie)       // Error image if load fails
                .into(binding.ivPoster)

            // Set the click listener on the entire item view
            binding.root.setOnClickListener {
                listener(movie)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        val binding = ItemMovieBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MovieViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        holder.bind(movieList[position])
    }

    override fun getItemCount(): Int = movieList.size

    // Function to update the data in the adapter
    fun updateData(newMovieList: List<Movie>) {
        movieList = newMovieList
        notifyDataSetChanged()
    }
}

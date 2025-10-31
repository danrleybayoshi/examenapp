package com.example.examenapp.movieapp.activities

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.examenapp.movieapp.R
import com.example.examenapp.movieapp.data.ApiClient
import com.example.examenapp.movieapp.data.models.MovieDetail
import com.example.examenapp.movieapp.databinding.ActivityDetailBinding
import com.squareup.picasso.Picasso
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private val scope = CoroutineScope(Dispatchers.Main + Job())

    companion object {
        const val EXTRA_IMDB_ID = "imdb_id"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get the IMDb ID passed from SearchActivity
        val imdbID = intent.getStringExtra(EXTRA_IMDB_ID)

        if (imdbID != null) {
            fetchMovieDetail(imdbID)
        } else {
            Toast.makeText(this, "Error: Movie ID not found.", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun fetchMovieDetail(imdbID: String) {
        binding.progressBarDetail.visibility = View.VISIBLE
        binding.tvErrorMessage.visibility = View.GONE

        // Launch coroutine for API call
        scope.launch(Dispatchers.IO) {
            try {
                // Get API key from resources
                val apiKey = getString(R.string.api_key)
                val detailResponse = ApiClient.movieService.getMovieDetail(imdbID, apiKey)

                // Switch back to Main thread to update UI
                withContext(Dispatchers.Main) {
                    binding.progressBarDetail.visibility = View.GONE
                    if (detailResponse.response == "True") {
                        displayMovieDetail(detailResponse)
                    } else {
                        showError(detailResponse.error ?: "Movie not found.")
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                withContext(Dispatchers.Main) {
                    binding.progressBarDetail.visibility = View.GONE
                    showError(getString(R.string.error_message))
                }
            }
        }
    }

    private fun displayMovieDetail(movie: MovieDetail) {
        // Required fields: Título, Año, Poster, Sinopsis, Duración, Director, Género, País

        binding.tvDetailTitle.text = movie.title
        binding.tvDetailYear.text = movie.year
        binding.tvDetailRuntime.text = movie.runtime
        binding.tvDetailDirector.text = movie.director
        binding.tvDetailGenre.text = movie.genre
        binding.tvDetailCountry.text = movie.country
        binding.tvDetailPlot.text = movie.plot

        // Load Poster with Picasso
        Picasso.get()
            .load(movie.poster)
            .placeholder(R.drawable.ic_placeholder_movie)
            .error(R.drawable.ic_placeholder_movie)
            .into(binding.ivDetailPoster)
    }

    private fun showError(message: String) {
        binding.tvErrorMessage.text = message
        binding.tvErrorMessage.visibility = View.VISIBLE
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
}

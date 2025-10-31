package com.example.examenapp.movieapp.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.examenapp.movieapp.R
import com.example.examenapp.movieapp.adapters.MovieAdapter
import com.example.examenapp.movieapp.data.ApiClient
import com.example.examenapp.movieapp.data.models.Movie
import com.example.examenapp.movieapp.databinding.ActivitySearchBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SearchActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySearchBinding
    private lateinit var movieAdapter: MovieAdapter
    private val scope = CoroutineScope(Dispatchers.Main + Job())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySearchBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupListeners()
    }

    private fun setupRecyclerView() {
        // Initialize the adapter with an empty list and a click listener
        movieAdapter = MovieAdapter(emptyList()) { movie ->
            onMovieClicked(movie)
        }
        binding.rvMovies.layoutManager = LinearLayoutManager(this)
        binding.rvMovies.adapter = movieAdapter
    }

    private fun setupListeners() {
        binding.btnSearch.setOnClickListener {
            val searchTerm = binding.etSearch.text.toString().trim()
            if (searchTerm.isNotEmpty()) {
                searchMovies(searchTerm)
            } else {
                Toast.makeText(this, "Please enter a movie title.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun searchMovies(searchTerm: String) {
        binding.progressBar.visibility = View.VISIBLE
        movieAdapter.updateData(emptyList()) // Clear previous results

        // Launch coroutine for API call
        scope.launch(Dispatchers.IO) {
            try {
                // Get API key from resources
                val apiKey = getString(R.string.api_key)
                val searchResponse = ApiClient.movieService.searchMovies(searchTerm, apiKey)

                // Switch back to Main thread to update UI
                withContext(Dispatchers.Main) {
                    binding.progressBar.visibility = View.GONE
                    if (searchResponse.response == "True" && searchResponse.search != null) {
                        // Filter to show only movies (omdb can return series/episodes)
                        val moviesOnly = searchResponse.search.filter { it.type == "movie" }
                        movieAdapter.updateData(moviesOnly)
                    } else {
                        Toast.makeText(this@SearchActivity, searchResponse.error ?: "No movies found.", Toast.LENGTH_LONG).show()
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                withContext(Dispatchers.Main) {
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(this@SearchActivity, getString(R.string.error_message), Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    private fun onMovieClicked(movie: Movie) {
        // Navigate to DetailActivity, passing the imdbID
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra(DetailActivity.EXTRA_IMDB_ID, movie.imdbID)
        }
        startActivity(intent)
    }
}

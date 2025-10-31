package com.example.examenapp.movieapp.data

import com.example.examenapp.movieapp.data.models.MovieDetail
import com.example.examenapp.movieapp.data.models.SearchResponse
import retrofit2.http.GET
import retrofit2.http.Query

// Retrofit interface to define the API endpoints
interface MovieService {

    // Endpoint for searching movies by title
    // s = search term, apikey = your API key
    @GET("/")
    suspend fun searchMovies(
        @Query("s") searchTerm: String,
        @Query("apikey") apiKey: String
    ): SearchResponse

    // Endpoint for getting movie details by IMDb ID
    // i = imdb ID, apikey = your API key
    @GET("/")
    suspend fun getMovieDetail(
        @Query("i") imdbID: String,
        @Query("apikey") apiKey: String
    ): MovieDetail
}

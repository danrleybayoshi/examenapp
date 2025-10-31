package com.example.examenapp.movieapp.data.models

import com.google.gson.annotations.SerializedName

// Model for the response structure when searching movies
data class SearchResponse(
    @SerializedName("Search") val search: List<Movie>?, // List of movies
    @SerializedName("totalResults") val totalResults: String,
    @SerializedName("Response") val response: String, // "True" or "False"
    @SerializedName("Error") val error: String? // Error message if Response is "False"
)

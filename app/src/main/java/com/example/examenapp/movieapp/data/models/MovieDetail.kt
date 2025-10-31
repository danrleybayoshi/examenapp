package com.example.examenapp.movieapp.data.models

import com.google.gson.annotations.SerializedName

// Model for the detailed movie information
data class MovieDetail(
    @SerializedName("Title") val title: String,
    @SerializedName("Year") val year: String,
    @SerializedName("Rated") val rated: String,
    @SerializedName("Released") val released: String,
    @SerializedName("Runtime") val runtime: String, // Duración
    @SerializedName("Genre") val genre: String, // Género
    @SerializedName("Director") val director: String, // Director
    @SerializedName("Plot") val plot: String, // Sinopsis
    @SerializedName("Country") val country: String, // País
    @SerializedName("Poster") val poster: String,
    @SerializedName("imdbID") val imdbID: String,
    @SerializedName("Response") val response: String,
    @SerializedName("Error") val error: String?
)

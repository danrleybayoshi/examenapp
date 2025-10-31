package com.example.examenapp.movieapp.data.models

import com.google.gson.annotations.SerializedName

// Model for a single movie item in the search results list
data class Movie(
    @SerializedName("Title") val title: String,
    @SerializedName("Year") val year: String,
    @SerializedName("imdbID") val imdbID: String,
    @SerializedName("Type") val type: String,
    @SerializedName("Poster") val poster: String
)

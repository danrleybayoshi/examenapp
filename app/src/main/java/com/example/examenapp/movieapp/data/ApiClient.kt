package com.example.examenapp.movieapp.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// Singleton object to provide the Retrofit client instance
object ApiClient {
    private const val BASE_URL = "https://www.omdbapi.com/"

    // Lazy initialization of the Retrofit instance
    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    // Lazy initialization of the MovieService interface
    val movieService: MovieService by lazy {
        retrofit.create(MovieService::class.java)
    }
}

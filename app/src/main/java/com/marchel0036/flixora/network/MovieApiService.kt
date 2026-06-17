package com.marchel0036.flixora.network

import com.marchel0036.flixora.model.Movie
import com.squareup.moshi.Moshi
import retrofit2.Retrofit
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

private const val BASE_URL = "https://6a3275a2c6ca2aee4385180e.mockapi.io/"

private val moshi = Moshi.Builder()
    .add(KotlinJsonAdapterFactory())
    .build()
private val retrofit = Retrofit.Builder()
    .addConverterFactory(MoshiConverterFactory.create(moshi))
    .baseUrl(BASE_URL)
    .build()

interface MovieApiService {

    @GET("movie")
    suspend fun getmovie(): List<Movie>

    @POST("movie")
    suspend fun postmovie(
        @Body movie: Movie
    ): Movie

    @PUT("movie/{id}")
    suspend fun updateMovie(
        @Path("id") id: String,
        @Body movie: Movie
    ): Movie

    @DELETE("movie/{id}")
    suspend fun deleteMovie(
        @Path("id") id: String
    )
}

object MovieApi {
    val service: MovieApiService by lazy {
        retrofit.create(MovieApiService::class.java)
    }
}

enum class ApiStatus { LOADING, SUCCESS, FAILED}
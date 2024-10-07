package com.example.brewery.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface BreweryApi {

    @GET("/breweries")
    suspend fun getBreweries(
        @Query("page") page: Int,
        @Query("per_page") perPage: Int)
    : List<BreweryDto>

    companion object {
        const val BASE_URL = "https://api.openbrewerydb.org/"
    }
}
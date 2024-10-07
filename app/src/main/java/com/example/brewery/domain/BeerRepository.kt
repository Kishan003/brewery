package com.example.brewery.domain

import com.example.brewery.data.remote.BreweryDto
import kotlinx.coroutines.flow.Flow

interface BeerRepository {
    suspend fun getBreweries(page: Int, query: String): Flow<List<Brewery>>
}
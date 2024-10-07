package com.example.brewery.data.remote

import android.util.Log
import com.example.brewery.data.local.BreweriesDatabase
import com.example.brewery.domain.BeerRepository
import com.example.brewery.domain.Brewery
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class BreweryRepositoryImplementation @Inject constructor(
    private val api: BreweryApi,
    private val db: BreweriesDatabase
) : BeerRepository {

    override suspend fun getBreweries(page: Int, query: String): Flow<List<Brewery>> {
        val localData = db.dao.getBreweries(query, limit = 20, offset = (page - 1) * 20)


        if (localData.isNotEmpty()) {
            return flow {
                emit(localData.map { it.toBrewery() })
            }
        }

        return flow {
            try {
                val apiData = api.getBreweries(page = page, perPage = 20)
                val filteredApiData = if (query.isNotEmpty()) {
                    apiData.filter { it.name?.contains(query, ignoreCase = true) ?: false }
                } else {
                    apiData
                }
                db.dao.insertAll(filteredApiData)
                emit(apiData.map { it.toBrewery() })
            } catch (e: HttpException) {
                emit(emptyList()) // Or throw a custom exception
                Log.e("BreweryRepo", "HttpException: ${e.message}")
            } catch (e: IOException) {
                emit(emptyList()) // Or throw a custom exception
                Log.e("BreweryRepo", "IOException: ${e.message}")
            }
        }
    }
}

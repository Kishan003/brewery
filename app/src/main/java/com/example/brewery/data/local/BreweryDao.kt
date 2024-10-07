package com.example.brewery.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.brewery.data.remote.BreweryDto

@Dao
interface BreweryDao {

    @Query("SELECT * FROM breweryDto WHERE name LIKE '%' || :query || '%' LIMIT :limit OFFSET :offset")
    suspend fun getBreweries(query: String, limit: Int, offset: Int): List<BreweryDto>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(breweries: List<BreweryDto>)

    @Query("DELETE FROM breweryDto")
    suspend fun clearAll()

}

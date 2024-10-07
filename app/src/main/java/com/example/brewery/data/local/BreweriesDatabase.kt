package com.example.brewery.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.brewery.data.remote.BreweryDto

@Database(
    entities = [BreweryDto::class],
    version = 1
)

abstract class BreweriesDatabase: RoomDatabase() {
    abstract val dao: BreweryDao
}
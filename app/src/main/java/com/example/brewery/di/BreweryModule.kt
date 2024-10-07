package com.example.brewery.di

import android.content.Context
import androidx.room.Room
import com.example.brewery.data.local.BreweriesDatabase
import com.example.brewery.data.remote.BreweryApi
import com.example.brewery.data.remote.BreweryRepositoryImplementation
import com.example.brewery.domain.BeerRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object BreweryModule {

    @Provides
    @Singleton
    fun provideBreweryApi(): BreweryApi {
        return Retrofit.Builder()
            .baseUrl(BreweryApi.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create()
    }

    @Provides
    @Singleton
    fun provideBreweryDatabase(@ApplicationContext context: Context): BreweriesDatabase {
        return Room.databaseBuilder(
            context,
            BreweriesDatabase::class.java,
            "breweries.db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideBeerRepository(api: BreweryApi, db: BreweriesDatabase): BeerRepository {
        return BreweryRepositoryImplementation(api, db)
    }

}
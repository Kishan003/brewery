package com.example.brewery.presentation.brewery

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.brewery.domain.BeerRepository
import com.example.brewery.domain.Brewery
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class BreweryViewModel @Inject
constructor(val breweryRepository: BeerRepository, val savedStateHandle: SavedStateHandle) :
    ViewModel() {
    var beers by mutableStateOf<List<Brewery>>(emptyList())
    var originalBeers by mutableStateOf<List<Brewery>>(emptyList())
    var breweryID by mutableStateOf<String>("")
    var beer by mutableStateOf<Brewery?>(null)
    var isRefreshing by mutableStateOf(false)
    var searchInput by mutableStateOf("")
    var currentPage by mutableStateOf(1)
    var isLastPage by mutableStateOf(false)

    init {
        viewModelScope.launch {
            withContext(coroutineContext) {
                loadBeers()
                // below code needs to executed after loadBeers() finishes
                savedStateHandle.get<String>("BRIEERY_ID")?.let { brewID ->
                    breweryID = brewID
                    beers.find { it.id.equals(breweryID) }.also {
                        beer = it
                    }
                }
            }
        }
    }

    //    fun getBeerById(id: String): Brewery? {
//        return beers.find { it.id == id }
//    }
    suspend fun loadBeers(reset: Boolean = false) {
        if (reset) {
            currentPage = 1
            beers = listOf() // Reset list when query changes or when refresh happens
        }
        isRefreshing = true
        breweryRepository.getBreweries(currentPage, searchInput).collect { newBeersList ->
            if (newBeersList.isEmpty()) {
                isLastPage = true
            } else {
                originalBeers = originalBeers + newBeersList
                beers = originalBeers
                // beers = beers + newBeersList
            }
            delay(2000)
            isRefreshing = false
        }
    }

    fun onRefresh() {
        isRefreshing = true
        viewModelScope.launch {
            loadBeers(true)
        }// Reset to first page on refresh
        isRefreshing = false
    }

    fun onLoadMore() {
        if (!isRefreshing && !isLastPage) {

            currentPage++
            viewModelScope.launch { loadBeers() }
            // Load next page when scrolling to bottom
        }
    }

    var searchJob: Job = Job()

    fun onQueryChange(newQuery: String) {
        searchInput = newQuery
        searchJob.cancel()
        searchJob = viewModelScope.launch {
            delay(200)
            if (isActive) {
                if (searchInput.isEmpty()) {
                    beers = originalBeers
                } else {
                    beers = originalBeers.filter {
                        it.name?.contains(searchInput, ignoreCase = true) ?: false
                    }
//                            || it.city.contains(searchInput, ignoreCase = true)
//                            || it.country.contains(searchInput, ignoreCase = true) }"%query%" }
                    originalBeers
                }
                // loadBeers(true)
            }
        }
    }
}

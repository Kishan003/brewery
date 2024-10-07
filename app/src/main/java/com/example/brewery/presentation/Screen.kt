package com.example.brewery.presentation

sealed class Screen(val route: String) {
    data object BreweryScreen : Screen("brewery_screen")
    data object BreweryDetailScreen : Screen("brewery_detail_screen")
}


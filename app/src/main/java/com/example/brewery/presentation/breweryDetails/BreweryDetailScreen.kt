package com.example.brewery.presentation.breweryDetails

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.brewery.presentation.brewery.BreweryViewModel

@Composable
fun BreweryDetailScreen(){
    val viewModel: BreweryViewModel = hiltViewModel()
    val beer = viewModel.beer
    Box(modifier = Modifier.fillMaxSize()) {
        Text(text = "Details +/${beer.let { it?.name}}",
            modifier = Modifier.align(Alignment.Center))
    }
}
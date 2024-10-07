package com.example.brewery.presentation.breweryDetails

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class BreweryDetailScreenViewModel @Inject constructor(savedStateHandle: SavedStateHandle)
    :ViewModel() {

        lateinit var breweryID:String
        init {
            savedStateHandle.get<String>("BRIEERY_ID")?.let { brewID ->
                breweryID = brewID
            }
        }

      //  val breweryId = savedStateHandle.get<String>("breweryId")?: " missed it"
}
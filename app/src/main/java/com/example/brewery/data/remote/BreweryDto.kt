package com.example.brewery.data.remote

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.brewery.domain.Brewery

@Entity
data class BreweryDto(
    @PrimaryKey
    val id: String,
    val name: String?="",
    val address_1: String?= "",
    val phone: String?="",
    val website_url: String? = " "
)

fun BreweryDto.toBrewery(): Brewery {
    return Brewery(
        id = id,
        name = name,
        address_1 = address_1?:" ",
        phone = phone,
        website_url = website_url
    )
}


package com.example.brewery.domain

data class Brewery(
    val id: String,
    val name: String? = "",
    val address_1: String? = "",
    val phone: String? = "",
    val website_url: String?=""
)

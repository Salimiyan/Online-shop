package com.amir.fakestoreapi.model

data class Product(
    val id: Int,
    val title: String,
    val price: Float,
    val image: String,
    val description: String,
)

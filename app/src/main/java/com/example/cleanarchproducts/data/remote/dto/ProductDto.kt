package com.example.cleanarchproducts.data.remote.dto

import com.example.cleanarchproducts.domain.model.Product
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ProductDto(
    val id: Int,
    val title: String,
    val price: Double
) {
    fun toDomain() = Product(id, title, price)
}

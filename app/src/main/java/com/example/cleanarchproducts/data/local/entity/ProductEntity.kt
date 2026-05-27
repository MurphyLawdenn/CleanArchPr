package com.example.cleanarchproducts.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.cleanarchproducts.domain.model.Product

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val price: Double
) {
    fun toDomain() = Product(id, name, price)
}

fun Product.toEntity() = ProductEntity(id, name, price)

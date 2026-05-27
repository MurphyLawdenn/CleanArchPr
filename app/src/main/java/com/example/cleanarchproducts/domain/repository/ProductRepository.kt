package com.example.cleanarchproducts.domain.repository

import com.example.cleanarchproducts.domain.model.Product

interface ProductRepository {
    suspend fun getProducts(): List<Product>
    suspend fun getProductById(id: Int): Product?
}

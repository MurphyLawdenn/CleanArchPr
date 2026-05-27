package com.example.cleanarchproducts.data.repository

import com.example.cleanarchproducts.data.local.ProductDao
import com.example.cleanarchproducts.data.local.entity.toEntity
import com.example.cleanarchproducts.data.remote.ApiService
import com.example.cleanarchproducts.domain.model.Product
import com.example.cleanarchproducts.domain.repository.ProductRepository
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val api: ApiService,
    private val dao: ProductDao
) : ProductRepository {
    override suspend fun getProducts(): List<Product> {
        return try {
            val remoteProducts = api.getProducts().map { it.toDomain() }
            dao.insertProducts(remoteProducts.map { it.toEntity() })
            remoteProducts
        } catch (e: Exception) {
            dao.getAllProducts().map { it.toDomain() }
        }
    }

    override suspend fun getProductById(id: Int): Product? {
        return try {
            val remoteProduct = api.getProductById(id).toDomain()
            dao.insertProducts(listOf(remoteProduct.toEntity()))
            remoteProduct
        } catch (e: Exception) {
            dao.getProductById(id)?.toDomain()
        }
    }
}
